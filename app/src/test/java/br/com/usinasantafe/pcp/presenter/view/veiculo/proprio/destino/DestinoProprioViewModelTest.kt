package br.com.usinasantafe.pcp.presenter.view.veiculo.proprio.destino

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.GetDestinoProprio
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.GetTypeMov
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.SetDestinoProprio
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class DestinoProprioViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()


    private val setDestinoProprio = mock<SetDestinoProprio>()
    private val getDestinoProprio = mock<GetDestinoProprio>()
    private val getTypeMov = mock<GetTypeMov>()
    private val viewModel = DestinoProprioViewModel(
        SavedStateHandle(
            mapOf(
                Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                Args.ID_ARGS to 0,
            )
        ),
        setDestinoProprio,
        getDestinoProprio,
        getTypeMov
    )

    @Test
    fun `Check view msg if field is empty`() {
        viewModel.set()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
    }

    @Test
    fun `Check return failure if have failure in SetDestino`() = runTest {
        whenever(
            setDestinoProprio(
                destino = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetDestinoProprio",
                "-",
                Exception()
            )
        )
        viewModel.onChanged("Teste")
        viewModel.set()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "DestinoProprioViewModel.setDestino -> SetDestinoProprio -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return failure if have failure in GetTypeMov`() = runTest {
        whenever(
            setDestinoProprio(
                destino = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            getTypeMov()
        ).thenReturn(
            resultFailure(
                "GetTypeMov",
                "-",
                Exception()
            )
        )
        viewModel.onChanged("Teste")
        viewModel.set()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagAccess
        )
        assertEquals(
            "DestinoProprioViewModel.setDestino -> GetTypeMov -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return TypeMov INPUT if execute success`() = runTest {
        whenever(
            setDestinoProprio(
                destino = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            getTypeMov()
        ).thenReturn(
            Result.success(TypeMovEquip.INPUT)
        )
        viewModel.onChanged("Teste")
        viewModel.set()
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagAccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            viewModel.uiState.value.typeMov
        )
    }

    @Test
    fun `Check return failure if have failure in GetDestino`() = runTest {
        whenever(
            getDestinoProprio(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetDestinoProprio",
                "-",
                Exception()
            )
        )
        val viewModel = DestinoProprioViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1,
                )
            ),
            setDestinoProprio,
            getDestinoProprio,
            getTypeMov
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "DestinoProprioViewModel.getDestino -> GetDestinoProprio -> java.lang.Exception",
            state.status.failure
        )
    }

    @Test
    fun `Check return destino if GetDestino execute success`() = runTest {
        whenever(
            getDestinoProprio(
                id = 1
            )
        ).thenReturn(
            Result.success("Destino")
        )
        val viewModel = DestinoProprioViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1,
                )
            ),
            setDestinoProprio,
            getDestinoProprio,
            getTypeMov
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertEquals(
            "Destino",
            state.text
        )
    }
}
