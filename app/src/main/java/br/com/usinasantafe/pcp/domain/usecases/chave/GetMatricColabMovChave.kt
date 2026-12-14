package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetMatricColabMovChave {
    suspend operator fun invoke(id: Int): Result<String>
}

class IGetMatricColabMovChave @Inject constructor(
    private val movChaveRepository: MovChaveRepository
): GetMatricColabMovChave {

    override suspend fun invoke(id: Int): Result<String> =
        call(getClassAndMethod()) {
            movChaveRepository.getMatricColabById(id).getOrThrow().toString()
        }

}