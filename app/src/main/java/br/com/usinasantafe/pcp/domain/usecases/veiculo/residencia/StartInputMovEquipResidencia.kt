package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface StartInputMovEquipResidencia {
    suspend operator fun invoke(movEquipResidencia: MovEquipResidencia? = null): EmptyResult
}

class IStartInputMovEquipResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
): StartInputMovEquipResidencia {

    override suspend fun invoke(movEquipResidencia: MovEquipResidencia?): EmptyResult =
        call(getClassAndMethod()) {
            movEquipResidenciaRepository.start().getOrThrow()
        }

}
