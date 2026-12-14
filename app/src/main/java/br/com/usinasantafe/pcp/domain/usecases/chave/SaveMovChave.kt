package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.UUIDProvider
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface SaveMovChave {
    suspend operator fun invoke(
        typeMov: TypeMovKey,
        id: Int
    ): EmptyResult
}

class ISaveMovChave @Inject constructor(
    private val configRepository: ConfigRepository,
    private val movChaveRepository: MovChaveRepository,
    private val startProcessSendData: StartProcessSendData
): SaveMovChave {

    override suspend fun invoke(
        typeMov: TypeMovKey,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            var uuidString = UUIDProvider.uuid()
            if (typeMov == TypeMovKey.RECEIPT) {
                movChaveRepository.setOutside(id).getOrThrow()
                val movChave = movChaveRepository.getById(id).getOrThrow()
                uuidString = movChave::uuidMainMovChave.required()
            }
            val config = configRepository.getConfig().getOrThrow()
            val idSave = movChaveRepository.save(config::matricVigia.required(), config::idLocal.required(), uuidString).getOrThrow()
            if (typeMov == TypeMovKey.RECEIPT) movChaveRepository.setOutside(idSave).getOrThrow()
            startProcessSendData()
        }

}
