package br.com.usinasantafe.pcp.presenter.view.veiculoResidencia.moveditlist

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia.CloseAllMovResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia.GetMovEquipResidenciaOpenList
import br.com.usinasantafe.pcp.utils.resultFailure // Adicionado/Confirmado
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class MovEquipResidenciaEditListViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // Mocks movidos para fora das funções de teste
    private val getMovEquipResidenciaOpenList = mock<GetMovEquipResidenciaOpenList>()
    private val closeAllMovResidencia = mock<CloseAllMovResidencia>()

    // Função helper para criar o ViewModel
    private fun createViewModel() = MovEquipResidenciaEditListViewModel(
        getMovEquipResidenciaOpenList,
        closeAllMovResidencia
    )

    @Test
    fun `Check return failure if have error in GetMovEquipResidenciaOpenList`() = runTest {
        whenever(
            getMovEquipResidenciaOpenList()
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "GetMovEquipResidenciaOpenList",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel()
        viewModel.recover()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "MovEquipResidenciaEditListViewModel.recoverMovEquipEditList -> GetMovEquipResidenciaOpenList -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return list if GetMovEquipResidenciaOpenList execute correctly`() = runTest {
        val list = listOf(
            MovEquipResidenciaModel(
                id = 1,
                dthr = "08/08/2024 12:00",
                motorista = "Anderson da Silva Delgado",
                veiculo = "GOL",
                placa = "ABC-1234"
            )
        )
        whenever(getMovEquipResidenciaOpenList()).thenReturn(
            Result.success(list)
        )
        val viewModel = createViewModel()
        viewModel.recover()
        val state = viewModel.uiState.value
        val listMov = state.list
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( 1,
            // Padronizado
            listMov.size
        )
        assertEquals( "GOL",
            // Padronizado
            listMov[0].veiculo
        )
        assertEquals( list,
            // Padronizado
            listMov
        )
        
    }

    @Test
    fun `Check return failure if have error in CloseAllMovResidencia`() = runTest { // Nome do teste ajustado
        whenever(
            closeAllMovResidencia()
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "CloseAllMovResidencia",
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel()
        viewModel.onCloseAllMov()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "MovEquipResidenciaEditListViewModel.closeAllMov -> CloseAllMovResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return true if CloseAllMovResidencia execute correctly`() = runTest { // Nome do teste ajustado
        whenever(
            closeAllMovResidencia()
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = createViewModel()
        viewModel.onCloseAllMov()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.flagCloseAllMov
        )
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        
    }
}
