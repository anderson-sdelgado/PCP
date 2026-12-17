package br.com.usinasantafe.pcp.presenter.view.chaveEquip.controlelist

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.GetMovChaveEquipInsideList
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.StartReceiptMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.common.GetHeader
import br.com.usinasantafe.pcp.presenter.model.HeaderModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class ControleChaveEquipListViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getHeader = mock<GetHeader>()
    private val getMovChaveEquipInsideList = mock<GetMovChaveEquipInsideList>()
    private val startReceiptMovChaveEquip = mock<StartReceiptMovChaveEquip>()

    private val viewModel = ControleChaveEquipListViewModel(
        getHeader,
        getMovChaveEquipInsideList,
        startReceiptMovChaveEquip
    )

    @Test
    fun `Check return failure if have error in getHeader`() = runTest {
        whenever(
            getHeader()
        ).thenReturn(
            resultFailure(
                "GetHeader",
                "-",
                Exception()
            )
        )
        viewModel.recover()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "ControleChaveEquipListViewModel.returnHeader -> GetHeader - java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return true if GetHeader execute successfully`() =
        runTest {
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
            viewModel.recover()
            assertEquals(
                "19759 - Anderson da Silva Delgado",
                viewModel.uiState.value.descrVigia
            )
            assertEquals(
                "1 - Usina",
                viewModel.uiState.value.descrLocal
            )
        }

    @Test
    fun `Check return failure if have error in GetControleChaveEquipRemoveList`() =
        runTest {
            whenever(
                getMovChaveEquipInsideList()
            ).thenReturn(
                resultFailure(
                    "GetControleChaveEquipRemoveList",
                    "-",
                    Exception()
                )
            )
            viewModel.list()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "ControleChaveEquipListViewModel.recoverMovList -> GetControleChaveEquipRemoveList - java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return true if GetControleChaveRemoveList execute successfully`() =
        runTest {
            whenever(
                getMovChaveEquipInsideList()
            ).thenReturn(
                Result.success(
                    listOf(
                        ControleChaveEquipModel(
                            id = 1,
                            equip = "200 - TRATOR",
                            dthr = "04/12/2024 10:20",
                            colab = "19795 - ANDERSON DA SILVA DELGADO"
                        )
                    )
                )
            )
            viewModel.list()
            val entityList = viewModel.uiState.value.list
            assertEquals(
                1,
                entityList.size
            )
            val entity = entityList[0]
            assertEquals(
                1,
                entity.id
            )
            assertEquals(
                "200 - TRATOR",
                entity.equip
            )
        }

    @Test
    fun `Check return failure if have error in StartRemoveChave`() =
        runTest {
            whenever(
                startReceiptMovChaveEquip()
            ).thenReturn(
                resultFailure(
                    "StartReceiptMovChaveEquip",
                    "-",
                    Exception()
                )
            )
            viewModel.onStartMov()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "ControleChaveEquipListViewModel.startMov -> StartReceiptMovChaveEquip - java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return true if StartRemoveChave execute successfully`() =
        runTest {
            whenever(
                startReceiptMovChaveEquip()
            ).thenReturn(
                Result.success(Unit)
            )
            viewModel.onStartMov()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagAccess
            )
            assertEquals(
                false,
                viewModel.uiState.value.status.flagDialog
            )
        }
}
