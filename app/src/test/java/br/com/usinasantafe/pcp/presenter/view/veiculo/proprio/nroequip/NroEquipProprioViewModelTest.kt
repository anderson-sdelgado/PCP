package br.com.usinasantafe.pcp.presenter.view.veiculo.proprio.nroequip

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.common.CheckNroEquip
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.GetNroEquipProprio
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.SetIdEquipProprio
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableEquip
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.Errors
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeButton
import br.com.usinasantafe.pcp.lib.TypeEquip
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
class NroEquipProprioViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val checkNroEquip = mock<CheckNroEquip>()
    private val setIdEquipProprio = mock<SetIdEquipProprio>()
    private val updateTableEquip = mock<UpdateTableEquip>()
    private val getNroEquipProprio = mock<GetNroEquipProprio>()
    private fun getViewModel(
        savedStateHandle: SavedStateHandle
    ) = NroEquipProprioViewModel(
        savedStateHandle,
        checkNroEquip,
        setIdEquipProprio,
        updateTableEquip,
        getNroEquipProprio
    )

    @Test
    fun `Check add char in nroEquip`() {
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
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
    fun `Check remover and add char in nroEquip`() {
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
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
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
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
            Errors.FIELD_EMPTY,
            viewModel.uiState.value.status.errors
        )
    }

    @Test
    fun `Check return failure if have error in CheckNroEquipProprio`() = runTest {
        whenever(
            checkNroEquip("100")
        ).thenReturn(
            resultFailure(
                "CheckNroEquip",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
        viewModel.onTextField(
            "100",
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
            "NroEquipProprioViewModel.setNroEquip -> CheckNroEquip -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return false if matric is invalid`() = runTest {
        whenever(
            checkNroEquip("100")
        ).thenReturn(
            resultFailure(
                "CheckNroEquip",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
        viewModel.onTextField(
            "100",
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
        assertEquals(
            "NroEquipProprioViewModel.setNroEquip -> CheckNroEquip -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return true if nroEquip is valid`() = runTest {
        whenever(
            checkNroEquip("100")
        ).thenReturn(
            Result.success(true)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
        viewModel.onTextField(
            "100",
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
    fun `Check return failure if have error in SetEquipProprio `() = runTest {
        whenever(
            checkNroEquip("100")
        ).thenReturn(
            Result.success(true)
        )
        whenever(
            setIdEquipProprio(
                nroEquip = "100",
                flowApp = FlowApp.ADD,
                typeEquip = TypeEquip.VEICULO,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetIdEquipProprio",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
        viewModel.onTextField(
            "100",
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
            "NroEquipProprioViewModel.setNroEquip -> SetIdEquipProprio -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return true if nroEquip is valid and setEquipProprio execute success`() = runTest {
        whenever(
            checkNroEquip("100")
        ).thenReturn(
            Result.success(true)
        )
        whenever(
            setIdEquipProprio(
                nroEquip = "100",
                flowApp = FlowApp.ADD,
                typeEquip = TypeEquip.VEICULO,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
        viewModel.onTextField(
            "100",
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
    fun `Check return failure datasource if have error in usecase CleanEquip is datasource`() =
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
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                        Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                        Args.ID_ARGS to 0
                    )
                )
            )
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(2, result.count())
            assertEquals(
                NroEquipProprioState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            assertEquals(
                NroEquipProprioState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "NroEquipProprioViewModel.updateAllDatabase -> CleanEquip -> java.lang.NullPointerException", currentProgress = 1f)),
                result[1]
            )
        }

    @Test
    fun `Check return failure usecase in onChanged if have error in usecase CleanEquip`() =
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
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                        Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                        Args.ID_ARGS to 0
                    )
                )
            )
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(2, result.count())
            assertEquals(
                NroEquipProprioState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            assertEquals(
                NroEquipProprioState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "NroEquipProprioViewModel.updateAllDatabase -> CleanEquip -> java.lang.NullPointerException", currentProgress = 1f)),
                result[1]
            )
            viewModel.onTextField("ATUALIZAR DADOS", TypeButton.UPDATE)
            assertEquals(
                "NroEquipProprioViewModel.updateAllDatabase -> CleanEquip -> java.lang.NullPointerException",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return success in updateAllDatabase if all update run correctly`() = runTest {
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
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(4, result.count())
        assertEquals(
            NroEquipProprioState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
            result[0]
        )
        assertEquals(
            NroEquipProprioState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 4f))),
            result[1]
        )
        assertEquals(
            NroEquipProprioState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 4f))),
            result[2]
        )
        assertEquals(
            NroEquipProprioState(status = UiStatusStateUpdate(flagDialog = true, flagProgress = false, flagFailure = false, currentProgress = 1f)),
            result[3]
        )
    }

    @Test
    fun `Check return success if onChanged update is success`() = runTest {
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
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
        viewModel.onTextField(
            "ATUALIZAR DADOS",
            TypeButton.UPDATE
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "Atualização de dados realizado com sucesso!",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `check return failure usecase if have error in usecase GetNroEquip`() = runTest {
        whenever(
            getNroEquipProprio(1)
        ).thenReturn(
            resultFailure(
                "GetNroEquip",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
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
            "NroEquipProprioViewModel.getNroEquip -> GetNroEquip -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `check return nroEquip if GetNroEquip execute success`() = runTest {
        whenever(
            getNroEquipProprio(1)
        ).thenReturn(
            Result.success("100")
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.TYPE_EQUIP_ARGS to TypeEquip.VEICULO.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        assertEquals(
            "100",
            viewModel.uiState.value.text
        )
    }
}
