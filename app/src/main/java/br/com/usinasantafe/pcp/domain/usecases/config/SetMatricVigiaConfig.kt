package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetMatricVigiaConfig {
    suspend operator fun invoke(matric: String): EmptyResult
}

class ISetMatricVigiaConfig @Inject constructor(
    private val configRepository: ConfigRepository,
): SetMatricVigiaConfig {

    override suspend fun invoke(matric: String): EmptyResult =
        call(getClassAndMethod()) {
            configRepository.setMatricVigia(matric.toInt()).getOrThrow()
        }

}
