package br.com.usinasantafe.pcp.presenter.view.chave.controleeditlist

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chave.CloseAllMovChave
import br.com.usinasantafe.pcp.domain.usecases.chave.GetMovChaveOpenList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class ControleChaveEditListViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getMovChaveOpenList = mock<GetMovChaveOpenList>()
    private val closeAllMovChave = mock<CloseAllMovChave>()
    private val viewModel = ControleChaveEditListViewModel(
        getMovChaveOpenList,
        closeAllMovChave
    )

    @Test
    fun `recoverControleChaveOpenList - Check return failure if have error in GetMovChaveOpenList`() =
        runTest {
            whenever(
                getMovChaveOpenList()
            ).thenReturn(
                resultFailure(
                    "GetMovChaveOpenList",
                    "-",
                    Exception()
                )
            )
            viewModel.list()
            val state = viewModel.uiState.value
            assertEquals(
                true,
                state.status.flagDialog
            )
            assertEquals(
                "ControleChaveEditListViewModel.recoverMovOpenList -> GetMovChaveOpenList -> java.lang.Exception",
                state.status.failure
            )
        }

    @Test
    fun `recoverControleChaveOpenList - Check return correct if function execute successfully`() =
        runTest {
            val list = listOf(
                ControleChaveModel(
                    id = 1,
                    dthr = "08/08/2024 12:00",
                    tipoMov = "RETIRADA",
                    chave = "Chave 1",
                    colab = "Anderson da Silva Delgado"
                )
            )
            whenever(
                getMovChaveOpenList()
            ).thenReturn(
                Result.success(
                    list
                )
            )
            viewModel.list()
            val state = viewModel.uiState.value
            assertEquals(
                false,
                state.status.flagDialog
            )
            val listState = state.list
            assertEquals(
                1,
                listState.size
            )
            val model = listState[0]
            assertEquals(
                1,
                model.id
            )
            assertEquals(
                "08/08/2024 12:00",
                model.dthr
            )
            assertEquals(
                "RETIRADA",
                model.tipoMov
            )
            assertEquals(
                "Chave 1",
                model.chave
            )
            assertEquals(
                "Anderson da Silva Delgado",
                model.colab
            )
        }

    @Test
    fun `closeAllMov - Check return failure if have error in CloseAllMovChave`() =
        runTest {
            whenever(
                closeAllMovChave()
            ).thenReturn(
                resultFailure(
                    "CloseAllMovChave",
                    "-",
                    Exception()
                )
            )
            viewModel.onCloseAllMov()
            val state = viewModel.uiState.value
            assertEquals(
                true,
                state.status.flagDialog
            )
            assertEquals(
                "ControleChaveEditListViewModel.closeAllMov -> CloseAllMovChave -> java.lang.Exception",
                state.status.failure
            )
        }

    @Test
    fun `closeAllMov - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                closeAllMovChave()
            ).thenReturn(
                Result.success(Unit)
            )
            viewModel.onCloseAllMov()
            val state = viewModel.uiState.value
            assertEquals(
                false,
                state.status.flagDialog
            )
            assertEquals(
                true,
                state.flagCloseAllMov
            )
        }
}
