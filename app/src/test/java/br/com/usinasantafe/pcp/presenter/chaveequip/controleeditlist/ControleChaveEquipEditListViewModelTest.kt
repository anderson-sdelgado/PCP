package br.com.usinasantafe.pcp.presenter.view.chaveEquip.controleeditlist

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.presenter.model.ControleChaveEquipModel
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.CloseAllMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.GetMovChaveEquipOpenList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

@ExperimentalCoroutinesApi
class ControleChaveEquipEditListViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getMovChaveEquipOpenList = mock<GetMovChaveEquipOpenList>()
    private val closeAllMovChaveEquip = mock<CloseAllMovChaveEquip>()
    private val viewModel = ControleChaveEquipEditListViewModel(
        getMovChaveEquipOpenList,
        closeAllMovChaveEquip
    )

    @Test
    fun `recoverControleChaveEquipOpenList - Check return failure if have error in GetMovChaveEquipOpenList`() =
        runTest {
            whenever(
                getMovChaveEquipOpenList()
            ).thenReturn(
                resultFailure(
                    "GetMovChaveEquipOpenList",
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
                "ControleChaveEquipEditListViewModel.recoverMovOpenList -> GetMovChaveEquipOpenList -> java.lang.Exception",
                state.status.failure
            )
        }

    @Test
    fun `recoverControleChaveEquipOpenList - Check return correct if function execute successfully`() =
        runTest {
            val list = listOf(
                ControleChaveEquipModel(
                    id = 1,
                    dthr = "08/08/2024 12:00",
                    tipoMov = "RETIRADA",
                    equip = "Trator",
                    colab = "Anderson da Silva Delgado"
                )
            )
            whenever(
                getMovChaveEquipOpenList()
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
                "Trator",
                model.equip
            )
            assertEquals(
                "Anderson da Silva Delgado",
                model.colab
            )
        }

    @Test
    fun `closeAllMov - Check return failure if have error in CloseAllMovChaveEquip`() =
        runTest {
            whenever(
                closeAllMovChaveEquip()
            ).thenReturn(
                resultFailure(
                    "CloseAllMovChaveEquip",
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
                "ControleChaveEquipEditListViewModel.closeAllMov -> CloseAllMovChaveEquip -> java.lang.Exception",
                state.status.failure
            )
        }

    @Test
    fun `closeAllMov - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                closeAllMovChaveEquip()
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
