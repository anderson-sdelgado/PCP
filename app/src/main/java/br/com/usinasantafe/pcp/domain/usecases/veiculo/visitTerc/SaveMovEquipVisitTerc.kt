package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SaveMovEquipVisitTerc {
    suspend operator fun invoke(
        typeMov: TypeMovEquip,
        id: Int
    ): EmptyResult
}

class ISaveMovEquipVisitTerc @Inject constructor(
    private val configRepository: ConfigRepository,
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
    private val startProcessSendData: StartProcessSendData
) : SaveMovEquipVisitTerc {

    override suspend fun invoke(
        typeMov: TypeMovEquip,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            if (typeMov == TypeMovEquip.OUTPUT) {
                movEquipVisitTercRepository.setOutside(id).getOrThrow()
            }
            val config = configRepository.getConfig().getOrThrow()
            val idSave = movEquipVisitTercRepository.save(
                config.matricVigia!!,
                config.idLocal!!
            ).getOrThrow()
            movEquipVisitTercPassagRepository.save(idSave).getOrThrow()
            if (typeMov == TypeMovEquip.OUTPUT) {
                movEquipVisitTercRepository.setOutside(idSave).getOrThrow()
            }
            startProcessSendData()
        }

}
