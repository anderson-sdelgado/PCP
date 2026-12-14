package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.variable.MovChave
import br.com.usinasantafe.pcp.utils.resultFailure
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetStatusSentMovChave {
    suspend operator fun invoke(list: List<MovChave>): EmptyResult
}

class ISetStatusSentMovChave @Inject constructor(
    private val movChaveRepository: MovChaveRepository
): SetStatusSentMovChave {

    override suspend fun invoke(list: List<MovChave>): EmptyResult =
        call(getClassAndMethod()) {
            movChaveRepository.setSent(list).getOrThrow()
        }

}