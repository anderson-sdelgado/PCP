package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.presenter.model.ConfigModel
import br.com.usinasantafe.pcp.presenter.model.toConfigModel
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetConfigInternal {
    suspend operator fun invoke(): Result<ConfigModel?>
}

class IGetConfigInternal @Inject constructor(
    private val configRepository: ConfigRepository
): GetConfigInternal {

    override suspend fun invoke(): Result<ConfigModel?> =
        call(getClassAndMethod()) {
            val hasConfig = configRepository.hasConfig().getOrThrow()
            if (!hasConfig) return@call null
            val config = configRepository.getConfig().getOrThrow()
            config.toConfigModel()
        }

}
