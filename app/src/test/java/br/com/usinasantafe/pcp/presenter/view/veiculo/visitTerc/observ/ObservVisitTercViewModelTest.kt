package br.com.usinasantafe.pcp.presenter.view.veiculo.visitTerc.observ

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.GetObservVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.SaveMovEquipVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.SetObservVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.StartOutputMovEquipVisitTerc
import br.com.usinasantafe.pcp.presenter.navigation.Args.FLOW_APP_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.ID_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.TYPE_MOV_ARGS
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
class ObservVisitTercViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // Mocks como propriedades da classe
    private val setVisitTerc = mock<SetObservVisitTerc>()
    private val getObservVisitTerc = mock<GetObservVisitTerc>()
    private val startOutputMovEquipVisitTerc = mock<StartOutputMovEquipVisitTerc>()
    private val saveMovEquipVisitTerc = mock<SaveMovEquipVisitTerc>()

    // Helper function para criar ViewModel
    private fun getViewModel(savedStateHandle: SavedStateHandle) =
        ObservVisitTercViewModel(
            savedStateHandle,
            setVisitTerc,
            getObservVisitTerc,
            startOutputMovEquipVisitTerc,
            saveMovEquipVisitTerc
        )

    @Test
    fun `Check return failure if have error in GetObserv`() = runTest {
        whenever(
            getObservVisitTerc(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetObservVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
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

        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "ObservVisitTercViewModel.recover -> GetObservVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        assertEquals(
            null,
            state.text
        )
        assertEquals(
            false,
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return observ if GetObserv execute successfully`() = runTest {
        whenever(
            getObservVisitTerc(
                id = 1
            )
        ).thenReturn(
            Result.success("Observação")
        )
        val viewModel = getViewModel(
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

        assertEquals(
            "Observação",
            state.text
        )
        assertEquals(
            false,
            state.status.flagDialog
        )

        assertEquals(
            false,
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return failure if have error in StartOutputMovEquipVisitTerc`() = runTest {
        whenever(
            startOutputMovEquipVisitTerc(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "StartOutputMovEquipVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.OUTPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 1
                )
            )
        )

        // Act
        viewModel.onChanged("Observação")
        viewModel.set()
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "ObservVisitTercViewModel.set -> StartOutputMovEquipVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        assertEquals(
            "Observação",
            state.text
        )
        assertEquals(
            false,
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return failure if have error in SetObserv`() = runTest {
        whenever(
            startOutputMovEquipVisitTerc(
                id = 1
            )
        ).thenReturn(
            Result.success(Unit) // Simula sucesso no primeiro use case
        )
        // PADRONIZADO: whenever multi-linha (falha no segundo)
        whenever(
            setVisitTerc(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "SetObservVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.OUTPUT.ordinal, // Mantido OUTPUT para testar a lógica condicional
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 1
                )
            )
        )

        // Act
        viewModel.onChanged("Observação")
        viewModel.set()
        val state = viewModel.uiState.value

        // Assert
        // PADRONIZADO: Asserts individuais multi-linha com comentários
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        assertEquals( // expected, actual (string multi-linha) - Formato da mensagem padronizado
            "ObservVisitTercViewModel.set -> SetObservVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        // PADRONIZADO: Verificar outros estados relevantes
        assertEquals( "Observação",
            // actual, expected (string) - Estado atualizado, mas falhou
            state.text
        )
        assertEquals( false,
            // actual, expected (boolean) - Estado inicial/erro
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return failure if have error in SaveMovEquipVisitTerc`() = runTest {
        // Arrange
        // PADRONIZADO: whenever multi-linha (sucesso no SetObservVisitTerc)
        whenever(
            setVisitTerc(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        // PADRONIZADO: whenever multi-linha (falha no SaveMovEquipVisitTerc)
        whenever(
            saveMovEquipVisitTerc(
                typeMov = TypeMovEquip.INPUT,
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "SaveMovEquipVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal, // Mantido INPUT para testar a lógica condicional
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 1
                )
            )
        )

        // Act
        viewModel.onChanged("Observação")
        viewModel.set()
        val state = viewModel.uiState.value

        // Assert
        // PADRONIZADO: Asserts individuais multi-linha com comentários
        assertEquals( true,
            // actual, expected (boolean)
            state.status.flagDialog
        )
        assertEquals( // expected, actual (string multi-linha) - Formato da mensagem padronizado
            "ObservVisitTercViewModel.set -> SaveMovEquipVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        // PADRONIZADO: Verificar outros estados relevantes
        assertEquals( "Observação",
            // actual, expected (string) - Estado atualizado, mas falhou
            state.text
        )
        assertEquals( false,
            // actual, expected (boolean) - Estado inicial/erro
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return true if SetObserv execute successfully for INPUT`() = runTest { // Nome mais específico
        // Arrange
        // PADRONIZADO: whenever multi-linha (sucesso no SetObservVisitTerc)
        whenever(
            setVisitTerc(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        // PADRONIZADO: whenever multi-linha (sucesso no SaveMovEquipVisitTerc)
        whenever(
            saveMovEquipVisitTerc(
                typeMov = TypeMovEquip.INPUT,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 1
                )
            )
        )

        // Act
        viewModel.onChanged("Observação")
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
        assertEquals( "Observação",
            // actual, expected (string) - Estado atualizado e salvo
            state.text
        )
    }

    @Test
    fun `Check return true if SetObserv execute successfully for OUTPUT`() = runTest { // Teste adicional para OUTPUT
        // Arrange
        // PADRONIZADO: whenever multi-linha (sucesso no StartOutputMovEquipVisitTerc)
        whenever(
            startOutputMovEquipVisitTerc(
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        // PADRONIZADO: whenever multi-linha (sucesso no SetObservVisitTerc)
        whenever(
            setVisitTerc(
                observ = "Observação",
                flowApp = FlowApp.ADD,
                id = 1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    TYPE_MOV_ARGS to TypeMovEquip.OUTPUT.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    ID_ARGS to 1
                )
            )
        )

        // Act
        viewModel.onChanged("Observação")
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
        assertEquals( "Observação",
            // actual, expected (string) - Estado atualizado e salvo
            state.text
        )
    }

}
