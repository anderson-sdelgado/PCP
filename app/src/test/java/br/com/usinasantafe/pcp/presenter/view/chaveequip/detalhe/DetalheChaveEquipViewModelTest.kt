package br.com.usinasantafe.pcp.presenter.view.chaveEquip.detalhe

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.CloseMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.GetDetalheMovChaveEquip
import br.com.usinasantafe.pcp.presenter.navigation.Args
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class DetalheChaveEquipViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getDetalheMovChaveEquip = mock<GetDetalheMovChaveEquip>()
    private val closeMovChaveEquip = mock<CloseMovChaveEquip>()
    private fun getViewModel(
        savedStateHandle: SavedStateHandle =
            SavedStateHandle(
                mapOf(
                    Args.ID_ARGS to 1
                )
            ),
    ) = DetalheChaveEquipViewModel(
        saveStateHandle = savedStateHandle,
        getDetalheMovChaveEquip = getDetalheMovChaveEquip,
        closeMovChaveEquip = closeMovChaveEquip
    )

    @Test
    fun `recoverDetalhe - Check return failure if have error in GetDetalheMovChaveEquip`() =
        runTest {
            whenever(
                getDetalheMovChaveEquip(1)
            ).thenReturn(
                resultFailure(
                    "GetDetalheMovChaveEquip",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel()
            viewModel.recover()
            val state = viewModel.uiState.value
            assertEquals(
                true,
                state.status.flagDialog
            )
            assertEquals(
                "DetalheChaveEquipViewModel.recoverDetalhe -> GetDetalheMovChaveEquip -> java.lang.Exception",
                state.status.failure
            )
        }

    @Test
    fun `recoverDetalhe - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                getDetalheMovChaveEquip(1)
            ).thenReturn(
                Result.success(
                    DetalheChaveEquipModel(
                        dthr = "08/08/2024 12:00",
                        tipoMov = "ENTRADA",
                        equip = "100 - TRATOR",
                        colab = "19759 - ANDERSON DA SILVA DELGADO",
                        observ = "Teste Observ"
                    )
                )
            )
            val viewModel = getViewModel()
            viewModel.recover()
            val state = viewModel.uiState.value
            assertEquals(
                false,
                state.status.flagDialog
            )
            assertEquals(
                "08/08/2024 12:00",
                state.dthr
            )
            assertEquals(
                "ENTRADA",
                state.tipoMov
            )
            assertEquals(
                "100 - TRATOR",
                state.equip
            )
            assertEquals(
                "19759 - ANDERSON DA SILVA DELGADO",
                state.colab
            )
            assertEquals(
                "Teste Observ",
                state.observ
            )
        }

    @Test
    fun `closeMov - Check return failure if have error in CloseMovChaveEquip`() =
        runTest {
            whenever(
                closeMovChaveEquip(1)
            ).thenReturn(
                resultFailure(
                    "CloseMovChave",
                    "-",
                    Exception()
                )
            )
            val viewModel = getViewModel()
            viewModel.onCloseMov()
            val state = viewModel.uiState.value
            assertEquals(
                true,
                state.status.flagDialog
            )
            assertEquals(
                "DetalheChaveEquipViewModel.closeMov -> CloseMovChave -> java.lang.Exception",
                state.status.failure
            )
        }

    @Test
    fun `closeMov - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                closeMovChaveEquip(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val viewModel = getViewModel()
            viewModel.onCloseMov()
            val state = viewModel.uiState.value
            assertEquals(
                false,
                state.flagDialogCheck
            )
            assertEquals(
                true,
                state.flagCloseMov
            )
        }

}
