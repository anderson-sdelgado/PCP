package br.com.usinasantafe.pcp.presenter.view.chave.chavelist

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chave.GetChaveList
import br.com.usinasantafe.pcp.domain.usecases.chave.SetIdChaveMovChave
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableChave
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableLocalTrab
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.Errors
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.percentage
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

import br.com.usinasantafe.pcp.presenter.model.*
import br.com.usinasantafe.pcp.utils.UiStatusStateUpdate
@ExperimentalCoroutinesApi
class ChaveListGetViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getChaveList = mock<GetChaveList>()
    private val updateTableChave = mock<UpdateTableChave>()
    private val updateTableLocalTrab = mock<UpdateTableLocalTrab>()
    private val setIdChaveMovChave = mock<SetIdChaveMovChave>()
    private fun getViewModel(
        savedStateHandle: SavedStateHandle = SavedStateHandle(
            mapOf(
                Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                Args.ID_ARGS to 0,
            )
        )
    ) = ChaveListViewModel(
        savedStateHandle = savedStateHandle,
        getChaveList = getChaveList,
        updateTableChave = updateTableChave,
        updateTableLocalTrab = updateTableLocalTrab,
        setIdChaveMovChave = setIdChaveMovChave
    )
    private val sizeAll = 7f

    @Test
    fun `recoverList - Check return failure if have error in GetChaveList`() =
        runTest {
            whenever(
                getChaveList()
            ).thenReturn(
                resultFailure(
                    "GetChaveList",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel()
            viewModel.list()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "ChaveListViewModel.recoverList -> GetChaveList -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `recoverList - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                getChaveList()
            ).thenReturn(
                Result.success(
                    listOf(
                        ChaveModel(
                            1,
                            "01 - SALA TI - TI"
                        ),
                    )
                )
            )
            val viewModel = getViewModel()
            viewModel.list()
            val list = viewModel.uiState.value.list
            assertEquals(
                1,
                list[0].id
            )
            val model = list[0]
            assertEquals(
                "01 - SALA TI - TI",
                model.description
            )
        }

    @Test
    fun `onFieldChanged - Check filter list correctly and reset when empty`() =
        runTest {
            whenever(
                getChaveList()
            ).thenReturn(
                Result.success(
                    listOf(
                        ChaveModel(1, "01 - SALA TI - TI"),
                        ChaveModel(2, "02 - PORTARIA - ENTRADA"),
                    )
                )
            )
            val viewModel = getViewModel()
            viewModel.list()

            // Filter
            viewModel.onFieldChanged("SALA")
            assertEquals(true, viewModel.uiState.value.flagFilter)
            assertEquals("SALA", viewModel.uiState.value.field)
            assertEquals(1, viewModel.uiState.value.list.size)
            assertEquals("01 - SALA TI - TI", viewModel.uiState.value.list[0].description)

            // Reset / Clear filter
            viewModel.onFieldChanged("")
            assertEquals(false, viewModel.uiState.value.flagFilter)
            assertEquals("", viewModel.uiState.value.field)
            assertEquals(2, viewModel.uiState.value.list.size)
        }

    @Test
    fun `updateDatabase - Check return failure if have error in UpdateChave`() =
        runTest {
            whenever(
                updateTableChave(
                    count = 1f,
                    sizeAll = sizeAll
                )
            ).thenReturn(
                flowOf(
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(1f, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        errors = Errors.UPDATE,
                        flagDialog = true,
                        flagFailure = true,
                        failure = "CleanChave -> java.lang.NullPointerException",
                        currentProgress = 1f,
                    )
                )
            )
            val viewModel = getViewModel()
            viewModel.updateDatabase()
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(
                2,
                result.count()
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, sizeAll))),
                result[0]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "ChaveListViewModel.updateAllDatabase -> CleanChave -> java.lang.NullPointerException", currentProgress = 1f)),
                result[1]
            )
            assertEquals(
                "ChaveListViewModel.updateAllDatabase -> CleanChave -> java.lang.NullPointerException",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `updateDatabase - Check return failure if have error in UpdateLocalTrab`() =
        runTest {
            whenever(
                updateTableChave(
                    sizeAll = sizeAll,
                    count = 1f
                )
            ).thenReturn(
                flowOf(
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(1f, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(2f, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(3f, sizeAll)
                    ),
                )
            )
            whenever(
                updateTableLocalTrab(
                    count = 2f,
                    sizeAll = sizeAll
                )
            ).thenReturn(
                flowOf(
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(4f, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        errors = Errors.UPDATE,
                        flagDialog = true,
                        flagFailure = true,
                        failure = "CleanLocalTrab -> java.lang.NullPointerException",
                        currentProgress = 1f,
                    )
                )
            )
            val viewModel = getViewModel()
            viewModel.updateDatabase()
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(
                5,
                result.count()
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 7f))),
                result[0]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 7f))),
                result[1]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 7f))),
                result[2]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(4f, 7f))),
                result[3]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(errors = Errors.UPDATE, flagDialog = true, flagFailure = true, failure = "ChaveListViewModel.updateAllDatabase -> CleanLocalTrab -> java.lang.NullPointerException", currentProgress = 1f)),
                result[4]
            )
            assertEquals(
                "ChaveListViewModel.updateAllDatabase -> CleanLocalTrab -> java.lang.NullPointerException",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `Check return success if UpdateAllTable execute successfully`() =
        runTest {
            whenever(
                updateTableChave(
                    sizeAll = sizeAll,
                    count = 1f
                )
            ).thenReturn(
                flowOf(
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(1f, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(2f, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(3f, sizeAll)
                    ),
                )
            )
            whenever(
                updateTableLocalTrab(
                    sizeAll = sizeAll,
                    count = 2f
                )
            ).thenReturn(
                flowOf(
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(4f, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(5f, sizeAll)
                    ),
                    UiStatusStateUpdate(
                        flagProgress = true,
                        currentProgress = percentage(6f, sizeAll)
                    ),
                )
            )
            val viewModel = getViewModel()
            viewModel.updateDatabase()
            val result = viewModel.updateAllDatabase().toList()
            assertEquals(
                7,
                result.count()
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(1f, 7f))),
                result[0]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(2f, 7f))),
                result[1]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(3f, 7f))),
                result[2]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(4f, sizeAll))),
                result[3]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(5f, sizeAll))),
                result[4]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagProgress = true, currentProgress = percentage(6f, sizeAll))),
                result[5]
            )
            assertEquals(
                ChaveListState(status = UiStatusStateUpdate(flagDialog = true, flagProgress = false, flagFailure = false, currentProgress = 1f)),
                result[6]
            )
            assertEquals(
                "Atualização de dados realizado com sucesso!",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setIdChave - Check return failure if have error in Usecase SetIdChave`() =
        runTest {
            whenever(
                setIdChaveMovChave(
                    idChave = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "SetIdChaveMov",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel()
            viewModel.set(1)
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "ChaveListViewModel.setIdChave -> SetIdChaveMov -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setIdChave - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                setIdChaveMovChave(
                    idChave = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val viewModel = getViewModel()
            viewModel.set(1)
            assertEquals(
                true,
                viewModel.uiState.value.status.flagAccess
            )
        }

}
