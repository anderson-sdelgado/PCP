package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface StartInputMovEquipVisitTerc {
    suspend operator fun invoke(): EmptyResult
}

class IStartInputMovEquipVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
) : StartInputMovEquipVisitTerc {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            movEquipVisitTercRepository.start().getOrThrow()
            movEquipVisitTercPassagRepository.clean().getOrThrow()
        }

}
