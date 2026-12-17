package br.com.usinasantafe.pcp.presenter.view.initial.matricvigia

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.common.CheckMatricColab
import br.com.usinasantafe.pcp.domain.usecases.config.SetMatricVigiaConfig
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableColab
import br.com.usinasantafe.pcp.lib.Errors
import br.com.usinasantafe.pcp.lib.TypeButton
import br.com.usinasantafe.pcp.utils.percentage
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.utils.UiStatusStateUpdate
@ExperimentalCoroutinesApi
class MatricVigiaViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val checkMatricColab = mock<CheckMatricColab>()
    private val setMatricVigiaConfig = mock<SetMatricVigiaConfig>()
    private val updateTableColab = mock<UpdateTableColab>()
    private val viewModel = MatricVigiaViewModel(
        checkMatricColab,
        setMatricVigiaConfig,
        updateTableColab
    )

    @Test
    fun `Check add char in matricVigia`() {
        viewModel.onTextField(
            "19759",
            TypeButton.NUMERIC
        )
        assertEquals(
            "19759",
            viewModel.uiState.value.text
        )
    }

    @Test
    fun `Check remover and add char in matricVigia`() {
        viewModel.onTextField(
            "19759",
            TypeButton.NUMERIC
        )
        viewModel.onTextField(
            "APAGAR",
            TypeButton.CLEAN
        )
        viewModel.onTextField(
            "APAGAR",
            TypeButton.CLEAN
        )
        viewModel.onTextField(
            "APAGAR",
            TypeButton.CLEAN
        )
        viewModel.onTextField(
            "1",
            TypeButton.NUMERIC
        )
        assertEquals(
            "191",
            viewModel.uiState.value.text
        )
    }

    @Test
    fun `Check view msg if field is empty`() {
        viewModel.onTextField(
            "OK",
            TypeButton.OK
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            Errors.FIELD_EMPTY,
            viewModel.uiState.value.status.errors
        )
    }

    @Test
    fun `Check return failure if have error in CheckMatricColab`() = runTest {
        whenever(
            checkMatricColab("19759")
        ).thenReturn(
            resultFailure(
                "CheckMatricColab",
                "-",
                Exception()
            )
        )
        viewModel.onTextField(
            "19759",
            TypeButton.NUMERIC
        )
        viewModel.onTextField(
            "OK",
            TypeButton.OK
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            Errors.EXCEPTION,
            viewModel.uiState.value.status.errors
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagFailure
        )
        assertEquals(
            "MatricVigiaViewModel.setMatricVigia -> CheckMatricColab -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return failure if have error in SetMatricVigiaConfig`() = runTest {
        whenever(
            checkMatricColab("19759")
        ).thenReturn(
            Result.success(true)
        )
        whenever(
            setMatricVigiaConfig("19759")
        ).thenReturn(
            resultFailure(
                "SetMatricVigiaConfig",
                "-",
                Exception()
            )
        )
        viewModel.onTextField(
            "19759",
            TypeButton.NUMERIC
        )
        viewModel.onTextField(
            "OK",
            TypeButton.OK
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            Errors.EXCEPTION,
            viewModel.uiState.value.status.errors
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagFailure
        )
        assertEquals(
            "MatricVigiaViewModel.setMatricVigia -> SetMatricVigiaConfig -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return false if matric is invalid`() = runTest {
        whenever(
            checkMatricColab("19759")
        ).thenReturn(
            Result.success(true)
        )
        viewModel.onTextField(
            "19759",
            TypeButton.NUMERIC
        )
        viewModel.onTextField(
            "OK",
            TypeButton.OK
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagAccess
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagFailure
        )
    }

    @Test
    fun `Check return true if matric is valid`() = runTest {
        whenever(
            checkMatricColab("19759")
        ).thenReturn(
            Result.success(false)
        )
        viewModel.onTextField(
            "19759",
            TypeButton.NUMERIC
        )
        viewModel.onTextField(
            "OK",
            TypeButton.OK
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagAccess
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagFailure
        )
    }

    @Test
    fun `Check return failure datasource if have error in usecase CleanColab is datasource`() =
        runTest {
            whenever(
                updateTableColab(
                    count = 1f,
                    sizeAll = 4f
                )
            ).thenReturn(
                flowOf(
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(1f, 4f)
                    ),
                    UiStatusStateUpdate(
                        errors = Errors.UPDATE,
                        flagDialog = true,
                        flagFailure = true,
                        failure = "CleanColab -> java.lang.NullPointerException",
                        currentProgress = 1f,
                    )
                )
            )
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(
                2,
                result.count()
            )
            assertEquals(
                MatricVigiaState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            assertEquals(
                MatricVigiaState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "MatricVigiaViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException", currentProgress = 1f)),
                result[1]
            )
        }

    @Test
    fun `Check return failure usecase in onChanged if have error in usecase CleanColab`() =
        runTest {
            whenever(
                updateTableColab(
                    count = 1f,
                    sizeAll = 4f
                )
            ).thenReturn(
                flowOf(
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(1f, 4f)
                    ),
                    UiStatusStateUpdate(
                        errors = Errors.UPDATE,
                        flagDialog = true,
                        flagFailure = true,
                        failure = "CleanColab -> java.lang.NullPointerException",
                        currentProgress = 1f,
                    )
                )
            )
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(
                2,
                result.count()
            )
            assertEquals(
                MatricVigiaState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            assertEquals(
                MatricVigiaState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "MatricVigiaViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException", currentProgress = 1f)),
                result[1]
            )
            viewModel.onTextField(
                "ATUALIZAR DADOS",
                TypeButton.UPDATE
            )
            assertEquals(
                "MatricVigiaViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return success in updateAllDatabase if all update run correctly`() = runTest {
        whenever(
            updateTableColab(
                count = 1f,
                sizeAll = 4f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(1f, 4f)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(2f, 4f)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(3f, 4f)
                ),
            )
        )
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(
            4,
            result.count()
        )
        assertEquals(
            MatricVigiaState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
            result[0]
        )
        assertEquals(
            MatricVigiaState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 4f))),
            result[1]
        )
        assertEquals(
            MatricVigiaState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 4f))),
            result[2]
        )
        assertEquals(
            MatricVigiaState(status = UiStatusStateUpdate(flagDialog = true, flagProgress = false, flagFailure = false, currentProgress = 1f)),
            result[3]
        )
    }

    @Test
    fun `Check return success if onChanged update is success`() = runTest {
        whenever(
            updateTableColab(
                count = 1f,
                sizeAll = 4f
            )
        ).thenReturn(
            flowOf(
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(1f, 4f)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(2f, 4f)
                ),
                UiStatusStateUpdate(
                    flagProgress = true,
                    currentProgress = percentage(3f, 4f)
                ),
            )
        )
        viewModel.onTextField("ATUALIZAR DADOS", TypeButton.UPDATE)
        assertEquals(true, viewModel.uiState.value.status.flagDialog)
        assertEquals(
            "Atualização de dados realizado com sucesso!",
            viewModel.uiState.value.status.failure
        )
    }

}
