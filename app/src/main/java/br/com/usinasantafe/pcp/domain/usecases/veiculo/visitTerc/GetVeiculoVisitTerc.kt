package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetVeiculoVisitTerc {
    suspend operator fun invoke(
        id: Int
    ): Result<String>
}

class IGetVeiculoVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository
) : GetVeiculoVisitTerc {

    override suspend fun invoke(
        id: Int
    ): Result<String> =
        call(getClassAndMethod()) {
            movEquipVisitTercRepository.getVeiculoById(id = id).getOrThrow()
        }

}
