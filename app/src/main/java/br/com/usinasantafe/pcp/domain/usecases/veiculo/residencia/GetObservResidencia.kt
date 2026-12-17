package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetObservResidencia {
    suspend operator fun invoke(
        id: Int
    ): Result<String?>
}

class IGetObservResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
) : GetObservResidencia {

    override suspend fun invoke(
        id: Int
    ): Result<String?> =
        call(getClassAndMethod()) {
            movEquipResidenciaRepository.getObservById(id = id).getOrThrow()
        }

}
