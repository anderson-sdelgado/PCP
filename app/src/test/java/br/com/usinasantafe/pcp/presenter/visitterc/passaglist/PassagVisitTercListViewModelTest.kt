package br.com.usinasantafe.pcp.presenter.view.veiculoVisitTerc.passaglist

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc.CleanPassagVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc.DeletePassagVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc.GetPassagVisitTercList
import br.com.usinasantafe.pcp.presenter.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeOcupante
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class PassagVisitTercListViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val cleanPassagVisitTerc = mock<CleanPassagVisitTerc>()
    private val getPassagVisitTercList = mock<GetPassagVisitTercList>()
    private val deletePassagVisitTerc = mock<DeletePassagVisitTerc>()

    private fun getViewModel(
        savedStateHandle: SavedStateHandle
    ) = PassagVisitTercListViewModel(
        savedStateHandle,
        cleanPassagVisitTerc,
        getPassagVisitTercList,
        deletePassagVisitTerc
    )

    @Test
    fun `Check return failure if have error in CleanPassagVisitTerc`() = runTest {
        whenever(
            cleanPassagVisitTerc()
        ).thenReturn(
            resultFailure(
                "CleanPassagVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.recover(true)
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "PassagVisitTercListViewModel.cleanPassag -> CleanPassagVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        assertEquals(
            true,
            state.list.isEmpty()
        )
        assertEquals(
            false,
            state.flagDialogCheck
        )
        assertEquals(
            emptyList<PassagVisitTercModel>(),
            state.list
        )
    }

    @Test
    fun `Check return true if CleanPassagVisitTerc execute successfully`() = runTest {
        whenever(
            cleanPassagVisitTerc()
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.recover(true)
        val state = viewModel.uiState.value

        assertEquals(
            false,
            state.list.isEmpty()
        )
        assertEquals(
            false,
            state.status.flagDialog
        )

        assertEquals(
            false,
            state.flagDialogCheck
        )
        assertEquals(
            emptyList<PassagVisitTercModel>(),
            state.list
        )
    }

    @Test
    fun `Check return failure if have error in GetPassagVisitTercList`() = runTest {
        whenever(
            getPassagVisitTercList(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "GetPassagVisitTercList",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.recover(true)
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "PassagVisitTercListViewModel.recoverPassag -> GetPassagVisitTercList -> java.lang.Exception",
            state.status.failure
        )
        assertEquals(
            true,
            state.list.isEmpty()
        )
        assertEquals(
            false,
            state.flagDialogCheck
        )
        assertEquals(
            emptyList<PassagVisitTercModel>(),
            state.list
        )
    }

    @Test
    fun `Check return list if GetPassagVisitTercList execute successfully`() = runTest {
        val expectedList = listOf(
            PassagVisitTercModel(
                id = 1,
                cpf = "123.456.789-00",
                nome = "Nome"
            )
        )
        whenever(
            getPassagVisitTercList(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(expectedList)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.recover(true)
        val state = viewModel.uiState.value

        assertEquals(
            expectedList,
            state.list
        )
        assertEquals(
            false,
            state.status.flagDialog
        )
        assertEquals(
            true,
            state.list.isEmpty()
        )
        assertEquals(
            false,
            state.flagDialogCheck
        )
    }

    @Test
    fun `Check return failure if have error in DeletePassagVisitTerc`() = runTest {
        whenever(
            deletePassagVisitTerc(
                idVisitTerc = 1,
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "DeletePassagVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.setDelete(1)
        viewModel.onDelete()
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "PassagVisitTercListViewModel.deletePassag -> DeletePassagVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        assertEquals(
            true,
            state.list.isEmpty()
        )
        assertEquals(
            true,
            state.flagDialogCheck
        )
        assertEquals(
            emptyList<PassagVisitTercModel>(),
            state.list
        )
    }

    @Test
    fun `Check return true if DeletePassagVisitTerc execute successfully`() = runTest {
        val expectedListAfterDelete = listOf(
            PassagVisitTercModel(
                id = 2, // Simula que o item 1 foi removido
                cpf = "987.654.321-00",
                nome = "Outro Nome"
            )
        )
        whenever(
            deletePassagVisitTerc(
                idVisitTerc = 1,
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            getPassagVisitTercList(
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(expectedListAfterDelete)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.setDelete(1)
        viewModel.onDelete()
        val state = viewModel.uiState.value

        assertEquals(
            expectedListAfterDelete,
            state.list
        )
        assertEquals(
            false,
            state.flagDialogCheck
        )
        assertEquals(
            false,
            state.status.flagDialog
        )
        assertEquals(
            true,
            state.list.isEmpty()
        )
    }
}
