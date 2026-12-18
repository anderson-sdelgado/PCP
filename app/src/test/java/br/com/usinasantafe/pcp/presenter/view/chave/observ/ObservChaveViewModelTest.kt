package br.com.usinasantafe.pcp.presenter.view.chave.observ

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chave.GetObservMovChave
import br.com.usinasantafe.pcp.domain.usecases.chave.SaveMovChave
import br.com.usinasantafe.pcp.domain.usecases.chave.SetObservMovChave
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

@ExperimentalCoroutinesApi
class ObservChaveViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setMovChave = mock<SetObservMovChave>()
    private val saveMovChave = mock<SaveMovChave>()
    private val getObservMovChave = mock<GetObservMovChave>()
    private fun getViewModel(
        savedStateHandle: SavedStateHandle = SavedStateHandle(
            mapOf(
                Args.FLOW_APP_ARGS  to FlowApp.ADD.ordinal,
                Args.TYPE_MOV_ARGS  to TypeMovKey.REMOVE.ordinal,
                Args.ID_ARGS to 0
            )
        )
    ) = ObservChaveViewModel(
        savedStateHandle,
        setMovChave,
        saveMovChave,
        getObservMovChave
    )

    @Test
    fun `set - Check return failure if have error in SetObservMovChave - REMOVE - ADD`() =
        runTest {
            whenever(
                setMovChave(
                    flowApp = FlowApp.ADD,
                    id = 0,
                    observ = null
                )
            ).thenReturn(
                resultFailure(
                    "SetObservMovChave",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel()
            viewModel.set()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "ObservChaveViewModel.set -> SetObservMovChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `set - Check return failure if have error in SaveMovChave - REMOVE - ADD`() =
        runTest {
            whenever(
                setMovChave(
                    flowApp = FlowApp.ADD,
                    id = 0,
                    observ = null
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                saveMovChave(
                    typeMov = TypeMovKey.REMOVE,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "SaveMovChave",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel()
            viewModel.set()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "ObservChaveViewModel.set -> SaveMovChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `set - Check return correct if function execute successfully - REMOVE - ADD`() =
        runTest {
            whenever(
                setMovChave(
                    flowApp = FlowApp.ADD,
                    id = 0,
                    observ = null
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                saveMovChave(
                    typeMov = TypeMovKey.REMOVE,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val viewModel = getViewModel()
            viewModel.set()
            assertEquals(
                false,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                true,
                viewModel.uiState.value.status.flagAccess
            )
        }

    @Test
    fun `getObserv - Check return failure if have error in GetObservMovChave`() =
        runTest {
            whenever(
                getObservMovChave(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "GetObservMovChave",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS  to FlowApp.CHANGE.ordinal,
                        Args.TYPE_MOV_ARGS  to TypeMovKey.REMOVE.ordinal,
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
                "ObservChaveViewModel.getObserv -> GetObservMovChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `getObserv - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                getObservMovChave(
                    id = 1
                )
            ).thenReturn(
                Result.success("OBSERV")
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS  to FlowApp.CHANGE.ordinal,
                        Args.TYPE_MOV_ARGS  to TypeMovKey.REMOVE.ordinal,
                        Args.ID_ARGS to 1
                    )
                )
            )
            viewModel.recover()
            assertEquals(
                false,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "OBSERV",
                viewModel.uiState.value.text
            )
        }
}
