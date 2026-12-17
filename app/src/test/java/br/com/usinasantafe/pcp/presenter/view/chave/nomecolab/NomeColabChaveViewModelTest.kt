package br.com.usinasantafe.pcp.presenter.view.chave.nomecolab

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chave.SetMatricColabMovChave
import br.com.usinasantafe.pcp.domain.usecases.chave.StartReceiptMovChave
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
class NomeColabChaveViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getNomeColab = mock<GetNomeColab>()
    private val setMatricColabMovChave = mock<SetMatricColabMovChave>()
    private val startReceiptMovChave = mock<StartReceiptMovChave>()
    private fun getViewModel(
        savedStateHandle: SavedStateHandle = SavedStateHandle(
            mapOf(
                Args.MATRIC_COLAB_ARGS to "19759",
                Args.FLOW_APP_ARGS  to FlowApp.ADD.ordinal,
                Args.TYPE_MOV_ARGS to TypeMovKey.REMOVE.ordinal,
                Args.ID_ARGS to 0
            )
        )
    ) = NomeColabChaveViewModel(
        savedStateHandle,
        getNomeColab,
        setMatricColabMovChave,
        startReceiptMovChave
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
                "NomeColabChaveViewModel.returnNomeColab -> GetNomeColab -> java.lang.Exception",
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
    fun `setMatricColab - Check return failure if have error in SetMatricColab - REMOVE - ADD`() =
        runTest {
            whenever(
                setMatricColabMovChave(
                    matricColab = "19759",
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "ISetMatricColabMovChave",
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
                "NomeColabChaveViewModel.setMatricColab -> ISetMatricColabMovChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setMatricColab - Check return correct if function execute successfully - REMOVE - ADD`() =
        runTest {
            whenever(
                setMatricColabMovChave(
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
    fun `setMatricColab - Check return failure if have error in StartReceiptChave - RECEIPT - ADD`() =
        runTest {
            whenever(
                startReceiptMovChave(
                    1
                )
            ).thenReturn(
                resultFailure(
                    "StartReceiptChaveImpl",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.MATRIC_COLAB_ARGS to "19759",
                        Args.FLOW_APP_ARGS  to FlowApp.ADD.ordinal,
                        Args.TYPE_MOV_ARGS  to TypeMovKey.RECEIPT.ordinal,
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
                "NomeColabChaveViewModel.setMatricColab -> StartReceiptChaveImpl -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setMatricColab - Check return failure if have error in SetMatricColab - RECEIPT - ADD`() =
        runTest {
            whenever(
                startReceiptMovChave(
                    1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                setMatricColabMovChave(
                    matricColab = "19759",
                    flowApp = FlowApp.ADD,
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "ISetMatricColabMovChave",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel(
                SavedStateHandle(
                    mapOf(
                        Args.MATRIC_COLAB_ARGS to "19759",
                        Args.FLOW_APP_ARGS  to FlowApp.ADD.ordinal,
                        Args.TYPE_MOV_ARGS  to TypeMovKey.RECEIPT.ordinal,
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
                "NomeColabChaveViewModel.setMatricColab -> ISetMatricColabMovChave -> java.lang.Exception",
                viewModel.uiState.value.status.failure
            )
        }

    @Test
    fun `setMatricColab - Check return correct if function execute successfully - RECEIPT - ADD`() =
        runTest {
            whenever(
                startReceiptMovChave(
                    1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                setMatricColabMovChave(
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
                        Args.TYPE_MOV_ARGS  to TypeMovKey.RECEIPT.ordinal,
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
