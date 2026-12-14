package br.com.usinasantafe.pcp.presenter.view.veiculoResidencia.movlist

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.common.GetHeader
import br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia.GetMovEquipResidenciaInsideList
import br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia.StartInputMovEquipResidencia
import br.com.usinasantafe.pcp.presenter.model.HeaderModel
import br.com.usinasantafe.pcp.utils.resultFailure // Adicionado/Confirmado
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class MovEquipResidenciaListViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    // Mocks movidos para fora das funções de teste
    private val getHeader = mock<GetHeader>()
    private val getMovEquipResidenciaInsideList = mock<GetMovEquipResidenciaInsideList>()
    private val startInputMovEquipResidencia = mock<StartInputMovEquipResidencia>() // Nome corrigido

    // Função helper para criar o ViewModel
    private fun createViewModel() = MovEquipResidenciaListViewModel(
        getHeader,
        getMovEquipResidenciaInsideList,
        startInputMovEquipResidencia // Usando nome corrigido
    )

    @Test
    fun `Check return failure if have error in getHeader`() = runTest {
        whenever(
            getHeader()
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "GetHeader", // Nome do Use Case que falhou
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
        assertEquals( "MovEquipResidenciaListViewModel.returnHeader -> GetHeader -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return Nome Vigia if getHeader execute correctly`() = runTest {
        whenever(
            getHeader()
        ).thenReturn(
            Result.success(
                HeaderModel(
                    descrVigia = "19759 - Anderson da Silva Delgado",
                    descrLocal = "1 - Usina"
                )
            )
        )
        val viewModel = createViewModel()
        viewModel.recover()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "19759 - Anderson da Silva Delgado",
            // Padronizado
            state.descrVigia
        )
        assertEquals( "1 - Usina",
            // Padronizado
            state.descrLocal
        )
        
    }

    @Test
    fun `Check return failure if have error in recoverMovEquipInputList`() = runTest {
        whenever(
            getMovEquipResidenciaInsideList()
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "GetMovEquipResidenciaInsideList", // Nome do Use Case que falhou
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel()
        viewModel.list()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "MovEquipResidenciaListViewModel.recoverMovEquipList -> GetMovEquipResidenciaInsideList -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return list if recoverMovEquipInputList execute correctly`() = runTest {
        val list = listOf(
            MovEquipResidenciaModel(
                id = 1,
                dthr = "DATA/HORA: 08/08/2024 12:00",
                motorista = "MOTORISTA: ANDERSON DA SILVA DELGADO",
                veiculo = "VEÍCULO: GOL",
                placa = "PLACA: ABC1234",
            )
        )
        whenever(getMovEquipResidenciaInsideList()).thenReturn(
            Result.success(list)
        )
        val viewModel = createViewModel()
        viewModel.list()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( false, // Garante que não houve diálogo de erro
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( 1,
            // Padronizado
            state.list.size
        )
        assertEquals( "DATA/HORA: 08/08/2024 12:00",
            // Padronizado
            state.list[0].dthr
        )
        assertEquals( list, // Compara a lista inteira
            // Padronizado
            state.list
        )
        
    }

    @Test
    fun `Check return failure if have error in startMovEquipResidencia`() = runTest {
        whenever(
            startInputMovEquipResidencia() // Usando nome corrigido
        ).thenReturn(
            // PADRONIZADO - Simulação de Falha
            resultFailure(
                "StartInputMovEquipResidencia", // Nome do Use Case que falhou
                "-",
                Exception()
            )
        )
        val viewModel = createViewModel()
        viewModel.onStartMov()
        val state = viewModel.uiState.value
        // FORMATADO: Todos assertEquals em multi-linhas
        assertEquals( true,
            // Padronizado
            state.status.flagDialog
        )
        assertEquals( "MovEquipResidenciaListViewModel.startMov -> StartInputMovEquipResidencia -> java.lang.Exception",
            // Padronizado
            state.status.failure
        )
    }

    @Test
    fun `Check return true if startMovEquipResidencia execute correctly`() = runTest {
        whenever(
            startInputMovEquipResidencia() // Usando nome corrigido
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = createViewModel()
        viewModel.onStartMov()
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
