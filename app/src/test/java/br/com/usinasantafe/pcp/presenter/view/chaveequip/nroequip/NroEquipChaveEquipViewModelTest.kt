package br.com.usinasantafe.pcp.presenter.view.chaveEquip.nroequip

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.GetNroEquipMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.SetIdEquipMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.common.CheckNroEquip
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableEquip
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.Errors
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeButton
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
class NroEquipChaveEquipViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val checkNroEquip = mock<CheckNroEquip>()
    private val setIdEquipMovChaveEquip = mock<SetIdEquipMovChaveEquip>()
    private val updateTableEquip = mock<UpdateTableEquip>()
    private val getNroEquipMovChaveEquip = mock<GetNroEquipMovChaveEquip>()

    private fun getViewModel(
        savedStateHandle: SavedStateHandle = SavedStateHandle(
            mapOf(
                Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                Args.ID_ARGS to 0
            )
        )
    ) = NroEquipChaveEquipViewModel(
        savedStateHandle,
        checkNroEquip,
        setIdEquipMovChaveEquip,
        updateTableEquip,
        getNroEquipMovChaveEquip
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
    fun `Check return failure if click in button ok and nroEquip is empty`() =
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
    fun `Check return failure usecase in onChanged if have error in usecase UpdateEquip`() =
        runTest {
            whenever(
                updateTableEquip(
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
                        failure = "CleanEquip -> java.lang.NullPointerException",
                        currentProgress = 1f,
                    )
                )
            )
            val viewModel = getViewModel()
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(
                2, result.count()
            )
            assertEquals(
                NroEquipChaveEquipState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            assertEquals(
                NroEquipChaveEquipState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "NroEquipChaveEquipViewModel.updateAllDatabase -> CleanEquip -> java.lang.NullPointerException", currentProgress = 1f)),
                result[1]
            )
            viewModel.onTextField(
                "ATUALIZAR DADOS",
                TypeButton.UPDATE
            )
            assertEquals(
                "NroEquipChaveEquipViewModel.updateAllDatabase -> CleanEquip -> java.lang.NullPointerException",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return success in updateAllDatabase if all update run correctly`() =
        runTest {
            whenever(
                updateTableEquip(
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
                NroEquipChaveEquipState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            Assert.assertEquals(
                NroEquipChaveEquipState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 4f))),
                result[1]
            )
            Assert.assertEquals(
                NroEquipChaveEquipState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 4f))),
                result[2]
            )
            Assert.assertEquals(
                NroEquipChaveEquipState(status = UiStatusStateUpdate(flagDialog = true, flagProgress = false, flagFailure = false, currentProgress = 1f)),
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
    fun `setNroEquip - Check return failure if have error in CheckNroEquip`() =
        runTest {
            whenever(
                checkNroEquip("19759")
            ).thenReturn(
                resultFailure(
                    "CheckNroEquip",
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
                "NroEquipChaveEquipViewModel.setNroEquip -> CheckNroEquip -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setNroEquip - Check return false if function execute successfully but access is denied`() =
        runTest {
            whenever(
                checkNroEquip("19759")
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
    fun `setNroEquip - Check return failure if have error in SetIdEquipMovChaveEquip`() =
        runTest {
            whenever(
                checkNroEquip("19759")
            ).thenReturn(
                Result.success(true)
            )
            whenever(
                setIdEquipMovChaveEquip(
                    nroEquip = "19759",
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "SetIdEquipMovChaveEquip",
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
                "NroEquipChaveEquipViewModel.setNroEquip -> SetIdEquipMovChaveEquip -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }
    @Test
    fun `setNroEquip - Check return true if function execute successfully and free access`() =
        runTest {
            whenever(
                checkNroEquip("19759")
            ).thenReturn(
                Result.success(true)
            )
            whenever(
                setIdEquipMovChaveEquip(
                    nroEquip = "19759",
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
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
    fun `getNroEquip - Check return failure if have error in GetNroEquipMovChaveEquip`() =
        runTest {
            whenever(
                getNroEquipMovChaveEquip(1)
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
                "NroEquipChaveEquipViewModel.getNroEquip -> GetMatricColabMovChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `getNroEquip - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                getNroEquipMovChaveEquip(1)
            ).thenReturn(
                Result.success("19759")
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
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
