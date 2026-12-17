package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetMatricColab {
    suspend operator fun invoke(id: Int): Result<String>
}

class IGetMatricColab @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository
) : GetMatricColab {

    override suspend fun invoke(id: Int): Result<String> =
        call(getClassAndMethod()) {
            val matricColab = movEquipProprioRepository.getMatricColabById(id = id).getOrThrow()
            matricColab.toString()
        }

}
