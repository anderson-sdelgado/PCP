package br.com.usinasantafe.pcp.presenter.view.veiculo.visitTerc.tipo

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.SetTipoVisitTerc
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class TipoVisitTercViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val setTipoVisitTerc = mock<SetTipoVisitTerc>()

    private fun getViewModel() = TipoVisitTercViewModel(setTipoVisitTerc)

    @Test
    fun `Check return failure if have error on set type visit terc`() = runTest {
        whenever(
            setTipoVisitTerc(
                TypeVisitTerc.TERCEIRO
            )
        ).thenReturn(
            resultFailure(
                "SetTipoVisitTerc",
                "-",
                Exception()
            )
        )
        val viewModel = getViewModel()

        viewModel.set(
            TypeVisitTerc.TERCEIRO
        )
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "TipoVisitTercViewModel.setTypeVisitTerc -> SetTipoVisitTerc -> java.lang.Exception",
            state.status.failure
        )
        assertEquals(
            false,
            state.status.flagAccess
        )
    }

    @Test
    fun `Check return true if set type visit terc execute success`() = runTest {
        whenever(
            setTipoVisitTerc(TypeVisitTerc.TERCEIRO)
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = getViewModel()

        viewModel.set(TypeVisitTerc.TERCEIRO)
        val state = viewModel.uiState.value

        assertEquals(
            true,
            state.status.flagAccess
        )
        assertEquals(
            false,
            state.status.flagDialog
        )
        
    }

}
