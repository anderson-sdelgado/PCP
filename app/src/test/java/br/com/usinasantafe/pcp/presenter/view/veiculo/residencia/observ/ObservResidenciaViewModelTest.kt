package br.com.usinasantafe.pcp.presenter.view.veiculo.residencia.observ

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.GetObservResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.SetObservResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.StartOutputMovEquipResidencia
import br.com.usinasantafe.pcp.presenter.navigation.Args.FLOW_APP_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.ID_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.TYPE_MOV_ARGS
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class ObservResidenciaViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setResidencia = mock<SetObservResidencia>()
    private val getObservResidencia = mock<GetObservResidencia>()
    private val startOutputMovEquipResidencia = mock<StartOutputMovEquipResidencia>()

    private fun createViewModel(savedStateHandle: SavedStateHandle) =
        ObservResidenciaViewModel(
            savedStateHandle,
            setResidencia,
            getObservResidencia,
            startOutputMovEquipResidencia
        )

    @Test
    fun `Check return failure if have error in GetObserv`() = runTest {
        whenever(
            getObservResidencia(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetObservResidencia",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertEquals( true, state.status.flagDialog )
        assertEquals( "ObservResidenciaViewModel.recover -> GetObservResidencia -> java.lang.Exception", state.status.failure )
    }

    @Test
    fun `Check return observ if GetObserv execute successfully`() = runTest {
        whenever(
            getObservResidencia(
                id = 1
            )
        ).thenReturn(
            Result.success("Observação")
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertEquals( false, state.status.flagDialog )
        assertEquals( "Observação", state.text )
    }

    @Test
    fun `Check return failure if have error in StartOutputMovEquipResidencia`() = runTest {
        whenever(
            startOutputMovEquipResidencia(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "StartOutputMovEquipResidencia",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.OUTPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 1
                )
            )
        )
        viewModel.onChanged("Observação")
        viewModel.set()
        val state = viewModel.uiState.value
        assertEquals( true, state.status.flagDialog )
        assertEquals( "ObservResidenciaViewModel.set -> StartOutputMovEquipResidencia -> java.lang.Exception", state.status.failure )
    }

    @Test
    fun `Check return failure if have error in SetObserv`() = runTest {
        whenever(
            startOutputMovEquipResidencia(
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            setResidencia(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetObservResidencia",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 0
                )
            )
        )
        viewModel.onChanged("Observação")
        viewModel.set()
        val state = viewModel.uiState.value
        assertEquals( true, state.status.flagDialog )
        assertEquals( "ObservResidenciaViewModel.set -> SetObservResidencia -> java.lang.Exception", state.status.failure )
    }

    @Test
    fun `Check access true if SetObserv execute successfully for INPUT`() = runTest {
        whenever(
            setResidencia(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 1
                )
            )
        )
        viewModel.onChanged("Observação")
        viewModel.set()
        val state = viewModel.uiState.value
        assertEquals( true, state.status.flagAccess )
        assertEquals( false, state.status.flagDialog )
    }

    @Test
    fun `Check access true if SetObserv execute successfully for OUTPUT`() = runTest {
        whenever(
            startOutputMovEquipResidencia(
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            setResidencia(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.OUTPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 1
                )
            )
        )
        viewModel.onChanged("Observação")
        viewModel.set()
        val state = viewModel.uiState.value
        assertEquals( true, state.status.flagAccess )
        assertEquals( false, state.status.flagDialog )
    }
}
