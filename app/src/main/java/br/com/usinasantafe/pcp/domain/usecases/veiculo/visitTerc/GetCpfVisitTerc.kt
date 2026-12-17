package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetCpfVisitTerc {
    suspend operator fun invoke(
        id: Int
    ): Result<String>
}

class IGetCpfVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val terceiroRepository: TerceiroRepository,
    private val visitanteRepository: VisitanteRepository
): GetCpfVisitTerc {

    override suspend fun invoke(id: Int): Result<String> =
        call(getClassAndMethod()) {
            val typeVisitTerc = movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = FlowApp.CHANGE,
                id = id
            ).getOrThrow()
            val idVisitTerc = movEquipVisitTercRepository.getIdVisitTercById(id).getOrThrow()
            when(typeVisitTerc) {
                TypeVisitTerc.VISITANTE -> visitanteRepository.getCpfById(idVisitTerc).getOrThrow()
                TypeVisitTerc.TERCEIRO -> terceiroRepository.getCpfById(idVisitTerc).getOrThrow()
            }
        }

}
