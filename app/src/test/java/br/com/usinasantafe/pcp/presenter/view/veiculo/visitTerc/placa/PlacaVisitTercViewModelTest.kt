package br.com.usinasantafe.pcp.presenter.view.veiculo.visitTerc.placa

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.GetPlacaVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.SetPlacaVisitTerc
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class PlacaVisitTercViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setVisitTerc = mock<SetPlacaVisitTerc>()
    private val getPlacaVisitTerc = mock<GetPlacaVisitTerc>()

    private fun getViewModel(
        savedStateHandle: SavedStateHandle
    ) = PlacaVisitTercViewModel(
        savedStateHandle,
        setVisitTerc,
        getPlacaVisitTerc
    )

    @Test
    fun `Check return failure if field is empty`() {
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.set()
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagDialog
        )

        assertEquals(
            "",
            state.text
        )
        assertEquals(
            true,
            state.text
        )
        assertEquals(
            false,
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return failure if have error in SetPlaca`() = runTest {
        whenever(
            setVisitTerc(
                placa = "AAA0000",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetPlacaVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.onChanged("AAA0000")
        viewModel.set()
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "PlacaVisitTercViewModel.set -> SetPlacaVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        assertEquals(
            "AAA0000",
            state.text
        )
        assertEquals(
            true,
            state.text
        )
        assertEquals(
            false,
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return true if SetPlaca execute success`() = runTest {
        whenever(
            setVisitTerc(
                placa = "AAA0000",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = getViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.ID_ARGS to 0,
                )
            )
        )

        viewModel.onChanged("AAA0000")
        viewModel.set()
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagAccess
        )
        assertEquals(
            false,
            state.status.flagDialog
        )

        assertEquals(
            "AAA0000",
            state.text
        )
        assertEquals(
            true,
            state.text
        )
    }

    @Test
    fun `Check return failure if have error in GetPlaca`() = runTest {
        whenever(
            getPlacaVisitTerc(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetPlacaVisitTerc",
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
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "PlacaVisitTercViewModel.recover -> GetPlacaVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        assertEquals(
            "",
            state.text
        )
        assertEquals(
            true,
            state.text
        )
        assertEquals(
            false,
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return placa if GetPlaca execute successfully`() = runTest {
        whenever(
            getPlacaVisitTerc(
                id = 1
            )
        ).thenReturn(
            Result.success("AAA0000")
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
        val state = viewModel.uiState.value

        assertEquals(
            "AAA0000",
            state.text
        )
        assertEquals(
            false,
            state.text
        )
        assertEquals(
            false,
            state.status.flagDialog
        )
        assertEquals(
            false,
            state.status.flagAccess
        )
    }
}
