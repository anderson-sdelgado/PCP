package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CloseMovChaveEquip {
    suspend operator fun invoke(id: Int): EmptyResult
}

class ICloseMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository
): CloseMovChaveEquip {

    override suspend fun invoke(id: Int): EmptyResult =
        call(getClassAndMethod()) {
            movChaveEquipRepository.setClose(id).getOrThrow()
        }

}
