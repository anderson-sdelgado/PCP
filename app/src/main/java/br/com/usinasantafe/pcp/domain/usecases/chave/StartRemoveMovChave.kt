package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface StartRemoveMovChave {
    suspend operator fun invoke(): EmptyResult
}

class IStartRemoveMovChave @Inject constructor(
    private val movChaveRepository: MovChaveRepository
): StartRemoveMovChave {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            movChaveRepository.start().getOrThrow()
        }

}
