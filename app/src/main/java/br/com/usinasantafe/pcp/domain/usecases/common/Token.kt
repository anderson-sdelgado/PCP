package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface Token {
    suspend operator fun invoke(): Result<String>
}

class IToken @Inject constructor(
    private val configRepository: ConfigRepository
): Token {

    override suspend fun invoke(): Result<String> =
        call(getClassAndMethod()) {
            val config = configRepository.getConfig().getOrThrow()
            token(config::number.required(), config::version.required(), config::idServ.required())

        }

}
