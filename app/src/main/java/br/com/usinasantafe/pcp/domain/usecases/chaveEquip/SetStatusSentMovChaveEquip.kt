package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetStatusSentMovChaveEquip {
    suspend operator fun invoke(list: List<MovChaveEquip>): EmptyResult
}

class ISetStatusSentMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository
): SetStatusSentMovChaveEquip {

    override suspend fun invoke(list: List<MovChaveEquip>): EmptyResult =
        call(getClassAndMethod()) {
            movChaveEquipRepository.setSent(list).getOrThrow()
        }

}
