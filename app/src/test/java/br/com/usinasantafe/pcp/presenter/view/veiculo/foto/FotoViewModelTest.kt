package br.com.usinasantafe.pcp.presenter.view.veiculo.foto

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.common.AddFoto
import br.com.usinasantafe.pcp.domain.usecases.common.ListFoto
import br.com.usinasantafe.pcp.domain.usecases.common.RemoveFoto
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.FlowVeiculo
import br.com.usinasantafe.pcp.presenter.Args.FLOW_APP_ARGS
import br.com.usinasantafe.pcp.presenter.Args.FLOW_VEICULO_ARGS
import br.com.usinasantafe.pcp.presenter.Args.ID_ARGS
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class FotoViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val listFoto = mock<ListFoto>()
    private val addFoto = mock<AddFoto>()
    private val removeFoto = mock<RemoveFoto>()
    private val savedStateHandle = SavedStateHandle(
        mapOf(
            FLOW_VEICULO_ARGS to FlowVeiculo.PROPRIO.ordinal,
            FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
            ID_ARGS to 17
        )
    )
    private val viewModel = FotoViewModel(
        savedStateHandle,
        listFoto,
        addFoto,
        removeFoto
    )

    @Test
    fun `Check return fotos if recoverData execute successfully`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(listFoto(FlowVeiculo.PROPRIO, FlowApp.CHANGE, 17))
            .thenReturn(Result.success(fotos))

        viewModel.recoverData()

        assertEquals(fotos, viewModel.uiState.value.fotos)
    }

    @Test
    fun `Check return failure if recoverData have failure`() = runTest {
        whenever(listFoto(FlowVeiculo.PROPRIO, FlowApp.CHANGE, 17))
            .thenReturn(
                resultFailure(
                    "ListFoto",
                    "-",
                    Exception()
                )
            )

        viewModel.recoverData()

        assertEquals(true, viewModel.uiState.value.status.flagDialog)
    }

    @Test
    fun `Check addFoto updates state and calls addFoto usecase`() = runTest {
        whenever(addFoto("foto-3", FlowVeiculo.PROPRIO, FlowApp.CHANGE, 17))
            .thenReturn(Result.success(Unit))

        viewModel.addFoto("foto-3")

        assertEquals(listOf("foto-3"), viewModel.uiState.value.fotos)
    }

    @Test
    fun `Check removeFoto updates state and calls removeFoto usecase`() = runTest {
        whenever(removeFoto("foto-1", FlowVeiculo.PROPRIO, FlowApp.CHANGE, 17))
            .thenReturn(Result.success(Unit))

        viewModel.addFoto("foto-1")
        viewModel.removeFoto("foto-1")

        assertEquals(emptyList<String>(), viewModel.uiState.value.fotos)
    }

    @Test
    fun `Check setNewFoto updates newFoto state`() = runTest {
        viewModel.setNewFoto("foto-new")
        assertEquals("foto-new", viewModel.uiState.value.newFoto)
    }

    @Test
    fun `Check onCloseDialog resets dialog and failure flags`() = runTest {
        viewModel.onCloseDialog()
        assertEquals(false, viewModel.uiState.value.status.flagDialog)
        assertEquals(false, viewModel.uiState.value.status.flagFailure)
    }
}
