package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetPlacaResidencia {
    suspend operator fun invoke(
        id: Int
    ): Result<String>
}

class IGetPlacaResidencia @Inject constructor(
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository
) : GetPlacaResidencia {

    override suspend fun invoke(
        id: Int
    ): Result<String> =
        call(getClassAndMethod()) {
            movEquipResidenciaRepository.getPlacaById(id = id).getOrThrow()
        }

}
