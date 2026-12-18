package br.com.usinasantafe.pcp.presenter.view.veiculo.foto

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
import br.com.usinasantafe.pcp.utils.UiStateWithStatus
import br.com.usinasantafe.pcp.utils.UiStatusState
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.onFailureState
import br.com.usinasantafe.pcp.utils.onSuccessStateAccess
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

const val MAX_FOTOS = 4

data class FotoState(
    val flowVeiculo: FlowVeiculo = FlowVeiculo.PROPRIO,
    val flowApp: FlowApp = FlowApp.ADD,
    val typeMov: TypeMovEquip = TypeMovEquip.INPUT,
    val id: Int = 0,
    val fotos: List<String> = emptyList(),
    val newFoto: String? = null,
    override val status: UiStatusState = UiStatusState()
) : UiStateWithStatus<FotoState> {

    override fun copyWithStatus(status: UiStatusState): FotoState =
        copy(status = status)

}

@HiltViewModel
class FotoViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val listFoto: ListFoto,
    private val addFoto: AddFoto,
    private val removeFoto: RemoveFoto,
    private val startProcessSendData: StartProcessSendData,
    private val saveMovEquipProprio: SaveMovEquipProprio,
    private val saveMovEquipVisitTerc: SaveMovEquipVisitTerc,
    private val saveMovEquipResidencia: SaveMovEquipResidencia
) : ViewModel() {

    private val flowVeiculoArgs: Int = savedStateHandle[FLOW_VEICULO_ARGS]!!
    private val flowAppArgs: Int = savedStateHandle[FLOW_APP_ARGS]!!
    private val idArgs: Int = savedStateHandle[ID_ARGS]!!
    private val typeMovArgs: Int = savedStateHandle[TYPE_MOV_ARGS]!!

    private val _uiState = MutableStateFlow(FotoState())
    val uiState = _uiState.asStateFlow()

    private val state get() = uiState.value

    private fun updateState(block: FotoState.() -> FotoState) {
        _uiState.update(block)
    }

    fun onCloseDialog() = updateState { copy(status = status.copy(flagDialog = false, flagFailure = false)) }

    init {
        val flowVeiculo = FlowVeiculo.entries[flowVeiculoArgs]
        val flowApp = FlowApp.entries[flowAppArgs]
        val typeMov = TypeMovEquip.entries[typeMovArgs]
        updateState { copy(flowVeiculo = flowVeiculo, typeMov = typeMov, flowApp = flowApp , id = idArgs) }
    }

    fun recoverData() = viewModelScope.launch {
        runCatching {
            listFoto(state.flowVeiculo, state.flowApp, state.id).getOrThrow()
        }
            .onSuccess { updateState { copy(fotos = it) } }
            .onFailureState(getClassAndMethod(), ::updateState)
    }

    fun addFoto(path: String) {
        if (state.fotos.size >= MAX_FOTOS) return
        if (state.fotos.contains(path)) return
        updateState { copy(fotos = fotos + path, newFoto = null) }
        add(path)
    }

    fun removeFoto(path: String) {
        updateState { copy(fotos = fotos - path) }
        delete(path)
    }

    fun setNewFoto(path: String) {
        updateState { copy(newFoto = path) }
    }

    private fun add(path: String) = viewModelScope.launch {
        runCatching {
            addFoto(path, state.flowVeiculo, state.flowApp, state.id).getOrThrow()
        }
            .onFailureState(getClassAndMethod(), ::updateState)
    }

    fun save() = viewModelScope.launch {
        runCatching {
            if(state.flowApp == FlowApp.ADD){
                when(state.flowVeiculo){
                    FlowVeiculo.PROPRIO -> saveMovEquipProprio().getOrThrow()
                    FlowVeiculo.VISITANTE_TERCEIRO -> saveMovEquipVisitTerc(state.typeMov, state.id).getOrThrow()
                    FlowVeiculo.RESIDENCIA -> saveMovEquipResidencia(state.typeMov, state.id).getOrThrow()
                }
            }
            startProcessSendData()
        }
            .onSuccessStateAccess(::updateState)
            .onFailureState(::updateState)
    }

    private fun delete(path: String) = viewModelScope.launch {
        runCatching {
            removeFoto(path, state.flowVeiculo, state.flowApp, state.id).getOrThrow()
            val file = java.io.File(path)
            if (file.exists()) file.delete()
        }
            .onFailureState(getClassAndMethod(), ::updateState)
    }
}