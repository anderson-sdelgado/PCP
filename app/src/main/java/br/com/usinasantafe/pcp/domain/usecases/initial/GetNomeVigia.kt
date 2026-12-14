package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface GetNomeVigia {
    suspend operator fun invoke(): Result<String>
}

class IGetNomeVigia @Inject constructor(
    private val configRepository: ConfigRepository,
    private val colabRepository: ColabRepository,
): GetNomeVigia {

    override suspend fun invoke(): Result<String> =
        call(getClassAndMethod()) {
            val config = configRepository.getConfig().getOrThrow()
            val matric = config::matricVigia.required()
            colabRepository.getNomeByMatric(matric).getOrThrow()
        }

}
