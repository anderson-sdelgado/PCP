package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetObservMovChave {
    suspend operator fun invoke(id: Int): Result<String?>
}

class IGetObservMovChave @Inject constructor(
    private val movChaveRepository: MovChaveRepository
): GetObservMovChave {

    override suspend fun invoke(id: Int): Result<String?> =
        call(getClassAndMethod()) {
            movChaveRepository.getObservById(id).getOrThrow()
        }

}
