package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CloseAllMovVisitTerc {
    suspend operator fun invoke(): EmptyResult
}

class ICloseAllMovVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
): CloseAllMovVisitTerc {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val entityList = movEquipVisitTercRepository.listOpen().getOrThrow()
            for(entity in entityList){
                movEquipVisitTercRepository.setClose(entity.idMovEquipVisitTerc!!).getOrThrow()
            }
        }

}
