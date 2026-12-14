package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetNroEquipMovChaveEquip {
    suspend operator fun invoke(id: Int): Result<String>
}

class IGetNroEquipMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository,
    private val equipRepository: EquipRepository
): GetNroEquipMovChaveEquip {

    override suspend fun invoke(id: Int): Result<String> =
        call(getClassAndMethod()) {
            val idEquip = movChaveEquipRepository.getIdEquipById(id = id).getOrThrow()
            val nroEquip = equipRepository.getNroById(idEquip = idEquip).getOrThrow()
            nroEquip.toString()
        }

}
