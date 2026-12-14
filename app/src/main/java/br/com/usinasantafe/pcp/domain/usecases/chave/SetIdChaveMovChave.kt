package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetIdChaveMovChave {
    suspend operator fun invoke(idChave: Int, flowApp: FlowApp, id: Int): EmptyResult
}

class ISetIdChaveMovChave @Inject constructor(
    private val movChaveRepository: MovChaveRepository,
    private val startProcessSendData: StartProcessSendData
): SetIdChaveMovChave {

    override suspend fun invoke(idChave: Int, flowApp: FlowApp, id: Int): EmptyResult =
        call(getClassAndMethod()) {
            movChaveRepository.setIdChave(idChave, flowApp, id).getOrThrow ()
            if(flowApp == FlowApp.CHANGE) startProcessSendData()
        }

}
