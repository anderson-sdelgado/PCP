package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetObservProprio {
    suspend operator fun invoke(
        observ: String?,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class ISetObservProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val startProcessSendData: StartProcessSendData
) : SetObservProprio {

    override suspend fun invoke(
        observ: String?,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioRepository.setObserv(observ, flowApp, id).getOrThrow()
            if(flowApp == FlowApp.CHANGE) startProcessSendData()
        }

}
