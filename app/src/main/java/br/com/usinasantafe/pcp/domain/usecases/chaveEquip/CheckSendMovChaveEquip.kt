package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckSendMovChaveEquip {
    suspend operator fun invoke(): Result<Boolean>
}

class ICheckSendMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository
): CheckSendMovChaveEquip {

    override suspend fun invoke(): Result<Boolean> =
        call(getClassAndMethod()) {
            movChaveEquipRepository.hasSend().getOrThrow()
        }

}
