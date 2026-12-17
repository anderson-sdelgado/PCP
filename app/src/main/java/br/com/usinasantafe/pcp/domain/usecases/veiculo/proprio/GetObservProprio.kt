package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetObservProprio {
    suspend operator fun invoke(
        id: Int
    ): Result<String?>
}

class IGetObservProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository
) : GetObservProprio {

    override suspend fun invoke(
        id: Int
    ): Result<String?> =
        call(getClassAndMethod()) {
            movEquipProprioRepository.getObservById(id = id).getOrThrow()
        }

}
