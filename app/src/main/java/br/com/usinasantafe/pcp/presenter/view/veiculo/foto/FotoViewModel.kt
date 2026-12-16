package br.com.usinasantafe.pcp.presenter.view.veiculo.foto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.usinasantafe.pcp.utils.UiStateWithStatus
import br.com.usinasantafe.pcp.utils.UiStatusState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FotoState(
    override val status: UiStatusState = UiStatusState()
) : UiStateWithStatus<FotoState> {

    override fun copyWithStatus(status: UiStatusState): FotoState =
        copy(status = status)

}

@HiltViewModel
class FotoViewModel @Inject constructor(
) : ViewModel() {

    private val _uiState = MutableStateFlow(FotoState())
    val uiState = _uiState.asStateFlow()

    private val state get() = uiState.value

    private fun updateState(block: FotoState.() -> FotoState) {
        _uiState.update(block)
    }

    fun onCloseDialog() = updateState { copy(status = status.copy(flagDialog = false, flagFailure = false)) }

}