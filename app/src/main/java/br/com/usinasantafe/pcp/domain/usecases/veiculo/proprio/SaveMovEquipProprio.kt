package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SaveMovEquipProprio {
    suspend operator fun invoke(): EmptyResult
}

class ISaveMovEquipProprio @Inject constructor(
    private val configRepository: ConfigRepository,
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository,
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository,
    private val startProcessSendData: StartProcessSendData
) : SaveMovEquipProprio {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val config = configRepository.getConfig().getOrThrow()
            val id = movEquipProprioRepository.save(
                config.matricVigia!!,
                config.idLocal!!
            ).getOrThrow()
            movEquipProprioPassagRepository.save(id).getOrThrow()
            movEquipProprioEquipSegRepository.save(id).getOrThrow()
            startProcessSendData()
        }

}
