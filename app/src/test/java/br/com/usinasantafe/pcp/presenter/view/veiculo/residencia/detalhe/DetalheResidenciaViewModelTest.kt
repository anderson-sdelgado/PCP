package br.com.usinasantafe.pcp.presenter.view.veiculo.residencia.detalhe

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.CloseMovResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.GetDetalheResidencia
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.utils.resultFailure // Adicionado/Confirmado como a importação correta
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class DetalheResidenciaViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // Mocks movidos para fora das funções de teste
    private val getDetalheResidencia = mock<GetDetalheResidencia>()
    private val closeMovResidencia = mock<CloseMovResidencia>()

    // Função helper para criar o ViewModel
    private fun createViewModel(savedStateHandle: SavedStateHandle) = DetalheResidenciaViewModel(
        savedStateHandle,
        getDetalheResidencia,
        closeMovResidencia
    )

    @Test
    fun `Check return failure if have error in recoverDetalhe`() = runTest {
        whenever(
            getDetalheResidencia(1)
        ).thenReturn(
            resultFailure(
                "GetDetalheResidencia",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertEquals( true,
            state.status.flagDialog
        )
        assertEquals( "DetalheResidenciaViewModel.recoverDetalhe -> GetDetalheResidencia -> java.lang.Exception",
            state.status.failure
        )
    }

    @Test
    fun `Check return model if recoverDetalhe execute correctly`() = runTest {
        val detalheModel = DetalheResidenciaModel(
            id = 1,
            dthr = "08/08/2024 12:00",
            tipoMov = "ENTRADA",
            veiculo = "GOL",
            placa = "AAA-0000",
            motorista = "19759 - ANDERSON DA SILVA DELGADO",
            observ = "Teste Observ",
        )
        whenever(getDetalheResidencia(1)).thenReturn(
            Result.success(detalheModel)
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.ID_ARGS to 1
                ),
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertEquals( false,
            state.status.flagDialog
        )
        assertEquals( "08/08/2024 12:00",
            // Padronizado
            state.dthr
        )
        assertEquals( "ENTRADA",
            // Padronizado
            state.tipoMov
        )
        assertEquals( "GOL",
            // Padronizado
            state.veiculo
        )
        assertEquals( "AAA-0000",
            // Padronizado
            state.placa
        )
        assertEquals( "19759 - ANDERSON DA SILVA DELGADO",
            // Padronizado
            state.motorista
        )
        assertEquals( "Teste Observ",
            // Padronizado
            state.observ
        )
        
    }

    @Test
    fun `Check return failure if have error in CloseMovResidencia`() = runTest { // Nome do teste ligeiramente ajustado
        whenever(
            closeMovResidencia(1)
        ).thenReturn(
            resultFailure(
                "CloseMovResidencia",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.ID_ARGS to 1
                ),
            )
        )
        viewModel.onCloseMov()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "DetalheResidenciaViewModel.closeMov -> CloseMovResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return true if CloseMovResidencia execute correctly`() = runTest { // Nome do teste ligeiramente ajustado
        whenever(closeMovResidencia(1)).thenReturn(
            Result.success(true)
        )
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.ID_ARGS to 1
                ),
            )
        )
        viewModel.onCloseMov()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( true,
            // Padronizado
            state.flagCloseMov
        )
        
    }
}
