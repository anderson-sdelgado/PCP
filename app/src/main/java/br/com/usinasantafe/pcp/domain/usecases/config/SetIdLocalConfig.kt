package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetIdLocalConfig {
    suspend operator fun invoke(idLocal: Int): EmptyResult
}

class ISetIdLocalConfig @Inject constructor(
    private val configRepository: ConfigRepository,
): SetIdLocalConfig {

    override suspend fun invoke(idLocal: Int): EmptyResult =
        call(getClassAndMethod()) {
            configRepository.setIdLocal(idLocal).getOrThrow()
        }

}
