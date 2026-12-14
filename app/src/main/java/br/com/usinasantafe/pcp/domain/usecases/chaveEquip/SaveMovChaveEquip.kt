package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.UUIDProvider
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface SaveMovChaveEquip {
    suspend operator fun invoke(
        typeMov: TypeMovKey,
        id: Int
    ): EmptyResult
}

class ISaveMovChaveEquip @Inject constructor(
    private val configRepository: ConfigRepository,
    private val movChaveEquipRepository: MovChaveEquipRepository,
    private val startProcessSendData: StartProcessSendData
): SaveMovChaveEquip {

    override suspend fun invoke(
        typeMov: TypeMovKey,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            var uuidString = UUIDProvider.uuid()
            if (typeMov == TypeMovKey.REMOVE) {
                movChaveEquipRepository.setOutside(id).getOrThrow()
                val movChaveEquip = movChaveEquipRepository.getById(id).getOrThrow()
                uuidString = movChaveEquip::uuidMainMovChaveEquip.required()
            }
            val config = configRepository.getConfig().getOrThrow()
            val idSave = movChaveEquipRepository.save(config::matricVigia.required(), config::idLocal.required(), uuidString).getOrThrow()
            if (typeMov == TypeMovKey.REMOVE) movChaveEquipRepository.setOutside(idSave).getOrThrow()
            startProcessSendData()
        }

}
