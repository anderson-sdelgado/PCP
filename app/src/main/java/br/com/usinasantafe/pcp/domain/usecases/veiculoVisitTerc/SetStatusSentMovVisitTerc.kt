package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTerc
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetStatusSentMovVisitTerc {
    suspend operator fun invoke(list: List<MovEquipVisitTerc>): EmptyResult
}

class ISetStatusSentMovVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository
): SetStatusSentMovVisitTerc {

    override suspend fun invoke(list: List<MovEquipVisitTerc>): EmptyResult =
        call(getClassAndMethod()) {
            movEquipVisitTercRepository.setSent(list).getOrThrow()
        }

}
