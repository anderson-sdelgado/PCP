package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetPlacaVisitTerc {
    suspend operator fun invoke(
        id: Int
    ): Result<String>
}

class IGetPlacaVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository
) : GetPlacaVisitTerc {

    override suspend fun invoke(
        id: Int
    ): Result<String> =
        call(getClassAndMethod()) {
            movEquipVisitTercRepository.getPlacaById(id = id).getOrThrow()
        }

}
