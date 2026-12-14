package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetObservMovChave {
    suspend operator fun invoke(
        observ: String?,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class ISetObservMovChave @Inject constructor(
    private val movChaveRepository: MovChaveRepository,
    private val startProcessSendData: StartProcessSendData
): SetObservMovChave {

    override suspend fun invoke(
        observ: String?,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            movChaveRepository.setObserv(observ, flowApp, id).getOrThrow()
            if(flowApp == FlowApp.CHANGE) startProcessSendData()
        }

}
