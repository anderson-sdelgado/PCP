package br.com.usinasantafe.pcp.presenter.view.veiculo.proprio.observ

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.GetObservProprio
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.GetTypeMov
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.SetObservProprio
import br.com.usinasantafe.pcp.presenter.navigation.Args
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
class ObservProprioViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setProprio = mock<SetObservProprio>()
    private val getObservProprio = mock<GetObservProprio>()
    private val getTypeMov = mock<GetTypeMov>()

    private fun createViewModel(savedStateHandle: SavedStateHandle) = ObservProprioViewModel(
        savedStateHandle,
        setProprio,
        getObservProprio,
        getTypeMov
    )

    @Test
    fun `Check return failure if have failure in GetTypeMov`() = runTest {
        whenever(
            getTypeMov()
        ).thenReturn(
            resultFailure(
                "GetTypeMov",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onReturn()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "ObservProprioViewModel.onReturn -> GetTypeMov -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return TypeMov if GetTypeMov execute success`() = runTest {
        whenever(
            getTypeMov()
        ).thenReturn(
            Result.success(TypeMovEquip.INPUT)
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onReturn()
        assertEquals(true, viewModel.uiState.value.flagReturn)
        assertEquals(TypeMovEquip.INPUT, viewModel.uiState.value.typeMov)
    }

    @Test
    fun `Check return failure if have errors in SetObservProprio`() = runTest {
        whenever(
            setProprio(
                observ = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetObservProprio",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onChanged("Teste")
        viewModel.set()
        assertEquals(true, viewModel.uiState.value.status.flagDialog)
        assertEquals(
            "ObservProprioViewModel.set -> SetObservProprio -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return access if SetObservProprio execute success`() = runTest {
        whenever(
            setProprio(
                observ = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onChanged("Teste")
        viewModel.set()
        assertEquals(true, viewModel.uiState.value.status.flagAccess)
        assertFalse(viewModel.uiState.value.status.flagDialog)
    }

    @Test
    fun `Check return failure if have error in GetObservProprio`() = runTest {
        whenever(
            getObservProprio(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetObservProprio",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1,
                )
            )
        )
        viewModel.recover()
        assertTrue(viewModel.uiState.value.status.flagDialog)
        assertEquals(
            "ObservProprioViewModel.recover -> GetObservProprio -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return observ if GetObservProprio execute success`() = runTest {
        whenever(
            getObservProprio(
                id = 1
            )
        ).thenReturn(
            Result.success("Observação")
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1,
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertFalse(state.status.flagDialog)
        assertEquals("Observação", state.text)
    }
}
