package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTerc
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SendMovVisitTercList {
    suspend operator fun invoke(): Result<List<MovEquipVisitTerc>>
}

class ISendMovVisitTercList @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
    private val configRepository: ConfigRepository,
) : SendMovVisitTercList {

    override suspend fun invoke(): Result<List<MovEquipVisitTerc>> =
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
            val token = token(
                number = config.number!!,
                version = config.version!!,
                idBD = config.idServ!!
            )
            movEquipVisitTercRepository.send(
                list = listSendFull,
                number = config.number!!,
                token = token
            ).getOrThrow()
        }

}
