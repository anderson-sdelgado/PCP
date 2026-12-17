package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CleanPassagColab {
    suspend operator fun invoke(): EmptyResult
}

class ICleanPassagColab @Inject constructor(
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository
) : CleanPassagColab {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioPassagRepository.clean().getOrThrow()
        }

}
