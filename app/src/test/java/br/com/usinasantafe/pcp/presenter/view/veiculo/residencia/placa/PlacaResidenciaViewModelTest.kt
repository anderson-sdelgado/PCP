package br.com.usinasantafe.pcp.presenter.view.veiculo.residencia.placa

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure // Já presente
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.GetPlacaResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.SetPlacaResidencia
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
class PlacaResidenciaViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // PADRONIZADO: Mocks declarados como propriedades da classe
    private val getPlacaResidencia = mock<GetPlacaResidencia>()
    private val setResidencia = mock<SetPlacaResidencia>()

    // PADRONIZADO: Helper function usa os mocks da classe
    private fun createViewModel(
        savedStateHandle: SavedStateHandle
    ) = PlacaResidenciaViewModel(
        savedStateHandle,
        getPlacaResidencia, // Usa o mock da classe
        setResidencia  // Usa o mock da classe
    )

    @Test
    fun `Check return failure if fields is empty`() {
        // PADRONIZADO: Chamada simplificada para createViewModel
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.set()
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações de falha (adaptado para validação interna)
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
    }

    @Test
    fun `Check return failure if have error in set`() = runTest {
        whenever(
            setResidencia(
                placa = "AAA0000",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            // PADRONIZADO: Usando resultFailure
            resultFailure(
                "SetPlacaResidencia",
                "-",
                Exception()
            )
        )
        // PADRONIZADO: Chamada simplificada para createViewModel
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onChanged("AAA0000")
        viewModel.set()
        val state = viewModel.uiState.value
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "PlacaResidenciaViewModel.set -> SetPlacaResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check access true if set execute successfully`() = runTest { // Nome ajustado para clareza
        whenever(
            setResidencia(
                placa = "AAA0000",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        // PADRONIZADO: Chamada simplificada para createViewModel
        val viewModel = createViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )
        viewModel.onChanged("AAA0000")
        viewModel.set()
        val state = viewModel.uiState.value
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações completas de sucesso
        assertEquals( true,
            // Padronizado
            state.status.flagAccess
        )
        assertEquals( false,
            // Padronizado
            state.status.flagDialog
        )
        
    }

    @Test
    fun `Check return failure if have error in GetPlaca`() = runTest {
        whenever(
            getPlacaResidencia(
                id = 1
            )
        ).thenReturn(
            // PADRONIZADO: Usando resultFailure
            resultFailure(
                "GetPlacaResidencia",
                "-",
                Exception()
            )
        )
        // PADRONIZADO: Chamada simplificada para createViewModel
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
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações completas de falha
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "PlacaResidenciaViewModel.recover -> GetPlacaResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return placa if GetPlaca execute successfully`() = runTest {
        whenever(
            getPlacaResidencia(
                id = 1
            )
        ).thenReturn(
            Result.success("AAA-0000")
        )
        // PADRONIZADO: Chamada simplificada para createViewModel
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
        // FORMATADO: assertEquals em multi-linhas
        // PADRONIZADO: Verificações completas de sucesso (adaptado para recuperação de dados)
        assertEquals( "AAA-0000",
            // Padronizado
            state.text
        )
        assertEquals( false,
            // Padronizado
            state.status.flagDialog
        )
        
    }
}
