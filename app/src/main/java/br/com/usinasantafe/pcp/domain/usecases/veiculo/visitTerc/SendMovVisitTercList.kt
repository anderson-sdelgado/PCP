package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTerc
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SendMovVisitTercList {
    suspend operator fun invoke(): EmptyResult
}

class ISendMovVisitTercList @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
    private val configRepository: ConfigRepository,
) : SendMovVisitTercList {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val listSend = movEquipVisitTercRepository.listSend().getOrThrow()
            val listSendFull = listSend.map { entity ->
                entity.movEquipVisitTercPassagList = movEquipVisitTercPassagRepository.list(
                    FlowApp.CHANGE,
                    entity.idMovEquipVisitTerc!!
                ).getOrThrow()
                entity
            }
            val config = configRepository.getConfig().getOrThrow()
            val token = token(config.number!!, config.version!!, config.idServ!!)
            val list = movEquipVisitTercRepository.send(listSendFull, config.number!!, token).getOrThrow()
            movEquipVisitTercRepository.setSent(list).getOrThrow()
        }

}
