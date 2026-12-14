package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetDestinoProprio {
    suspend operator fun invoke(
        destino: String,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class ISetDestinoProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val startProcessSendData: StartProcessSendData
): SetDestinoProprio {

    override suspend fun invoke(
        destino: String,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioRepository.setDestino(
                destino = destino,
                flowApp = flowApp,
                id = id
            ).getOrThrow()
            if(flowApp == FlowApp.CHANGE)
                startProcessSendData()
        }

}
