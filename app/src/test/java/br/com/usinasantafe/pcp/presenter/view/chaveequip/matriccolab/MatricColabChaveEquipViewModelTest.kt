package br.com.usinasantafe.pcp.presenter.view.chaveEquip.matriccolab

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.GetMatricColabMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.common.CheckMatricColab
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableColab
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.Errors
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeButton
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.percentage
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

import br.com.usinasantafe.pcp.utils.UiStatusStateUpdate
@ExperimentalCoroutinesApi
class MatricColabChaveEquipViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val updateTableColab = mock<UpdateTableColab>()
    private val checkMatricColab = mock<CheckMatricColab>()
    private val getMatricColabMovChaveEquip = mock<GetMatricColabMovChaveEquip>()
    private fun getViewModel(
        savedStateHandle: SavedStateHandle = SavedStateHandle(
            mapOf(
                Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                Args.TYPE_MOV_ARGS to TypeMovKey.RECEIPT.ordinal,
                Args.ID_ARGS to 0
            )
        )
    ) = MatricColabChaveEquipViewModel(
        savedStateHandle,
        updateTableColab,
        checkMatricColab,
        getMatricColabMovChaveEquip
    )

    @Test
    fun `Check add numeric with click in buttons`() =
        runTest {
            val viewModel = getViewModel()
            viewModel.onTextField("1", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("7", TypeButton.NUMERIC)
            viewModel.onTextField("5", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            assertEquals(
                "19759",
                viewModel.uiState.value.text
            )
        }

    @Test
    fun `Check clean if click in button clear`() =
        runTest {
            val viewModel = getViewModel()
            viewModel.onTextField("1", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("7", TypeButton.NUMERIC)
            viewModel.onTextField("5", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("", TypeButton.CLEAN)
            viewModel.onTextField("", TypeButton.CLEAN)
            assertEquals(
                "197",
                viewModel.uiState.value.text
            )
        }

    @Test
    fun `Check return failure if click in button ok and matricColab is empty`() =
        runTest {
            val viewModel = getViewModel()
            viewModel.onTextField("", TypeButton.OK)
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                true,
                viewModel.uiState.value.status.flagFailure
            )
            assertEquals(
                Errors.FIELD_EMPTY,
                viewModel.uiState.value.status.errors
            )
        }

    @Test
    fun `Check return failure usecase in onChanged if have error in usecase UpdateColab`() =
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
            val viewModel = getViewModel()
            val result = viewModel.updateAllDatabase().toList()
            Assert.assertEquals(2, result.count())
            Assert.assertEquals(
                MatricColabChaveEquipState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            Assert.assertEquals(
                MatricColabChaveEquipState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "MatricColabChaveEquipViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException", currentProgress = 1f)),
                result[1]
            )
            viewModel.onTextField("ATUALIZAR DADOS", TypeButton.UPDATE)
            Assert.assertEquals(
                "MatricColabChaveEquipViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return success in updateAllDatabase if all update run correctly`() =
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
                        flagProgress = true,
                        currentProgress = percentage(2f, 4f)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(3f, 4f)
                    ),
                )
            )
            val viewModel = getViewModel()
            val result = viewModel.updateAllDatabase().toList()
            Assert.assertEquals(4, result.count())
            Assert.assertEquals(
                MatricColabChaveEquipState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            Assert.assertEquals(
                MatricColabChaveEquipState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 4f))),
                result[1]
            )
            Assert.assertEquals(
                MatricColabChaveEquipState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 4f))),
                result[2]
            )
            Assert.assertEquals(
                MatricColabChaveEquipState(status = UiStatusStateUpdate(flagDialog = true, flagProgress = false, flagFailure = false, currentProgress = 1f)),
                result[3]
            )
            viewModel.onTextField("ATUALIZAR DADOS", TypeButton.UPDATE)
            Assert.assertEquals(true, viewModel.uiState.value.status.flagDialog)
            Assert.assertEquals(
                "Atualização de dados realizado com sucesso!",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setMatricColab - Check return failure if have error in CheckMatricColab`() =
        runTest {
            whenever(
                checkMatricColab("19759")
            ).thenReturn(
                resultFailure(
                    "CheckMatricColab",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel()
            viewModel.onTextField("1", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("7", TypeButton.NUMERIC)
            viewModel.onTextField("5", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("", TypeButton.OK)
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                true,
                viewModel.uiState.value.status.flagFailure
            )
            assertEquals(
                Errors.EXCEPTION,
                viewModel.uiState.value.status.errors
            )
            assertEquals(
                "MatricColabChaveEquipViewModel.setMatricColab -> CheckMatricColab -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setMatricColab - Check return false if function execute successfully but access is denied`() =
        runTest {
            whenever(
                checkMatricColab("19759")
            ).thenReturn(
                Result.success(false)
            )
            val viewModel = getViewModel()
            viewModel.onTextField("1", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("7", TypeButton.NUMERIC)
            viewModel.onTextField("5", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("", TypeButton.OK)
            assertEquals(
                false,
                viewModel.uiState.value.status.flagAccess
            )
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                true,
                viewModel.uiState.value.status.flagFailure
            )
            assertEquals(
                Errors.INVALID,
                viewModel.uiState.value.status.errors
            )
        }

    @Test
    fun `setMatricColab - Check return true if function execute successfully and free access`() =
        runTest {
            whenever(
                checkMatricColab("19759")
            ).thenReturn(
                Result.success(true)
            )
            val viewModel = getViewModel()
            viewModel.onTextField("1", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("7", TypeButton.NUMERIC)
            viewModel.onTextField("5", TypeButton.NUMERIC)
            viewModel.onTextField("9", TypeButton.NUMERIC)
            viewModel.onTextField("", TypeButton.OK)
            assertEquals(
                true,
                viewModel.uiState.value.status.flagAccess
            )
            assertEquals(
                false,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                false,
                viewModel.uiState.value.status.flagFailure
            )
        }

    @Test
    fun `getMatricColab - Check return failure if have error in GetMatricColabMovChaveEquip`() =
        runTest {
            whenever(
                getMatricColabMovChaveEquip(1)
            ).thenReturn(
                resultFailure(
                    "GetMatricColabMovChave",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                        Args.TYPE_MOV_ARGS to TypeMovKey.RECEIPT.ordinal,
                        Args.ID_ARGS to 1
                    )
                )
            )
            viewModel.recover()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                true,
                viewModel.uiState.value.status.flagFailure
            )
            assertEquals(
                Errors.EXCEPTION,
                viewModel.uiState.value.status.errors
            )
            assertEquals(
                "MatricColabChaveEquipViewModel.getMatricColab -> GetMatricColabMovChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `getMatricColab - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                getMatricColabMovChaveEquip(1)
            ).thenReturn(
                Result.success("19759")
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                        Args.TYPE_MOV_ARGS to TypeMovKey.RECEIPT.ordinal,
                        Args.ID_ARGS to 1
                    )
                )
            )
            viewModel.recover()
            assertEquals(
                "19759",
                viewModel.uiState.value.text
            )
            assertEquals(
                false,
                viewModel.uiState.value.status.flagDialog
            )
        }
}
