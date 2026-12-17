package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SaveMovEquipResidencia {
    suspend operator fun invoke(
        typeMov: TypeMovEquip,
        id: Int
    ): EmptyResult
}

class ISaveMovEquipResidencia @Inject constructor(
    private val configRepository: ConfigRepository,
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
    private val startProcessSendData: StartProcessSendData
) : SaveMovEquipResidencia {

    override suspend fun invoke(
        typeMov: TypeMovEquip,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            if (typeMov == TypeMovEquip.OUTPUT) {
                movEquipResidenciaRepository.setOutside(id).getOrThrow()
            }
            val config = configRepository.getConfig().getOrThrow()
            val idSave = movEquipResidenciaRepository.save(
                config.matricVigia!!,
                config.idLocal!!
            ).getOrThrow()
            if (typeMov == TypeMovEquip.OUTPUT) {
                movEquipResidenciaRepository.setOutside(idSave).getOrThrow()
            }
            startProcessSendData()
        }

}
