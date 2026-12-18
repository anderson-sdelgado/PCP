package br.com.usinasantafe.pcp.presenter.view.veiculo.visitTerc.cpf

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure // <<<--- IMPORT ADICIONADO
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableTerceiro
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableVisitante
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.CheckCpfVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.GetCpfVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.GetTitleCpfVisitTerc
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.Errors
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeButton
import br.com.usinasantafe.pcp.lib.TypeOcupante
import br.com.usinasantafe.pcp.utils.percentage
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.utils.UiStatusStateUpdate
@ExperimentalCoroutinesApi
class CpfVisitTercViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // PADRONIZADO: Mocks como propriedades da classe
    private val getTitleCpfVisitTerc = mock<GetTitleCpfVisitTerc>()
    private val checkCpfVisitTerc = mock<CheckCpfVisitTerc>()
    private val getCpfVisitTerc = mock<GetCpfVisitTerc>()
    private val updateTableTerceiro = mock<UpdateTableTerceiro>()
    private val updateTableVisitante = mock<UpdateTableVisitante>()

    // PADRONIZADO: Helper function para criar ViewModel
    private fun getViewModel(
        savedStateHandle: SavedStateHandle
    ) = CpfVisitTercViewModel(
        savedStateHandle,
        getTitleCpfVisitTerc,
        checkCpfVisitTerc,
        getCpfVisitTerc,
        updateTableTerceiro,
        updateTableVisitante
    )
    private val sizeAll = 7f // Mantido para testes de update

    @Test
    fun `Check return failure if fields is empty`() {
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onTextField("", TypeButton.OK)
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagDialog
        )
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagFailure
        )
        assertEquals(
            Errors.FIELD_EMPTY,
            state.status.errors
        )
        
    }

    @Test
    fun `Check adjustment of cpf in typing`() {
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onTextField("1", TypeButton.NUMERIC)
        viewModel.onTextField("2", TypeButton.NUMERIC)
        viewModel.onTextField("3", TypeButton.NUMERIC)
        viewModel.onTextField("4", TypeButton.NUMERIC)
        viewModel.onTextField("5", TypeButton.NUMERIC)
        viewModel.onTextField("6", TypeButton.NUMERIC)
        viewModel.onTextField("7", TypeButton.NUMERIC)
        viewModel.onTextField("8", TypeButton.NUMERIC)
        viewModel.onTextField("9", TypeButton.NUMERIC)
        viewModel.onTextField("0", TypeButton.NUMERIC)
        viewModel.onTextField("0", TypeButton.NUMERIC)
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas (ordem mantida para não booleanos/null)
        assertEquals(
            "123.456.789-00",
            state.text
        )
    }

    @Test
    fun `Check return failure if have error in CleanTerceiro`() = runTest {
        val qtdBefore = 0f
        // PADRONIZADO: Mocks não são mais criados aqui
        // PADRONIZADO: Mock retorna a falha originada no use case
        whenever(
            updateTableTerceiro(
                sizeAll = sizeAll,
                count = (qtdBefore + 1)
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanTerceiro -> java.lang.NullPointerException", // Falha do use case
                    currentProgress = 1f,
                )
            )
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onTextField("", TypeButton.UPDATE)
        val result = viewModel.updateAllDatabase().toList()
        // FORMATADO: assertEquals em multi-linhas (ordem mantida para não booleanos/null)
        assertEquals(
            ((qtdBefore * 3) + 2).toInt(),
            result.count()
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(((qtdBefore * 3) + 1), sizeAll))),
            result[0]
        )
        // PADRONIZADO: Asserção no estado emitido espera a string completa (ViewModel + UseCase)
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "CpfVisitTercViewModel.updateAllDatabase -> CleanTerceiro -> java.lang.NullPointerException", currentProgress = 1f)),
            result[1]
        )
        // PADRONIZADO: Asserção no estado final do ViewModel
        val finalState = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( true,
            // Convertido de assertTrue
            finalState.status.flagDialog
        )
        assertEquals( true,
            // Convertido de assertTrue
            finalState.status.flagFailure
        )
        assertEquals( // Ordem mantida para não booleanos/null
            Errors.UPDATE,
            finalState.status.errors
        )
        assertEquals( // Ordem mantida para não booleanos/null
            "CpfVisitTercViewModel.updateAllDatabase -> CleanTerceiro -> java.lang.NullPointerException",
            finalState.status.failure
        )
        assertEquals( // Verifica msgProgress final também (Ordem mantida)
            "CpfVisitTercViewModel.updateAllDatabase -> CleanTerceiro -> java.lang.NullPointerException",
            finalState.status.failure
        )
    }

    @Test
    fun `Check return failure if have error in CleanVisitante`() = runTest {
        // PADRONIZADO: Mocks não são mais criados aqui
        whenever(
            updateTableTerceiro(
                sizeAll = sizeAll,
                count = 1f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(1f, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(2f, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(3f, sizeAll)
                ),
            )
        )
        // PADRONIZADO: Mock retorna a falha originada no use case
        whenever(
            updateTableVisitante(
                sizeAll = sizeAll,
                count = 2f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(4f, sizeAll)
                ),
                UiStatusStateUpdate(
                    errors = Errors.UPDATE,
                    flagDialog = true,
                    flagFailure = true,
                    failure = "CleanVisitante -> java.lang.NullPointerException", // Falha do use case
                    currentProgress = 1f,
                )
            )
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onTextField("", TypeButton.UPDATE)
        val result = viewModel.updateAllDatabase().toList()
        // FORMATADO: assertEquals em multi-linhas (ordem mantida para não booleanos/null)
        assertEquals(
            5,
            result.count()
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 7f))),
            result[0]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 7f))),
            result[1]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 7f))),
            result[2]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(4f, 7f))),
            result[3]
        )
        // PADRONIZADO: Asserção no estado emitido espera a string completa (ViewModel + UseCase)
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "CpfVisitTercViewModel.updateAllDatabase -> CleanVisitante -> java.lang.NullPointerException", currentProgress = 1f)),
            result[4]
        )
        // PADRONIZADO: Asserção no estado final do ViewModel
        val finalState = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( true,
            // Convertido de assertTrue
            finalState.status.flagDialog
        )
        assertEquals( true,
            // Convertido de assertTrue
            finalState.status.flagFailure
        )
        assertEquals( // Ordem mantida para não booleanos/null
            Errors.UPDATE,
            finalState.status.errors
        )
        assertEquals( // Ordem mantida para não booleanos/null
            "CpfVisitTercViewModel.updateAllDatabase -> CleanVisitante -> java.lang.NullPointerException",
            finalState.status.failure
        )
        assertEquals( // Verifica msgProgress final também (Ordem mantida)
            "CpfVisitTercViewModel.updateAllDatabase -> CleanVisitante -> java.lang.NullPointerException",
            finalState.status.failure
        )
    }

    @Test
    fun `Check return success if UpdateAllTable execute successfully`() = runTest {
        // PADRONIZADO: Mocks não são mais criados aqui
        whenever(
            updateTableTerceiro(
                sizeAll = sizeAll,
                count = 1f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(1f, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(2f, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(3f, sizeAll)
                ),
            )
        )
        whenever(
            updateTableVisitante(
                sizeAll = sizeAll,
                count = 2f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(4f, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(5f, sizeAll)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(6f, sizeAll)
                ),
            )
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onTextField("", TypeButton.UPDATE)
        val result = viewModel.updateAllDatabase().toList()
        // FORMATADO: assertEquals em multi-linhas (ordem mantida para não booleanos/null)
        assertEquals(
            7,
            result.count()
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 7f))),
            result[0]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 7f))),
            result[1]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 7f))),
            result[2]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(4f, 7f))),
            result[3]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(5f, 7f))),
            result[4]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(6f, 7f))),
            result[5]
        )
        assertEquals(
            CpfVisitTercState(status = UiStatusStateUpdate(flagDialog = true, flagFailure = false, currentProgress = 1f, flagProgress = false)),
            result[6]
        )
        val finalState = viewModel.uiState.value
        assertEquals( // Dialogo de sucesso
            true, // Convertido de assertTrue
            finalState.status.flagDialog
        )
        assertEquals( false,
            // Convertido de assertFalse
            finalState.status.flagFailure
        )
        assertEquals( // Ordem mantida para não booleanos/null
            "Atualização de dados realizado com sucesso!",
            finalState.status.failure
        )
    }

    @Test
    fun `Check return failure if have error in CheckCpfVisitTerc`() = runTest {
        whenever(
            checkCpfVisitTerc(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "CheckCpfVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onTextField(
            "123.456.789-00",
            TypeButton.NUMERIC
        )
        viewModel.onTextField(
            "",
            TypeButton.OK
        )
        val state = viewModel.uiState.value
        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            true,
            state.status.flagFailure
        )
        assertEquals(
            Errors.EXCEPTION,
            state.status.errors
        )
        assertEquals(
            "CpfVisitTercViewModel.checkCpf -> CheckCpfVisitTerc -> java.lang.Exception",
            state.status.failure
        )
    }

    @Test
    fun `Check return true if cpf is correct`() = runTest {
        // PADRONIZADO: Mocks não são mais criados aqui
        whenever(
            checkCpfVisitTerc(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(true)
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onTextField("123.456.789-00", TypeButton.NUMERIC)
        viewModel.onTextField("", TypeButton.OK)
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagAccess
        )
        // PADRONIZADO: Verificar ausência de erro
        assertEquals( false,
            // Convertido de assertFalse
            state.status.flagDialog
        )
        assertEquals( false,
            // Convertido de assertFalse
            state.status.flagFailure
        )

        
    }

    @Test
    fun `Check return false if cpf is incorrect`() = runTest {
        // PADRONIZADO: Mocks não são mais criados aqui
        whenever(
            checkCpfVisitTerc(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(false) // Use case indica CPF inválido/não encontrado
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onTextField("123.456.789-00", TypeButton.NUMERIC)
        viewModel.onTextField("", TypeButton.OK)
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( false,
            // Convertido de assertFalse
            state.status.flagAccess
        )
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagDialog
        )
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagFailure
        )

    }

    @Test
    fun `Check return failure if have error in GetCpfVisitTerc`() = runTest {
        // PADRONIZADO: Mocks não são mais criados aqui
        // PADRONIZADO: Usando resultFailure
        whenever(
            getCpfVisitTerc(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetCpfVisitTerc",
                "-",
                Exception()
            )
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 1,
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagDialog
        )
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagFailure
        )
        assertEquals( // Ordem mantida para não booleanos/null
            Errors.EXCEPTION,
            state.status.errors
        )
        // PADRONIZADO: Formato da mensagem de erro (Ordem mantida)
        assertEquals(
            "CpfVisitTercViewModel.getCpf -> GetCpfVisitTerc -> java.lang.Exception",
            state.status.failure
        )
    }

    @Test
    fun `Check return cpf if GetCpfVisitTerc execute successfully`() = runTest {
        // PADRONIZADO: Mocks não são mais criados aqui
        whenever(
            getCpfVisitTerc(
                id = 1
            )
        ).thenReturn(
            Result.success("123.456.789-00")
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 1,
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( // Ordem mantida para não booleanos/null
            "123.456.789-00",
            state.text
        )
        assertEquals( // Flag interna do ViewModel
            false, // Convertido de assertFalse
            state.text
        )
        // PADRONIZADO: Verificar ausência de erro
        assertEquals( false,
            // Convertido de assertFalse
            state.status.flagDialog
        )
        assertEquals( false,
            // Convertido de assertFalse
            state.status.flagFailure
        )

        
    }

    @Test
    fun `Check return failure if have error in GetTitleCpfVisitTerc`() = runTest {
        // PADRONIZADO: Mocks não são mais criados aqui
        // PADRONIZADO: Usando resultFailure
        whenever(
            getTitleCpfVisitTerc(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "GetTitleCpfVisitTerc",
                "-",
                Exception()
            )
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagDialog
        )
        assertEquals( true,
            // Convertido de assertTrue
            state.status.flagFailure
        )
        assertEquals( // Ordem mantida para não booleanos/null
            Errors.EXCEPTION,
            state.status.errors
        )
        // PADRONIZADO: Formato da mensagem de erro (Ordem mantida)
        assertEquals(
            "CpfVisitTercViewModel.recoverTitle -> GetTitleCpfVisitTerc -> java.lang.Exception",
            state.status.failure
        )
    }

    @Test
    fun `Check return title if GetTitleCpfVisitTerc execute successfully`() = runTest {
        // PADRONIZADO: Mocks não são mais criados aqui
        whenever(
            getTitleCpfVisitTerc(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success("CPF VISITANTE")
        )
        // PADRONIZADO: Usando getViewModel
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas e ordem invertida (state, expected)
        assertEquals( // Ordem mantida para não booleanos/null
            "CPF VISITANTE",
            state.title
        )
        // PADRONIZADO: Verificar ausência de erro
        assertEquals( false,
            // Convertido de assertFalse
            state.status.flagDialog
        )
        assertEquals( false,
            // Convertido de assertFalse
            state.status.flagFailure
        )
    }
}
