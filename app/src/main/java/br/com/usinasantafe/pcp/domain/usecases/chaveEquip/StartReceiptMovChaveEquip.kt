package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface StartReceiptMovChaveEquip {
    suspend operator fun invoke(): EmptyResult
}

class IStartReceiptMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository
): StartReceiptMovChaveEquip {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            movChaveEquipRepository.start().getOrThrow()
        }

}
