package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprio
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SendMovProprioList {
    suspend operator fun invoke(): Result<List<MovEquipProprio>>
}

class ISendMovProprioList @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository,
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository,
    private val configRepository: ConfigRepository,
) : SendMovProprioList {

    override suspend fun invoke(): Result<List<MovEquipProprio>> =
        call(getClassAndMethod()) {
            val listSend = movEquipProprioRepository.listSend().getOrThrow()
            val listSendFull = listSend.map { entity ->
                entity.movEquipProprioEquipSegList = movEquipProprioEquipSegRepository.list(
                    FlowApp.CHANGE,
                    entity.idMovEquipProprio!!
                ).getOrThrow()
                entity.movEquipProprioPassagList = movEquipProprioPassagRepository.list(
                    FlowApp.CHANGE,
                    entity.idMovEquipProprio!!
                ).getOrThrow()
                entity
            }
            val config = configRepository.getConfig().getOrThrow()
            val token = token(
                number = config.number!!,
                version = config.version!!,
                idBD = config.idServ!!
            )
            movEquipProprioRepository.send(
                list = listSendFull,
                number = config.number!!,
                token = token
            ).getOrThrow()
        }

}
