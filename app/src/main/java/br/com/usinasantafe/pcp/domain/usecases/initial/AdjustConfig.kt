package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface AdjustConfig {
    suspend operator fun invoke(version: String): EmptyResult
}

class IAdjustConfig @Inject constructor(
    private val configRepository: ConfigRepository,
    private val startProcessSendData: StartProcessSendData
): AdjustConfig {

    override suspend fun invoke(version: String): EmptyResult =
        call(getClassAndMethod()) {
            var checkVersion = true
            val hasConfig = configRepository.hasConfig().getOrThrow()
            if (hasConfig) {
                val config = configRepository.getConfig().getOrThrow()
                config.version?.let {
                    if(it != version) {
                        checkVersion = false
                        configRepository.clean().getOrThrow()
                    }
                }
                if(checkVersion) {
                    startProcessSendData()
                }
            }
        }

}
