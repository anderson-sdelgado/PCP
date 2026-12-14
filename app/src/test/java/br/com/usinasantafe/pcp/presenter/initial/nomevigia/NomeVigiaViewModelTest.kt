package br.com.usinasantafe.pcp.presenter.view.initial.nomevigia

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.initial.GetNomeVigia
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class NomeVigiaViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getNomeVigia = mock<GetNomeVigia>()
    private val viewModel = NomeVigiaViewModel(getNomeVigia)

    @Test
    fun `check return failure if RecoverNomeVigia have failure`() = runTest {
        whenever(
            getNomeVigia()
        ).thenReturn(
            resultFailure(
                "GetNomeVigia",
                "-",
                Exception()
            )
        )
        viewModel.recover()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "NomeVigiaViewModel.returnNomeVigia -> GetNomeVigia -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `check return name if RecoverNomeVigia is success`() = runTest {
        whenever(
            getNomeVigia()
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        viewModel.recover()
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "ANDERSON DA SILVA DELGADO",
            viewModel.uiState.value.text
        )
    }
}
