package br.com.usinasantafe.pcp.presenter.view.veiculo.residencia.observ

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.GetObservResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.SaveMovEquipResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.SetObservResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.StartOutputMovEquipResidencia
import br.com.usinasantafe.pcp.presenter.Args.FLOW_APP_ARGS
import br.com.usinasantafe.pcp.presenter.Args.ID_ARGS
import br.com.usinasantafe.pcp.presenter.Args.TYPE_MOV_ARGS
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure // Adicionado/Confirmado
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

    // PADRONIZADO: Mocks como propriedades da classe
    private val setResidencia = mock<SetObservResidencia>()
    private val getObservResidencia = mock<GetObservResidencia>()
    private val startOutputMovEquipResidencia = mock<StartOutputMovEquipResidencia>()
    private val saveMovEquipResidencia = mock<SaveMovEquipResidencia>()

    // PADRONIZADO: Helper function para criar ViewModel
    private fun createViewModel(savedStateHandle: SavedStateHandle) =
        ObservResidenciaViewModel(
            savedStateHandle,
            setResidencia,
            getObservResidencia,
            startOutputMovEquipResidencia,
            saveMovEquipResidencia
        )

    @Test
    fun `Check return failure if have error in GetObserv`() = runTest {
        whenever(
            getObservResidencia(
                id = 1
            )
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "GetObservResidencia",
                "-",
                Exception()
            )
        )
        // PADRONIZADO: Usando createViewModel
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
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "ObservResidenciaViewModel.recoverObserv -> GetObservResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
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
        // PADRONIZADO: Usando createViewModel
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
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "Observação",
            // Padronizado
            state.text
        )
        
    }

    @Test
    fun `Check return failure if have error in StartOutputMovEquipResidencia`() = runTest {
        whenever(
            startOutputMovEquipResidencia(
                id = 1
            )
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "StartOutputMovEquipResidencia",
                "-",
                Exception()
            )
        )
        // PADRONIZADO: Usando createViewModel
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
        viewModel.set() // Método do ViewModel que dispara a lógica
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "ObservResidenciaViewModel.set -> StartOutputMovEquipResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return failure if have error in SetObserv`() = runTest {
        // Mock para StartOutputMovEquipResidencia ter sucesso (necessário para chegar no SetObserv)
        // Adicionado para testar o caminho INPUT que vai direto para SetObserv
        whenever(
            startOutputMovEquipResidencia(
                id = 0 // Usando ID 0 para o caso INPUT
            )
        ).thenReturn(
            Result.success(Unit) // Simula sucesso, embora não seja chamado no fluxo INPUT
        )
        whenever(
            setResidencia(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 0 // Usando ID 0 para o caso INPUT
            )
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "SetObservResidencia",
                "-",
                Exception()
            )
        )
        // PADRONIZADO: Usando createViewModel
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal, // Testando o fluxo INPUT
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 0 // Usando ID 0 para o caso INPUT
                )
            )
        )
        viewModel.onChanged("Observação")
        viewModel.set() // Método do ViewModel que dispara a lógica
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "ObservResidenciaViewModel.set -> SetObservResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return failure if have error in SaveMovEquipResidencia`() = runTest {
        // Mock para SetObservResidencia ter sucesso (necessário para chegar no Save)
        whenever(
            setResidencia(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        // Mock para SaveMovEquipResidencia falhar
        whenever(
            saveMovEquipResidencia(
                typeMov = TypeMovEquip.INPUT,
                id = 1
            )
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "SaveMovEquipResidencia",
                "-",
                Exception()
            )
        )
        // PADRONIZADO: Usando createViewModel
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
        viewModel.set() // Método do ViewModel que dispara a lógica
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "ObservResidenciaViewModel.set -> SaveMovEquipResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check access true if SetObserv execute successfully for INPUT`() = runTest { // Nome mais específico
        whenever(
            setResidencia(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            saveMovEquipResidencia(
                typeMov = TypeMovEquip.INPUT,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        // PADRONIZADO: Usando createViewModel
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
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagAccess
        )
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        
    }

    @Test
    fun `Check access true if SetObserv execute successfully for OUTPUT`() = runTest { // Teste adicional para OUTPUT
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
                flowApp = FlowApp.ADD, // FlowApp é ADD para OUTPUT também
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        // PADRONIZADO: Usando createViewModel
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.OUTPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal, // FlowApp é ADD para OUTPUT também
                    ID_ARGS to 1
                )
            )
        )
        viewModel.onChanged("Observação")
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
        
    }
}
