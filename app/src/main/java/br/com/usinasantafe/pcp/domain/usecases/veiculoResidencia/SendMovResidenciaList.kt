package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SendMovResidenciaList {
    suspend operator fun invoke(): Result<List<MovEquipResidencia>>
}

class ISendMovResidenciaList @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
    private val configRepository: ConfigRepository,
): SendMovResidenciaList {

    override suspend fun invoke(): Result<List<MovEquipResidencia>> =
        call(getClassAndMethod()) {
            val listSend = movEquipResidenciaRepository.listSend().getOrThrow()
            val config = configRepository.getConfig().getOrThrow()
            val token = token(
                number = config.number!!,
                version = config.version!!,
                idBD = config.idServ!!
            )
            movEquipResidenciaRepository.send(
                list = listSend,
                number = config.number!!,
                token = token
            ).getOrThrow()
        }

}
