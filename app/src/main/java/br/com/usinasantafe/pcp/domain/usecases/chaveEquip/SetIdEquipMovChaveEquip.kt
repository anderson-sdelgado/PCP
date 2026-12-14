package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetIdEquipMovChaveEquip {
    suspend operator fun invoke(
        nroEquip: String,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class ISetIdEquipMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository,
    private val equipRepository: EquipRepository,
    private val startProcessSendData: StartProcessSendData
): SetIdEquipMovChaveEquip {

    override suspend fun invoke(
        nroEquip: String,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            val idEquip = equipRepository.getIdByNro(nroEquip.toLong()).getOrThrow()
            movChaveEquipRepository.setIdEquip(idEquip, flowApp, id).getOrThrow()
            if(flowApp == FlowApp.CHANGE) startProcessSendData()
        }

}
