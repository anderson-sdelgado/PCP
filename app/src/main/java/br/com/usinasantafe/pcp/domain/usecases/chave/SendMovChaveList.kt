package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.variable.MovChave
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface SendMovChaveList {
    suspend operator fun invoke(): EmptyResult
}

class ISendMovChaveList @Inject constructor(
    private val movChaveRepository: MovChaveRepository,
    private val configRepository: ConfigRepository
): SendMovChaveList {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val listSend = movChaveRepository.listSend().getOrThrow()
            val config = configRepository.getConfig().getOrThrow()
            val token = token(config::number.required(), config::version.required(), config::idServ.required())
            val list = movChaveRepository.send(listSend,config::number.required(), token).getOrThrow()
            movChaveRepository.setSent(list).getOrThrow()
        }

}
