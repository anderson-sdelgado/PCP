package br.com.usinasantafe.pcp.presenter.view.chaveEquip.observ

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.GetObservMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.SaveMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.SetObservMovChaveEquip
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
class ObservChaveEquipViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setMovChaveEquip = mock<SetObservMovChaveEquip>()
    private val saveMovChaveEquip = mock<SaveMovChaveEquip>()
    private val getObservMovChaveEquip = mock<GetObservMovChaveEquip>()

    private fun getViewModel(
        savedStateHandle: SavedStateHandle = SavedStateHandle(
            mapOf(
                Args.FLOW_APP_ARGS  to FlowApp.ADD.ordinal,
                Args.TYPE_MOV_ARGS  to TypeMovKey.RECEIPT.ordinal,
                Args.ID_ARGS to 0
            )
        )
    ) = ObservChaveEquipViewModel(
        savedStateHandle,
        setMovChaveEquip,
        saveMovChaveEquip,
        getObservMovChaveEquip
    )

    @Test
    fun `set - Check return failure if have error in SetObservMovChave - RECEIPT - ADD`() =
        runTest {
            whenever(
                setMovChaveEquip(
                    flowApp = FlowApp.ADD,
                    id = 0,
                    observ = null
                )
            ).thenReturn(
                resultFailure(
                    "ISetObservMovChaveEquip",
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
                "ObservChaveEquipViewModel.set -> ISetObservMovChaveEquip -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `set - Check return failure if have error in SaveMovChave - RECEIPT - ADD`() =
        runTest {
            whenever(
                setMovChaveEquip(
                    flowApp = FlowApp.ADD,
                    id = 0,
                    observ = null
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                saveMovChaveEquip(
                    typeMov = TypeMovKey.RECEIPT,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "ISaveMovChave",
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
                "ObservChaveEquipViewModel.set -> ISaveMovChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `set - Check return correct if function execute successfully - RECEIPT - ADD`() =
        runTest {
            whenever(
                setMovChaveEquip(
                    flowApp = FlowApp.ADD,
                    id = 0,
                    observ = null
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                saveMovChaveEquip(
                    typeMov = TypeMovKey.RECEIPT,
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
    fun `getObserv - Check return failure if have error in GetObservMovChaveEquip`() =
        runTest {
            whenever(
                getObservMovChaveEquip(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IGetObservMovChaveEquip",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS  to FlowApp.CHANGE.ordinal,
                        Args.TYPE_MOV_ARGS  to TypeMovKey.RECEIPT.ordinal,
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
                "ObservChaveEquipViewModel.getObserv -> IGetObservMovChaveEquip -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `getObserv - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                getObservMovChaveEquip(
                    id = 1
                )
            ).thenReturn(
                Result.success("OBSERV")
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.FLOW_APP_ARGS  to FlowApp.CHANGE.ordinal,
                        Args.TYPE_MOV_ARGS  to TypeMovKey.RECEIPT.ordinal,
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
