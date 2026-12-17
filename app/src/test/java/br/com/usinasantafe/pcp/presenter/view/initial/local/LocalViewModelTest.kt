package br.com.usinasantafe.pcp.presenter.view.initial.local

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.entities.stable.Local
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.config.SetIdLocalConfig
import br.com.usinasantafe.pcp.domain.usecases.initial.GetLocalList
import br.com.usinasantafe.pcp.domain.usecases.update.UpdateTableLocal
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class LocalViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setIdLocalConfig = mock<SetIdLocalConfig>()
    private val getLocalList = mock<GetLocalList>()
    private val updateTableLocal = mock<UpdateTableLocal>()
    private val viewModel = LocalViewModel(
        getLocalList,
        setIdLocalConfig,
        updateTableLocal
    )

    @Test
    fun `check return failure if RecoverLocals have failure`() = runTest {
        whenever(
            getLocalList()
        ).thenReturn(
            resultFailure(
                "RecoverLocals",
                "-",
                Exception()
            )
        )
        viewModel.list()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "LocalViewModel.localList -> RecoverLocals -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `check return name if RecoverNomeVigia is success`() = runTest {
        val locals = listOf(
            Local(
                idLocal = 1,
                descrLocal = "USINA"
            )
        )
        whenever(
            getLocalList()
        ).thenReturn(
            Result.success(
                locals
            )
        )
        viewModel.list()
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            locals,
            viewModel.uiState.value.locals
        )
    }
}
