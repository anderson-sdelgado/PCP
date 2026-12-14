package br.com.usinasantafe.pcp.presenter.view.chaveEquip.nomecolab

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.SetMatricColabMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.StartRemoveMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.common.GetNomeColab
import br.com.usinasantafe.pcp.presenter.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class NomeColabChaveEquipViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getNomeColab = mock<GetNomeColab>()
    private val setMatricColabMovChaveEquip = mock<SetMatricColabMovChaveEquip>()
    private val startRemoveMovChaveEquip = mock<StartRemoveMovChaveEquip>()
    private fun getViewModel(
        savedStateHandle: SavedStateHandle = SavedStateHandle(
            mapOf(
                Args.MATRIC_COLAB_ARGS to "19759",
                Args.FLOW_APP_ARGS  to FlowApp.ADD.ordinal,
                Args.TYPE_MOV_ARGS to TypeMovKey.RECEIPT.ordinal,
                Args.ID_ARGS to 0
            )
        )
    ) = NomeColabChaveEquipViewModel(
        savedStateHandle,
        getNomeColab,
        setMatricColabMovChaveEquip,
        startRemoveMovChaveEquip
    )

    @Test
    fun `returnNomeColab - Check return failure if have error in GetNomeColab`() =
        runTest {
            whenever(
                getNomeColab("19759")
            ).thenReturn(
                resultFailure(
                    "GetNomeColab",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel()
            viewModel.recover()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "NomeColabChaveEquipViewModel.returnNomeColab -> GetNomeColab -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `returnNomeColab - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                getNomeColab("19759")
            ).thenReturn(
                Result.success("ANDERSON DA SILVA DELGADO")
            )
            val viewModel = getViewModel()
            viewModel.recover()
            assertEquals(
                "ANDERSON DA SILVA DELGADO",
                viewModel.uiState.value.nomeColab
            )
        }

    @Test
    fun `setMatricColab - Check return failure if have error in SetMatricColab - RECEIPT - ADD`() =
        runTest {
            whenever(
                setMatricColabMovChaveEquip(
                    matricColab = "19759",
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "ISetMatricColabMovChaveEquip",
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
                "NomeColabChaveEquipViewModel.setMatricColab -> ISetMatricColabMovChaveEquip -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setMatricColab - Check return correct if function execute successfully - RECEIPT - ADD`() =
        runTest {
            whenever(
                setMatricColabMovChaveEquip(
                    matricColab = "19759",
                    flowApp = FlowApp.ADD,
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
    fun `setMatricColab - Check return failure if have error in StartReceiptChave - REMOVE - ADD`() =
        runTest {
            whenever(
                startRemoveMovChaveEquip(
                    1
                )
            ).thenReturn(
                resultFailure(
                    "IStartReceiptChaveEquip",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.MATRIC_COLAB_ARGS to "19759",
                        Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                        Args.TYPE_MOV_ARGS to TypeMovKey.REMOVE.ordinal,
                        Args.ID_ARGS to 1
                    )
                )
            )
            viewModel.set()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "NomeColabChaveEquipViewModel.setMatricColab -> IStartReceiptChaveEquip -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setMatricColab - Check return failure if have error in SetMatricColab - REMOVE - ADD`() =
        runTest {
            whenever(
                startRemoveMovChaveEquip(
                    1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                setMatricColabMovChaveEquip(
                    matricColab = "19759",
                    flowApp = FlowApp.ADD,
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "ISetMatricColabMovChaveEquip",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.MATRIC_COLAB_ARGS to "19759",
                        Args.FLOW_APP_ARGS  to FlowApp.ADD.ordinal,
                        Args.TYPE_MOV_ARGS  to TypeMovKey.REMOVE.ordinal,
                        Args.ID_ARGS to 1
                    )
                )
            )
            viewModel.set()
            assertEquals(
                true,
                viewModel.uiState.value.status.flagDialog
            )
            assertEquals(
                "NomeColabChaveEquipViewModel.setMatricColab -> ISetMatricColabMovChaveEquip -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setMatricColab - Check return correct if function execute successfully - REMOVE - ADD`() =
        runTest {
            whenever(
                startRemoveMovChaveEquip(
                    1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                setMatricColabMovChaveEquip(
                    matricColab = "19759",
                    flowApp = FlowApp.ADD,
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.MATRIC_COLAB_ARGS to "19759",
                        Args.FLOW_APP_ARGS  to FlowApp.ADD.ordinal,
                        Args.TYPE_MOV_ARGS  to TypeMovKey.REMOVE.ordinal,
                        Args.ID_ARGS to 1
                    )
                )
            )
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

}
