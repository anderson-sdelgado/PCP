package br.com.usinasantafe.pcp.presenter.view.configuration.menuinicial

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.common.GetStatusSend
import br.com.usinasantafe.pcp.domain.usecases.config.CheckAccessMain
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class MenuInicialViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()


    private val checkAccessMain = mock<CheckAccessMain>()
    private val getStatusSend = mock<GetStatusSend>()
    private val viewModel = MenuInicialViewModel(
        checkAccessMain,
        getStatusSend
    )

    @Test
    fun `check return failure if checkAccess have failure`() = runTest {
        whenever(
            checkAccessMain()
        ).thenReturn(
            resultFailure(
                "CheckAccessMain",
                "-",
                Exception()
            )
        )
        viewModel.onCheckAccess()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagFailure
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagAccess
        )
        assertEquals(
            "MenuInicialViewModel.checkAccess -> CheckAccessMain -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `check blocked access`() = runTest {
        whenever(
            checkAccessMain()
        ).thenReturn(
            Result.success(false)
        )
        viewModel.onCheckAccess()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagFailure
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagAccess
        )
    }

    @Test
    fun `check access granted`() = runTest {
        whenever(
            checkAccessMain()
        ).thenReturn(
            Result.success(true)
        )
        viewModel.onCheckAccess()
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagFailure
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagAccess
        )
    }

}
