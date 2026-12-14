package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetObservMovChaveEquip {
    suspend operator fun invoke(id: Int): Result<String?>
}

class IGetObservMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository
): GetObservMovChaveEquip {

    override suspend fun invoke(id: Int): Result<String?> =
        call(getClassAndMethod()) {
            movChaveEquipRepository.getObservById(id).getOrThrow()
        }

}
