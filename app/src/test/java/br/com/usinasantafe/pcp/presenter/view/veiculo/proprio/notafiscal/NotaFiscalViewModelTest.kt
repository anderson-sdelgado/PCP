package br.com.usinasantafe.pcp.presenter.view.veiculo.proprio.notafiscal

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.GetNotaFiscalProprio
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.SetNotaFiscalProprio
import br.com.usinasantafe.pcp.presenter.navigation.Args
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeButton
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class NotaFiscalViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setNotaFiscalProprio = mock<SetNotaFiscalProprio>()
    private val getNotaFiscalProprio = mock<GetNotaFiscalProprio>()
    private val viewModel = NotaFiscalViewModel(
        SavedStateHandle(
            mapOf(
                Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                Args.ID_ARGS to 0,
            )
        ),
        setNotaFiscalProprio,
        getNotaFiscalProprio
    )

    @Test
    fun `Check return access true if button ok pressed`() = runTest {
        viewModel.onTextField(
            "OK",
            TypeButton.OK
        )
        assertEquals(
            true,
            viewModel.uiState.value.status.flagAccess
        )
    }

    @Test
    fun `Check return failure if have error in SetNotaFiscalProprio`() = runTest {
        whenever(
            setNotaFiscalProprio(
                notaFiscal = "123456",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetNotaFiscalProprio",
                "-",
                Exception()
            )
        )
        viewModel.onTextField(
            "123456",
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
            "NotaFiscalViewModel.setNotaFiscal -> SetNotaFiscalProprio -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return access true if SetNotaFiscalProprio execute successfully`() = runTest {
        whenever(
            setNotaFiscalProprio(
                notaFiscal = "123456",
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        viewModel.onTextField(
            "123456",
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
    }

    @Test
    fun `Check return failure if have error in GetNotaFiscalProprio`() = runTest {
        whenever(
            getNotaFiscalProprio(
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "GetNotaFiscalProprio",
                "-",
                Exception()
            )
        )
        val viewModel = NotaFiscalViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1,
                )
            ),
            setNotaFiscalProprio,
            getNotaFiscalProprio
        )
        viewModel.recover()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "NotaFiscalViewModel.getNotaFiscal -> GetNotaFiscalProprio -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }


    @Test
    fun `Check return observ if GetNotaFiscalProprio execute successfully`() = runTest {
        whenever(
            getNotaFiscalProprio(
                id = 1
            )
        ).thenReturn(
            Result.success("123456")
        )
        val viewModel = NotaFiscalViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    Args.ID_ARGS to 1,
                )
            ),
            setNotaFiscalProprio,
            getNotaFiscalProprio
        )
        viewModel.recover()
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "123456",
            viewModel.uiState.value.text
        )
    }
}
