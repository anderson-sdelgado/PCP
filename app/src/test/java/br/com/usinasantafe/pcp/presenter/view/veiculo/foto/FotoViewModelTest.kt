package br.com.usinasantafe.pcp.presenter.view.veiculo.foto

import androidx.lifecycle.SavedStateHandle
import br.com.usinasantafe.pcp.MainCoroutineRule
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.domain.usecases.common.AddFoto
import br.com.usinasantafe.pcp.domain.usecases.common.ListFoto
import br.com.usinasantafe.pcp.domain.usecases.common.RemoveFoto
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.SaveMovEquipProprio
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.SaveMovEquipResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.SaveMovEquipVisitTerc
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.FlowVeiculo
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.presenter.navigation.Args.FLOW_APP_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.FLOW_VEICULO_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.ID_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.TYPE_MOV_ARGS
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class FotoViewModelTest {

    @ExperimentalCoroutinesApi
    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    private val listFoto = mock<ListFoto>()
    private val addFoto = mock<AddFoto>()
    private val removeFoto = mock<RemoveFoto>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val saveMovEquipProprio = mock<SaveMovEquipProprio>()
    private val saveMovEquipVisitTerc = mock<SaveMovEquipVisitTerc>()
    private val saveMovEquipResidencia = mock<SaveMovEquipResidencia>()
    private val savedStateHandle = SavedStateHandle(
        mapOf(
            FLOW_VEICULO_ARGS to FlowVeiculo.PROPRIO.ordinal,
            FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
            TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
            ID_ARGS to 17
        )
    )
    private val viewModel = FotoViewModel(
        savedStateHandle,
        listFoto,
        addFoto,
        removeFoto,
        startProcessSendData,
        saveMovEquipProprio,
        saveMovEquipVisitTerc,
        saveMovEquipResidencia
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

    @Test
    fun `Check save success with ADD flow and PROPRIO vehicle`() = runTest {
        val vm = FotoViewModel(
            SavedStateHandle(
                mapOf(
                    FLOW_VEICULO_ARGS to FlowVeiculo.PROPRIO.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    ID_ARGS to 17
                )
            ),
            listFoto, addFoto, removeFoto, startProcessSendData,
            saveMovEquipProprio, saveMovEquipVisitTerc, saveMovEquipResidencia
        )
        whenever(saveMovEquipProprio()).thenReturn(Result.success(Unit))

        vm.save()

        assertEquals(true, vm.uiState.value.status.flagAccess)
        verify(startProcessSendData).invoke()
    }

    @Test
    fun `Check save success with ADD flow and VISITANTE_TERCEIRO vehicle`() = runTest {
        val vm = FotoViewModel(
            SavedStateHandle(
                mapOf(
                    FLOW_VEICULO_ARGS to FlowVeiculo.VISITANTE_TERCEIRO.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    ID_ARGS to 17
                )
            ),
            listFoto, addFoto, removeFoto, startProcessSendData,
            saveMovEquipProprio, saveMovEquipVisitTerc, saveMovEquipResidencia
        )
        whenever(saveMovEquipVisitTerc(TypeMovEquip.INPUT, 17)).thenReturn(Result.success(Unit))

        vm.save()

        assertEquals(true, vm.uiState.value.status.flagAccess)
        verify(startProcessSendData).invoke()
    }

    @Test
    fun `Check save success with ADD flow and RESIDENCIA vehicle`() = runTest {
        val vm = FotoViewModel(
            SavedStateHandle(
                mapOf(
                    FLOW_VEICULO_ARGS to FlowVeiculo.RESIDENCIA.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    ID_ARGS to 17
                )
            ),
            listFoto, addFoto, removeFoto, startProcessSendData,
            saveMovEquipProprio, saveMovEquipVisitTerc, saveMovEquipResidencia
        )
        whenever(saveMovEquipResidencia(TypeMovEquip.INPUT, 17)).thenReturn(Result.success(Unit))

        vm.save()

        assertEquals(true, vm.uiState.value.status.flagAccess)
        verify(startProcessSendData).invoke()
    }

    @Test
    fun `Check save failure sets error status`() = runTest {
        val vm = FotoViewModel(
            SavedStateHandle(
                mapOf(
                    FLOW_VEICULO_ARGS to FlowVeiculo.PROPRIO.ordinal,
                    FLOW_APP_ARGS to FlowApp.ADD.ordinal,
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    ID_ARGS to 17
                )
            ),
            listFoto, addFoto, removeFoto, startProcessSendData,
            saveMovEquipProprio, saveMovEquipVisitTerc, saveMovEquipResidencia
        )
        whenever(saveMovEquipProprio()).thenReturn(
            resultFailure("SaveMovEquipProprio", "-", Exception())
        )

        vm.save()

        assertEquals(true, vm.uiState.value.status.flagDialog)
    }

    @Test
    fun `Check save with CHANGE flow only calls startProcessSendData`() = runTest {
        val vm = FotoViewModel(
            SavedStateHandle(
                mapOf(
                    FLOW_VEICULO_ARGS to FlowVeiculo.PROPRIO.ordinal,
                    FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    ID_ARGS to 17
                )
            ),
            listFoto, addFoto, removeFoto, startProcessSendData,
            saveMovEquipProprio, saveMovEquipVisitTerc, saveMovEquipResidencia
        )

        vm.save()

        assertEquals(true, vm.uiState.value.status.flagAccess)
        verify(startProcessSendData).invoke()
    }

    @Test
    fun `Check addFoto does not add when max photos reached`() = runTest {
        val vm = FotoViewModel(
            SavedStateHandle(
                mapOf(
                    FLOW_VEICULO_ARGS to FlowVeiculo.PROPRIO.ordinal,
                    FLOW_APP_ARGS to FlowApp.CHANGE.ordinal,
                    TYPE_MOV_ARGS to TypeMovEquip.INPUT.ordinal,
                    ID_ARGS to 17
                )
            ),
            listFoto, addFoto, removeFoto, startProcessSendData,
            saveMovEquipProprio, saveMovEquipVisitTerc, saveMovEquipResidencia
        )
        whenever(addFoto(any(), any(), any(), any())).thenReturn(Result.success(Unit))

        repeat(4) { i ->
            vm.addFoto("foto-$i")
        }
        assertEquals(4, vm.uiState.value.fotos.size)

        vm.addFoto("foto-4")
        assertEquals(4, vm.uiState.value.fotos.size)
    }

    @Test
    fun `Check addFoto does not add duplicate photo`() = runTest {
        whenever(addFoto(any(), any(), any(), any())).thenReturn(Result.success(Unit))
        viewModel.addFoto("foto-1")
        viewModel.addFoto("foto-1")

        assertEquals(1, viewModel.uiState.value.fotos.size)
    }
}
