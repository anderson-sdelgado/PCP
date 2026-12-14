package br.com.usinasantafe.pcp.presenter.view.veiculoProprio.nomecolab

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.common.GetNomeColab
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.SetMatricColab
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
class NomeColabViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getNomeColab = mock<GetNomeColab>()
    private val setMatricColab = mock<SetMatricColab>()
    private val viewModel = NomeColabViewModel(
        SavedStateHandle(
            mapOf(
                Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                Args.TYPE_OCUPANTE_ARGS to TypeOcupante.MOTORISTA.ordinal,
                Args.ID_ARGS to 0,
                Args.MATRIC_COLAB_ARGS to "19759"
            )
        ),
        getNomeColab,
        setMatricColab
    )

    @Test
    fun `Check set fields initial`() {
        assertEquals(
            FlowApp.ADD,
            viewModel.uiState.value.flowApp
        )
        assertEquals(
            TypeOcupante.MOTORISTA,
            viewModel.uiState.value.typeOcupante
        )
    }

    @Test
    fun `Check return failure if RecoverNomeColab have failure`() = runTest {
        whenever(
            getNomeColab("19759")
        ).thenReturn(
            resultFailure(
                "RecoverNomeColab",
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
            "NomeColabViewModel.returnNomeColab -> RecoverNomeColab - java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return name if RecoverNomeColab execute success`() = runTest {
        whenever(
            getNomeColab("19759")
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
            viewModel.uiState.value.nome
        )
    }

    @Test
    fun `Check return failure if SetMatricColab have failure in add Motorista`() = runTest {
        whenever(
            setMatricColab(
                matricColab = "19759",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetMatricColab",
                "-",
                Exception()
            )
        )
        viewModel.set()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "NomeColabViewModel.setMatric -> SetMatricColab - java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return name if SetMatricColab execute success in add Motorista`() = runTest {
        whenever(
            setMatricColab(
                matricColab = "19759",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        viewModel.set()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagAccess
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
    }

    @Test
    fun `Check return failure if SetMatricColab have failure in add Passag`() = runTest {
        whenever(
            setMatricColab(
                matricColab = "19759",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 0
            )
        ).thenReturn(
            resultFailure(
                "SetMatricColab",
                "-",
                Exception()
            )
        )
        val viewModel = NomeColabViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.PASSAGEIRO.ordinal,
                    Args.ID_ARGS to 0,
                    Args.MATRIC_COLAB_ARGS to "19759"
                )
            ),
            getNomeColab,
            setMatricColab
        )
        viewModel.set()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "NomeColabViewModel.setMatric -> SetMatricColab - java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return success if SetMatricColab execute success in add Passag`() = runTest {
        whenever(
            setMatricColab(
                matricColab = "19759",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val viewModel = NomeColabViewModel(
            SavedStateHandle(
                mapOf(
                    Args.FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    Args.TYPE_OCUPANTE_ARGS to TypeOcupante.PASSAGEIRO.ordinal,
                    Args.ID_ARGS to 0,
                    Args.MATRIC_COLAB_ARGS to "19759"
                )
            ),
            getNomeColab,
            setMatricColab
        )
        viewModel.set()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagAccess
        )
        assertEquals(
            false,
            viewModel.uiState.value.status.flagDialog
        )
    }

}
