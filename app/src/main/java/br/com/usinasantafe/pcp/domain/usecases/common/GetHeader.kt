package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.LocalRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.presenter.model.HeaderModel
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface GetHeader {
    suspend operator fun invoke(): Result<HeaderModel>
}

class IGetHeader @Inject constructor(
    private val configRepository: ConfigRepository,
    private val colabRepository: ColabRepository,
    private val localRepository: LocalRepository,
): GetHeader {

    override suspend fun invoke(): Result<HeaderModel> =
        call(getClassAndMethod()) {
            val config = configRepository.getConfig().getOrThrow()
            val matricVigia = config::matricVigia.required()
            val nomeColab = colabRepository.getNomeByMatric(matricVigia).getOrThrow()
            val descrLocal = localRepository.getDescrById(config::idLocal.required()).getOrThrow()
            HeaderModel(
                descrVigia = "$matricVigia - $nomeColab",
                descrLocal = descrLocal,
            )
        }

}
