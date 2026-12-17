package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface DeletePassagVisitTerc {
    suspend operator fun invoke(
        idVisitTerc: Int,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class IDeletePassagVisitTerc @Inject constructor(
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository
) : DeletePassagVisitTerc {

    override suspend fun invoke(
        idVisitTerc: Int,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            movEquipVisitTercPassagRepository.delete(
                idVisitTerc = idVisitTerc,
                flowApp = flowApp,
                id = id
            ).getOrThrow()
        }

}
