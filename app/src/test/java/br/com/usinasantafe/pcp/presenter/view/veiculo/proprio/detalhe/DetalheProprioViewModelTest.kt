package br.com.usinasantafe.pcp.presenter.view.veiculo.proprio.detalhe

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.CloseMovProprio
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.GetDetalheProprio
import br.com.usinasantafe.pcp.presenter.navigation.Args
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class DetalheProprioViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getDetalheProprio = mock<GetDetalheProprio>()
    private val closeMovProprio = mock<CloseMovProprio>()
    private val viewModel = DetalheProprioViewModel(
        SavedStateHandle(
            mapOf(
                Args.ID_ARGS to 1
            )
        ),
        getDetalheProprio,
        closeMovProprio
    )

    @Test
    fun `Check return failure if have error in recoverDetalhe`() = runTest {
        whenever(
            getDetalheProprio(1)
        ).thenReturn(
            resultFailure(
                "GetDetalheProprio",
                "-",
                Exception()
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "DetalheProprioViewModel.recoverDetalhe -> GetDetalheProprio -> java.lang.Exception",
            state.status.failure
        )
    }

    @Test
    fun `Check return model if recoverDetalhe execute correctly`() = runTest {
        whenever(
            getDetalheProprio(1)
        ).thenReturn(
            Result.success(
                DetalheProprioModel(
                    dthr = "08/08/2024 12:00",
                    tipoMov = "ENTRADA",
                    veiculo = "2300",
                    veiculoSec = "2301 - 2302",
                    motorista = "19759 - ANDERSON DA SILVA DELGADO",
                    passageiro = "19035 - JOSE DONIZETE; 18017 - RONALDO;",
                    notaFiscal = "123456",
                    observ = "Teste Observ",
                    destino = "Teste Destino"
                )
            )
        )
        viewModel.recover()
        val state = viewModel.uiState.value
        assertEquals(
            "08/08/2024 12:00",
            state.dthr
        )
        assertEquals(
            "ENTRADA",
            state.tipoMov
        )
    }

    @Test
    fun `Check return failure if have error in CloseMovProprioOpen`() = runTest {
        whenever(
            closeMovProprio(1)
        ).thenReturn(
            resultFailure(
                "CloseMovProprio",
                "-",
                Exception()
            )
        )
        viewModel.onCloseMov()
        val state = viewModel.uiState.value
        assertEquals(
            true,
            state.status.flagDialog
        )
        assertEquals(
            "DetalheProprioViewModel.closeMov -> CloseMovProprio -> java.lang.Exception",
            state.status.failure
        )
    }

    @Test
    fun `Check return true if CloseMovProprioOpen execute correctly`() = runTest {
        whenever(
            closeMovProprio(1)
        ).thenReturn(
            Result.success(true)
        )
        viewModel.onCloseMov()
        val state = viewModel.uiState.value
        assertEquals(
            true,
            state.flagCloseMov
        )
    }
}
