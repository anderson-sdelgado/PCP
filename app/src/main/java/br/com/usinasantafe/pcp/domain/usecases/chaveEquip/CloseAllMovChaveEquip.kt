package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface CloseAllMovChaveEquip {
    suspend operator fun invoke(): EmptyResult
}

class ICloseAllMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository
): CloseAllMovChaveEquip {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val entityList = movChaveEquipRepository.listOpen().getOrThrow()
            for(entity in entityList){
                movChaveEquipRepository.setClose(entity::idMovChaveEquip.required()).getOrThrow()
            }
        }

}
