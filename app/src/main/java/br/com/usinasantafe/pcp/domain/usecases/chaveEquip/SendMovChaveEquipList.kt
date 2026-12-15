package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface SendMovChaveEquipList {
    suspend operator fun invoke(): EmptyResult
}

class ISendMovChaveEquipList @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository,
    private val configRepository: ConfigRepository
): SendMovChaveEquipList {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val listSend = movChaveEquipRepository.listSend().getOrThrow()
            val config = configRepository.getConfig().getOrThrow()
            val token = token(config::number.required(),config::version.required(), config::idServ.required())
            val list = movChaveEquipRepository.send(listSend, config::number.required(), token).getOrThrow()
            movChaveEquipRepository.setSent(list).getOrThrow()
        }

}
