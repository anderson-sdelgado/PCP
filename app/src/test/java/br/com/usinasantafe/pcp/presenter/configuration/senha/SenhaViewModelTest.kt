package br.com.usinasantafe.pcp.presenter.view.configuration.senha

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.config.CheckPassword
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class SenhaViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    val password = "12345"

    val checkPassword = mock<CheckPassword>()
    val viewModel = SenhaViewModel(checkPassword)

    @Test
    fun `check return failure if checkPassword have failure`() = runTest {
        whenever(
            checkPassword(password)
        ).thenReturn(
            resultFailure(
                "CheckPassword",
                "-",
                Exception()
            )
        )
        viewModel.onChanged(password)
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
            "SenhaViewModel.checkAccess -> CheckPassword -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `check blocked access`() = runTest {
        whenever(checkPassword(password)).thenReturn(
            Result.success(false)
        )
        viewModel.onChanged(password)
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
        whenever(checkPassword(password)).thenReturn(
            Result.success(true)
        )
        viewModel.onChanged(password)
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
