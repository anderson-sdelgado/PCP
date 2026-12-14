package br.com.usinasantafe.pcp.presenter.view.veiculoVisitTerc.veiculo

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc.GetVeiculoVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc.SetVeiculoVisitTerc
import br.com.usinasantafe.pcp.presenter.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class VeiculoVisitTercViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // Mocks como propriedades da classe
    private val setVisitTerc = mock<SetVeiculoVisitTerc>()
    private val getVeiculoVisitTerc = mock<GetVeiculoVisitTerc>()

    // Helper function para criar ViewModel
    private fun getViewModel(
        savedStateHandle: SavedStateHandle
    ) = VeiculoVisitTercViewModel(
        savedStateHandle,
        setVisitTerc,
        getVeiculoVisitTerc
    )

    @Test
    fun `Check return failure if field is empty`() { // Não é runTest pois não há suspend calls
        // Arrange
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        // Act
        viewModel.set() // Tenta salvar com veículo vazio (estado inicial)
        val state = viewModel.uiState.value

        // Assert
        // PADRONIZADO: Asserts individuais multi-linha com comentários
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        
        // PADRONIZADO: Verificar outros estados relevantes
        assertEquals( "",
            // actual, expected (string) - Estado inicial/erro
            state.text
        )
        assertEquals( true,
            // actual, expected (boolean) - Estado inicial/erro
            state.text
        )
        assertEquals( false,
            // actual, expected (boolean) - Estado inicial/erro
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return failure if have error in set`() = runTest {
        // Arrange
        // PADRONIZADO: whenever multi-linha
        whenever(
            setVisitTerc(
                veiculo = "GOL",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetVeiculoVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        // Act
        viewModel.onChanged("GOL")
        viewModel.set()
        val state = viewModel.uiState.value

        // Assert
        // PADRONIZADO: Asserts individuais multi-linha com comentários
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        assertEquals( // expected, actual (string multi-linha) - Formato da mensagem padronizado
            "VeiculoVisitTercViewModel.set -> SetVeiculoVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        // PADRONIZADO: Verificar outros estados relevantes
        assertEquals( "GOL",
            // actual, expected (string) - Estado atualizado, mas falhou
            state.text
        )
        assertEquals( true,
            // actual, expected (boolean) - Estado inicial/erro
            state.text
        )
        assertEquals( false,
            // actual, expected (boolean) - Estado inicial/erro
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return true if set execute successfully`() = runTest {
        // Arrange
        // PADRONIZADO: whenever multi-linha
        whenever(
            setVisitTerc(
                veiculo = "GOL",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        // Act
        viewModel.onChanged("GOL")
        viewModel.set()
        val state = viewModel.uiState.value

        // Assert
        // PADRONIZADO: Asserts individuais multi-linha com comentários
        assertEquals( true, // Acesso/sucesso ocorreu
            // actual, expected (boolean)
            state.status.flagAccess
        )
        assertEquals( false,
            // actual, expected (boolean) - Verificação de ausência de erro
            state.status.flagDialog
        )
        
        // PADRONIZADO: Verificar outros estados relevantes
        assertEquals( "GOL",
            // actual, expected (string) - Estado atualizado e salvo
            state.text
        )
        assertEquals( true,
            // actual, expected (boolean) - Estado inicial
            state.text
        )
    }

    @Test
    fun `Check return failure if have error in GetVeiculo`() = runTest {
        // Arrange
        // PADRONIZADO: whenever multi-linha
        whenever(
            getVeiculoVisitTerc(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetVeiculoVisitTerc",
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

        // Act
        viewModel.recover()
        val state = viewModel.uiState.value

        // Assert
        // PADRONIZADO: Asserts individuais multi-linha com comentários
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        assertEquals( // expected, actual (string multi-linha) - Formato da mensagem padronizado
            "VeiculoVisitTercViewModel.recoverVeiculo -> GetVeiculoVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        // PADRONIZADO: Verificar outros estados relevantes
        assertEquals( "",
            // actual, expected (string) - Estado inicial/erro
            state.text
        )
        assertEquals( true,
            // actual, expected (boolean) - Estado inicial/erro
            state.text
        )
        assertEquals( false,
            // actual, expected (boolean) - Estado inicial/erro
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return veiculo if GetVeiculo execute successfully`() = runTest {
        // Arrange
        // PADRONIZADO: whenever multi-linha
        whenever(
            getVeiculoVisitTerc(
                id = 1
            )
        ).thenReturn(
            Result.success("GOL")
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )

        // Act
        viewModel.recover()
        val state = viewModel.uiState.value

        // Assert
        // PADRONIZADO: Asserts individuais multi-linha com comentários
        assertEquals( // expected, actual (string)
            "GOL",
            state.text
        )
        assertEquals( false, // Recuperou com sucesso
            // actual, expected (boolean)
            state.text
        )
        assertEquals( false,
            // actual, expected (boolean) - Verificação de ausência de erro
            state.status.flagDialog
        )
        
        // PADRONIZADO: Verificar outros estados relevantes
        assertEquals( false,
            // actual, expected (boolean) - Estado inicial
            state.status.flagAccess
        )
    }
}
