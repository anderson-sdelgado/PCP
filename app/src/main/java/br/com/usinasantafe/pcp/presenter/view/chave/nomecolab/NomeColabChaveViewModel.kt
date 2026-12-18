package br.com.usinasantafe.pcp.presenter.view.chave.nomecolab

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.usinasantafe.pcp.domain.usecases.chave.SetMatricColabMovChave
import br.com.usinasantafe.pcp.domain.usecases.chave.StartReceiptMovChave
import br.com.usinasantafe.pcp.domain.usecases.common.GetNomeColab
import br.com.usinasantafe.pcp.presenter.navigation.Args.FLOW_APP_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.ID_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.MATRIC_COLAB_ARGS
import br.com.usinasantafe.pcp.presenter.navigation.Args.TYPE_MOV_ARGS
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.UiStateWithStatus
import br.com.usinasantafe.pcp.utils.UiStatusState
import br.com.usinasantafe.pcp.utils.onFailureState
import br.com.usinasantafe.pcp.utils.onSuccessStateAccess
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NomeColabChaveState(
    val flowApp: FlowApp = FlowApp.ADD,
    val typeMov: TypeMovKey = TypeMovKey.REMOVE,
    val id: Int = 0,
    val matricColab: String = "",
    val nomeColab: String = "",
    override val status: UiStatusState = UiStatusState()
) : UiStateWithStatus<NomeColabChaveState> {

    override fun copyWithStatus(status: UiStatusState): NomeColabChaveState =
        copy(status = status)

}

@HiltViewModel
class NomeColabChaveViewModel @Inject constructor(
    saveStateHandle: SavedStateHandle,
    private val getNomeColab: GetNomeColab,
    private val setMatricColabMovChave: SetMatricColabMovChave,
    private val startReceiptMovChave: StartReceiptMovChave
) : ViewModel() {

    private val matricColabArgs: String = saveStateHandle[MATRIC_COLAB_ARGS]!!
    private val typeMovArgs: Int = saveStateHandle[TYPE_MOV_ARGS]!!
    private val flowAppArgs: Int = saveStateHandle[FLOW_APP_ARGS]!!
    private val idArgs: Int = saveStateHandle[ID_ARGS]!!

    private val _uiState = MutableStateFlow(NomeColabChaveState())
    val uiState = _uiState.asStateFlow()

    private val state get() = uiState.value

    private fun updateState(block: NomeColabChaveState.() -> NomeColabChaveState) {
        _uiState.update(block)
    }

    init {
        val flowApp = FlowApp.entries[flowAppArgs]
        val typeMov = TypeMovKey.entries[typeMovArgs]
        updateState { copy(matricColab = matricColabArgs, flowApp = flowApp, typeMov = typeMov, id = idArgs) }
    }

    fun onCloseDialog() = updateState { copy(status = status.copy(flagDialog = false, flagFailure = false)) }

    fun recover() = viewModelScope.launch {
        runCatching {
            getNomeColab(state.matricColab).getOrThrow()
        }
            .onSuccess { updateState { copy(nomeColab = it) }}
            .onFailureState(::updateState)
    }

    fun set() = viewModelScope.launch {
        runCatching {
            val check = (state.typeMov == TypeMovKey.RECEIPT) && (state.flowApp == FlowApp.ADD)
            if(check) startReceiptMovChave(state.id).getOrThrow()
            setMatricColabMovChave(state.matricColab, state.flowApp, state.id).getOrThrow()
        }
            .onSuccessStateAccess(::updateState)
            .onFailureState(::updateState)
    }

}