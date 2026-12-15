package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SendMovResidenciaList {
    suspend operator fun invoke(): EmptyResult
}

class ISendMovResidenciaList @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
    private val configRepository: ConfigRepository,
): SendMovResidenciaList {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val listSend = movEquipResidenciaRepository.listSend().getOrThrow()
            val config = configRepository.getConfig().getOrThrow()
            val token = token(config.number!!, config.version!!, config.idServ!!)
            val list = movEquipResidenciaRepository.send(listSend, config.number!!, token).getOrThrow()
            movEquipResidenciaRepository.setSent(list).getOrThrow()
        }

}
