package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.domain.entities.stable.Fluxo
import br.com.usinasantafe.pcp.domain.repositories.stable.FluxoRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.RLocalFluxoRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import javax.inject.Inject

interface GetFlowList {
    suspend operator fun invoke(): Result<List<Fluxo>>
}

class IGetFlowList @Inject constructor(
    private val configRepository: ConfigRepository,
    private val rLocalFluxoRepository: RLocalFluxoRepository,
    private val fluxoRepository: FluxoRepository
): GetFlowList {

    override suspend fun invoke(): Result<List<Fluxo>> =
        call(getClassAndMethod()) {
            val config = configRepository.getConfig().getOrThrow()
            val rLocalFluxoList = rLocalFluxoRepository.listByIdLocal(
                config::idLocal.required()
            ).getOrThrow()
            rLocalFluxoList.map {
                fluxoRepository.getById(it.idFluxo).getOrThrow()
            }
        }

}
