package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckMovOpen {
    suspend operator fun invoke(): Result<Boolean>
}

class ICheckMovOpen @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
    private val movChaveRepository: MovChaveRepository,
    private val movChaveEquipRepository: MovChaveEquipRepository
): CheckMovOpen {

    override suspend fun invoke(): Result<Boolean> =
        call(getClassAndMethod()) {
            if (movEquipProprioRepository.hasOpen().getOrThrow()) return@call true
            if (movEquipVisitTercRepository.hasOpen().getOrThrow()) return@call true
            if (movEquipResidenciaRepository.hasOpen().getOrThrow()) return@call true
            if (movChaveRepository.hasOpen().getOrThrow()) return@call true
            if (movChaveEquipRepository.hasOpen().getOrThrow()) return@call true
            false
        }

}
