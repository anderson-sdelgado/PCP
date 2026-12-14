package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.lib.FlagUpdate
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckAccessMain {
    suspend operator fun invoke(): Result<Boolean>
}

class ICheckAccessMain @Inject constructor(
    private val configRepository: ConfigRepository
): CheckAccessMain {

    override suspend fun invoke(): Result<Boolean> =
        call(getClassAndMethod()) {
            val hasConfig = configRepository.hasConfig().getOrThrow()
            if (!hasConfig) return@call false
            val flagUpdate = configRepository.getFlagUpdate().getOrThrow()
            if (flagUpdate == FlagUpdate.OUTDATED) return@call false
            true
        }

}
