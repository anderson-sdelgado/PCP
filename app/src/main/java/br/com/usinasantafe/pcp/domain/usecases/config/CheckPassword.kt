package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckPassword {
    suspend operator fun invoke(password: String): Result<Boolean>
}

class ICheckPassword @Inject constructor(
    private val configRepository: ConfigRepository
): CheckPassword {

    override suspend fun invoke(password: String): Result<Boolean> =
        call(getClassAndMethod()) {
            val hasConfig = configRepository.hasConfig().getOrThrow()
            if (!hasConfig) return@call true
            val passwordBD = configRepository.getPassword().getOrThrow()
            passwordBD == password
        }

}
