package br.com.usinasantafe.pcp.presenter.view.veiculo.visitTerc.destino

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.GetDestinoVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.SetDestinoVisitTerc
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class DestinoVisitTercViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setDestinoVisitTerc = mock<SetDestinoVisitTerc>()
    private val getDestinoVisitTerc = mock<GetDestinoVisitTerc>()

    private fun getViewModel(
        savedStateHandle: SavedStateHandle
    ) = DestinoVisitTercViewModel(
        savedStateHandle,
        setDestinoVisitTerc,
        getDestinoVisitTerc
    )

    @Test
    fun `Check return failure if have error in GetDestino`() = runTest {
        whenever(
            getDestinoVisitTerc(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetDestinoVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value

        // PADRONIZADO: Asserts individuais multi-linha
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        assertEquals( // expected, actual (string multi-linha)
            "DestinoVisitTercViewModel.recoverDestino -> GetDestinoVisitTerc -> java.lang.Exception",
            state.status.failure
        )
    }

    @Test
    fun `Check return destino if GetDestino execute successfully`() = runTest {
        whenever(
            getDestinoVisitTerc(
                id = 1
            )
        ).thenReturn(
            Result.success("Destino")
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value

        // PADRONIZADO: Asserts individuais multi-linha
        assertEquals( // expected, actual (string)
            "Destino",
            state.text
        )
        assertEquals( // expected, actual (boolean - consistência com Cpf)
            false,
            state.text
        )
        assertEquals( false,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        
    }

    @Test
    fun `Check return failure if destino is empty`() {
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.set()
        val state = viewModel.uiState.value

        // PADRONIZADO: Asserts individuais multi-linha
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        
    }

    @Test
    fun `Check return failure if have error in SetDestino`() = runTest {
        whenever(
            setDestinoVisitTerc(
                destino = "Destino",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "SetDestinoVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.onChanged("Destino")
        viewModel.set()
        val state = viewModel.uiState.value

        // PADRONIZADO: Asserts individuais multi-linha
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        assertEquals( // expected, actual (string multi-linha)
            "DestinoVisitTercViewModel.setDestino -> SetDestinoVisitTerc -> java.lang.Exception",
            state.status.failure
        )
    }


    @Test
    fun `Check return true if SetDestino execute successfully`() = runTest {
        whenever(
            setDestinoVisitTerc(
                destino = "Destino",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.onChanged("Destino")
        viewModel.set()
        val state = viewModel.uiState.value

        // PADRONIZADO: Asserts individuais multi-linha
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagAccess
        )
        assertEquals( false,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        
    }
}
