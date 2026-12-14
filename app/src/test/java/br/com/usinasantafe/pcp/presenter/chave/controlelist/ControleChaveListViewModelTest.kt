package br.com.usinasantafe.pcp.presenter.view.chave.controlelist

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chave.GetMovChaveInsideList
import br.com.usinasantafe.pcp.domain.usecases.chave.StartRemoveMovChave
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
class ControleChaveListViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getHeader = mock<GetHeader>()
    private val getMovChaveInsideList = mock<GetMovChaveInsideList>()
    private val startRemoveMovChave = mock<StartRemoveMovChave>()

    private val viewModel = ControleChaveListViewModel(
        getHeader = getHeader,
        getMovChaveInsideList = getMovChaveInsideList,
        startRemoveMovChave = startRemoveMovChave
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
            "ControleChaveListViewModel.returnHeader -> GetHeader -> java.lang.Exception",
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
    fun `Check return failure if have error in GetMovChaveInsideList`() =
        runTest {
            whenever(
                getMovChaveInsideList()
            ).thenReturn(
                resultFailure(
                    "GetMovChaveInsideList",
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
                "ControleChaveListViewModel.recoverMovList -> GetMovChaveInsideList -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return true if GetMovChaveInsideList execute successfully`() =
        runTest {
            whenever(
                getMovChaveInsideList()
            ).thenReturn(
                Result.success(
                    listOf(
                        ControleChaveModel(
                            id = 1,
                            chave = "01 - SALA TI - TI",
                            dthr = "04/12/2024 10:20",
                            colab = "19795 - ANDERSON DA SILVA DELGADO"
                        )
                    )
                )
            )
            viewModel.list()
            val entityList = viewModel.uiState.value.controleChaveModelList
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
                "01 - SALA TI - TI",
                entity.chave
            )
        }

    @Test
    fun `Check return failure if have error in StartRemoveChave`() =
        runTest {
            whenever(
                startRemoveMovChave()
            ).thenReturn(
                resultFailure(
                    "StartRemoveChave",
                    "-",
                    Exception()
                )
            )
            viewModel.startMov()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "ControleChaveListViewModel.startMov -> StartRemoveChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return true if StartRemoveChave execute successfully`() =
        runTest {
            whenever(
                startRemoveMovChave()
            ).thenReturn(
                Result.success(Unit)
            )
            viewModel.startMov()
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
