package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetMatricColabMovChaveEquip {
    suspend operator fun invoke(id: Int): Result<String>
}

class IGetMatricColabMovChaveEquip @Inject constructor(
    private val movChaveEquipRepository: MovChaveEquipRepository
): GetMatricColabMovChaveEquip {

    override suspend fun invoke(id: Int): Result<String> =
        call(getClassAndMethod()) {
            movChaveEquipRepository.getMatricColabById(id).getOrThrow().toString()
        }

}
