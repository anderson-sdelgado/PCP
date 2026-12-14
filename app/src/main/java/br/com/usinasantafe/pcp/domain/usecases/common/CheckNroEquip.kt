package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckNroEquip {
    suspend operator fun invoke(nroEquip: String): Result<Boolean>
}

class ICheckNroEquip @Inject constructor(
    private val equipRepository: EquipRepository
): CheckNroEquip {

    override suspend fun invoke(nroEquip: String): Result<Boolean> =
        call(getClassAndMethod()) {
            equipRepository.hasNro(nroEquip.toLong()).getOrThrow()
        }

}
