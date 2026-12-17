package br.com.usinasantafe.pcp.presenter.view.initial.menuapont

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.entities.stable.Fluxo
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.common.GetHeader
import br.com.usinasantafe.pcp.domain.usecases.common.CloseAllMov
import br.com.usinasantafe.pcp.domain.usecases.common.GetStatusSend
import br.com.usinasantafe.pcp.domain.usecases.initial.GetFlowList
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class MenuApontViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getFlowList = mock<GetFlowList>()
    private val getHeader = mock<GetHeader>()
    private val closeAllMov = mock<CloseAllMov>()
    private val getStatusSend = mock<GetStatusSend>()
    private val viewModel = MenuApontViewModel(
        getFlowList = getFlowList,
        getHeader = getHeader,
        closeAllMov = closeAllMov,
        getStatusSend = getStatusSend
    )

    @Test
    fun `Check return failure if recoverHeader have failure`() = runTest {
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
            "MenuApontViewModel.returnHeader -> GetHeader -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return failure if closeAllMovOpen have failure`() = runTest {
        whenever(
            closeAllMov()
        ).thenReturn(
            resultFailure(
                "CloseAllMovOpen",
                "-",
                Exception()
            )
        )
        viewModel.onCloseAllMovOpen()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "MenuApontViewModel.closeAllMovOpen -> CloseAllMovOpen -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return Splash if closeAllMovOpen execute correctly`() = runTest {
        whenever(
            closeAllMov()
        ).thenReturn(
            Result.success(Unit)
        )
        viewModel.onCloseAllMovOpen()
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            true,
            viewModel.uiState.value.flagReturn
        )
    }

    @Test
    fun `FlowList - Check return failure if have error in GetFlowList`() =
        runTest {
            whenever(
                getFlowList()
            ).thenReturn(
                resultFailure(
                    "GetFlowList",
                    "-",
                    Exception()
                )
            )
            viewModel.flowList()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "MenuApontViewModel.flowList -> GetFlowList -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `FlowList - Check return list if GetFlowList execute successfully`() =
        runTest {
            whenever(
                getFlowList()
            ).thenReturn(
                Result.success(
                    listOf(
                        Fluxo(
                            idFluxo = 1,
                            descrFluxo = "MOV. EQUIP. PRÓPRIO"
                        )
                    )
                )
            )
            viewModel.flowList()
            val list = viewModel.uiState.value.flows
            assertEquals(
                1,
                list.size
            )
            val entity = list[0]
            assertEquals(
                "MOV. EQUIP. PRÓPRIO",
                entity.descrFluxo
            )
        }

}
