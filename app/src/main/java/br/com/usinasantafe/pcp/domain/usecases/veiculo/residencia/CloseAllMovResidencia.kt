package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CloseAllMovResidencia {
    suspend operator fun invoke(): EmptyResult
}

class ICloseAllMovResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
): CloseAllMovResidencia {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val entityList = movEquipResidenciaRepository.listOpen().getOrThrow()
            for(entity in entityList){
                movEquipResidenciaRepository.setClose(entity.idMovEquipResidencia!!).getOrThrow()
            }
        }

}
