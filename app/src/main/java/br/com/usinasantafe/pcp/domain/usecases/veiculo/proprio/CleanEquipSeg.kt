package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CleanEquipSeg {
    suspend operator fun invoke(): EmptyResult
}

class ICleanEquipSeg @Inject constructor(
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository
): CleanEquipSeg {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioEquipSegRepository.clean().getOrThrow()
        }

}
