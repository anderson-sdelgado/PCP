package br.com.usinasantafe.pcp.presenter.view.veiculo.residencia.motorista

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.GetMotoristaResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.SetMotoristaResidencia
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.resultFailure // Adicionado/Confirmado
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class MotoristaResidenciaViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // Mocks movidos para fora das funções de teste
    private val setMotoristaResidencia = mock<SetMotoristaResidencia>()
    private val getMotoristaResidencia = mock<GetMotoristaResidencia>()

    // Função helper para criar o ViewModel
    private fun createViewModel(savedStateHandle: SavedStateHandle) = MotoristaResidenciaViewModel(
        savedStateHandle,
        getMotoristaResidencia,
        setMotoristaResidencia
    )

    @Test
    fun `Check return failure if fields is empty`() { // Não precisa de runTest aqui
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.set() // Chama com campo vazio
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        
    }

    @Test
    fun `Check return failure if have error in setMotorista`() = runTest {
        whenever(
            setMotoristaResidencia(
                motorista = "Anderson",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "SetMotoristaResidencia",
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
        viewModel.onChanged("Anderson")
        viewModel.set()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "MotoristaResidenciaViewModel.setMotorista -> SetMotoristaResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return true if setMotorista execute successfully`() = runTest {
        whenever(
            setMotoristaResidencia(
                motorista = "Anderson",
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
        viewModel.onChanged("Anderson")
        viewModel.set()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagAccess
        )
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        // PADRONIZADO: Verificar ausência de erro
        
    }

    @Test
    fun `Check return failure if have error in GetMotorista`() = runTest {
        whenever(
            getMotoristaResidencia(
                id = 1
            )
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "GetMotoristaResidencia",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "MotoristaResidenciaViewModel.recoverMotorista -> GetMotoristaResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return motorista if GetMotorista execute successfully`() = runTest {
        whenever(
            getMotoristaResidencia(
                id = 1
            )
        ).thenReturn(
            Result.success("Anderson")
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( "Anderson",
            // Padronizado
            state.text
        )
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        // PADRONIZADO: Verificar ausência de erro

        
    }
}
