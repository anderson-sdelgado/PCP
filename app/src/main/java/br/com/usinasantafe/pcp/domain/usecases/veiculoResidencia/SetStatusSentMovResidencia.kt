package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetStatusSentMovResidencia {
    suspend operator fun invoke(list: List<MovEquipResidencia>): EmptyResult
}

class ISetStatusSentMovResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
): SetStatusSentMovResidencia {

    override suspend fun invoke(list: List<MovEquipResidencia>): EmptyResult =
        call(getClassAndMethod()) {
            movEquipResidenciaRepository.setSent(list).getOrThrow()
        }

}
