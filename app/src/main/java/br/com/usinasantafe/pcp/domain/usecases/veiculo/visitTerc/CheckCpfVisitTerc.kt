package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckCpfVisitTerc {
    suspend operator fun invoke(
        cpf: String,
        flowApp: FlowApp,
        id: Int
    ): Result<Boolean>
}

class ICheckCpfVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val terceiroRepository: TerceiroRepository,
    private val visitanteRepository: VisitanteRepository
) : CheckCpfVisitTerc {

    override suspend fun invoke(
        cpf: String,
        flowApp: FlowApp,
        id: Int
    ): Result<Boolean> =
        call(getClassAndMethod()) {
            val typeVisitTerc = movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(flowApp, id).getOrThrow()
            when (typeVisitTerc) {
                TypeVisitTerc.VISITANTE -> visitanteRepository.hasCPF(cpf).getOrThrow()
                TypeVisitTerc.TERCEIRO -> terceiroRepository.hasCPF(cpf).getOrThrow()
            }
        }

}
