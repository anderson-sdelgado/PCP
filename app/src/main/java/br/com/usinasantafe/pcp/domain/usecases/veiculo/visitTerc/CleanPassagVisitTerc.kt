package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CleanPassagVisitTerc {
    suspend operator fun invoke(): EmptyResult
}

class ICleanPassagVisitTerc @Inject constructor(
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository
): CleanPassagVisitTerc {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            movEquipVisitTercPassagRepository.clean().getOrThrow()
        }

}
