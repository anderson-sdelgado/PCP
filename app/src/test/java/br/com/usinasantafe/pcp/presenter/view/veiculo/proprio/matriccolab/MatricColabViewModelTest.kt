package br.com.usinasantafe.pcp.presenter.view.veiculo.proprio.matriccolab

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.common.CheckMatricColab
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.GetMatricColab
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableColab
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.Errors
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeButton
import br.com.usinasantafe.pcp.lib.TypeOcupante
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
class MatricColabViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val checkMatricColab = mock<CheckMatricColab>()
    private val updateTableColab = mock<UpdateTableColab>()
    private val getMatricColab = mock<GetMatricColab>()
    private fun getViewModel(
        savedStateHandle: SavedStateHandle
    ) = MatricColabViewModel(
        savedStateHandle,
        checkMatricColab,
        updateTableColab,
        getMatricColab
    )

    @Test
    fun `Check add char in matricMotorista`() {
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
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
    fun `Check remover and add char in matricMotorista`() {
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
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
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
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
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0
                )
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
            "MatricColabViewModel.setMatricColab -> CheckMatricColab -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return true if matric is valid`() = runTest {
        whenever(
            checkMatricColab("19759")
        ).thenReturn(
            Result.success(true)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0
                )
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
    fun `Check return false if matric is invalid`() = runTest {
        whenever(
            checkMatricColab("19759")
        ).thenReturn(
            Result.success(false)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0
                )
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
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                        Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                        Args.ID_ARGS to 0
                    )
                )
            )
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(2, result.count())
            assertEquals(
                MatricColabState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            assertEquals(
                MatricColabState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "MatricColabViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException", currentProgress = 1f)),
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
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                        Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                        Args.ID_ARGS to 0
                    )
                )
            )
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(2, result.count())
            assertEquals(
                MatricColabState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
                result[0]
            )
            assertEquals(
                MatricColabState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "MatricColabViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException", currentProgress = 1f)),
                result[1]
            )
            viewModel.onTextField("ATUALIZAR DADOS", TypeButton.UPDATE)
            assertEquals(
                "MatricColabViewModel.updateAllDatabase -> CleanColab -> java.lang.NullPointerException",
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
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0
                )
            )
        )
        val result = viewModel.updateAllDatabase().toList()
        assertEquals(4, result.count())
        assertEquals(
            MatricColabState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 4f))),
            result[0]
        )
        assertEquals(
            MatricColabState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 4f))),
            result[1]
        )
        assertEquals(
            MatricColabState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 4f))),
            result[2]
        )
        assertEquals(
            MatricColabState(status = UiStatusStateUpdate(flagDialog = true, flagProgress = false, flagFailure = false, currentProgress = 1f)),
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
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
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
    fun `Check return failure usecase if have error in usecase GetMatricColab`() = runTest {
        whenever(
            getMatricColab(1)
        ).thenReturn(
            resultFailure(
                "GetMatricColab",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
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
            Errors.EXCEPTION,
            viewModel.uiState.value.status.errors
        )
        assertEquals(
            "MatricColabViewModel.getMatricColab -> GetMatricColab -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return matricColab if GetMatricColab execute with success`() = runTest {
        whenever(
            getMatricColab(1)
        ).thenReturn(
            Result.success("19759")
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 1
                )
            )
        )
        viewModel.recover()
        assertEquals(
            "19759",
            viewModel.uiState.value.text
        )
    }
}
