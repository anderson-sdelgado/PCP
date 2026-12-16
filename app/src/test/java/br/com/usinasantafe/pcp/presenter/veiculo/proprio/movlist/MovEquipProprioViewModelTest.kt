package br.com.usinasantafe.pcp.presenter.view.veiculoProprio.movlist

import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.usecases.common.GetHeader
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.CloseAllMovProprio
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.GetMovEquipProprioOpenList
import br.com.usinasantafe.pcp.domain.usecases.veiculoProprio.StartMovEquipProprio
import br.com.usinasantafe.pcp.presenter.model.HeaderModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Rule

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

import br.com.usinasantafe.pcp.presenter.model.*
@ExperimentalCoroutinesApi
class MovEquipProprioViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val getHeader = mock<GetHeader>()
    private val startMovEquipProprio = mock<StartMovEquipProprio>()
    private val getMovEquipProprioOpenList = mock<GetMovEquipProprioOpenList>()
    private val closeAllMovProprio = mock<CloseAllMovProprio>()
    private val viewModel = MovEquipProprioListViewModel(
        getHeader,
        startMovEquipProprio,
        getMovEquipProprioOpenList,
        closeAllMovProprio
    )

    @Test
    fun `Check return failure if recoverHeader have failure`() = runTest {
        whenever(
            getHeader()
        ).thenReturn(
            resultFailure(
                "GetHeader",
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
            "MovEquipProprioListViewModel.returnHeader -> GetHeader -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return nome Vigia if recoverHeader execute correctly`() = runTest {
        whenever(
            getHeader()
        ).thenReturn(
            Result.success(
                HeaderModel(
                    descrVigia = "19759 - Anderson da Silva Delgado",
                    descrLocal = "1 - Usina"
                )
            )
        )
        viewModel.recover()
        assertEquals(
            "19759 - Anderson da Silva Delgado",
            viewModel.uiState.value.descrVigia
        )
        assertEquals(
            "1 - Usina",
            viewModel.uiState.value.descrLocal
        )
    }

    @Test
    fun `Check return failure if startMovEquipProprio have failure`() = runTest {
        whenever(
            startMovEquipProprio(
                typeMov = TypeMovEquip.INPUT
            )
        ).thenReturn(
            resultFailure(
                "StartMovEquipProprio",
                "-",
                Exception()
            )
        )
        viewModel.onStartMov(typeMov = TypeMovEquip.INPUT)
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "MovEquipProprioListViewModel.startMov -> StartMovEquipProprio -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return success if startMovEquipProprio execute correctly`() = runTest {
        whenever(
            startMovEquipProprio(
                typeMov = TypeMovEquip.INPUT
            )
        ).thenReturn(
            Result.success(Unit)
        )
        viewModel.onStartMov(
            typeMov = TypeMovEquip.INPUT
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
    fun `Check return failure if RecoverMovEquipProprioOpen have failure`() = runTest {
        whenever(
            getMovEquipProprioOpenList()
        ).thenReturn(
            resultFailure(
                "GetMovEquipProprioOpenList",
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
            "MovEquipProprioListViewModel.recoverMovEquipOpenList -> GetMovEquipProprioOpenList -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return emptyList if not have mov open`() = runTest {
        whenever(
            getMovEquipProprioOpenList()
        ).thenReturn(
            Result.success(
                emptyList()
            )
        )
        viewModel.list()
        assertEquals(
            true,
            viewModel.uiState.value.list.isEmpty()
        )
    }

    @Test
    fun `Check return list mov if have mov open`() = runTest {
        val movEquipProprioViewModel = MovEquipProprioModel(
            id = 1,
            dthr = "08/08/2024 12:00",
            typeMov = "ENTRADA",
            equip = "2300",
            colab = "19759 - ANDERSON DA SILVA DELGADO"
        )
        whenever(
            getMovEquipProprioOpenList()
        ).thenReturn(
            Result.success(
                listOf(
                    movEquipProprioViewModel
                )
            )
        )
        viewModel.list()
        assertEquals(
            1,
            viewModel.uiState.value.list.size
        )
        assertEquals(
            movEquipProprioViewModel,
            viewModel.uiState.value.list[0]
        )
    }

    @Test
    fun `Check return failure if closeAllMovProprioOpen have failure`() = runTest {
        whenever(
            closeAllMovProprio()
        ).thenReturn(
            resultFailure(
                "CloseAllMovProprio",
                "-",
                Exception()
            )
        )
        viewModel.onCloseAllMov()
        assertEquals(
            true,
            viewModel.uiState.value.status.flagDialog
        )
        assertEquals(
            "MovEquipProprioListViewModel.closeAllMov -> CloseAllMovProprio -> java.lang.Exception",
            viewModel.uiState.value.status.failure
        )
    }

    @Test
    fun `Check return true if closeAllMovProprioOpen execute correctly`() = runTest {
        whenever(
            closeAllMovProprio()
        ).thenReturn(
            Result.success(Unit)
        )
        viewModel.onCloseAllMov()
        assertEquals(
            true,
            viewModel.uiState.value.flagCloseAllMov
        )
    }
}
