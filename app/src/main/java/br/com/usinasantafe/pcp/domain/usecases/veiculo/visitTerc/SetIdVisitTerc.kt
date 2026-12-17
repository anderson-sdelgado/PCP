package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeOcupante
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetIdVisitTerc {
    suspend operator fun invoke(
        cpf: String,
        flowApp: FlowApp,
        typeOcupante: TypeOcupante,
        id: Int
    ): EmptyResult
}

class ISetIdVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
    private val terceiroRepository: TerceiroRepository,
    private val visitanteRepository: VisitanteRepository,
    private val startProcessSendData: StartProcessSendData
) : SetIdVisitTerc {

    override suspend fun invoke(
        cpf: String,
        flowApp: FlowApp,
        typeOcupante: TypeOcupante,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            val typeVisitTerc = movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = flowApp,
                id = id
            ).getOrThrow()
            val idVisitTerc = when (typeVisitTerc) {
                TypeVisitTerc.VISITANTE -> visitanteRepository.getIdByCpf(cpf).getOrThrow()
                TypeVisitTerc.TERCEIRO -> terceiroRepository.getIdByCpf(cpf).getOrThrow()
            }
            when (typeOcupante) {
                TypeOcupante.MOTORISTA -> {
                    movEquipVisitTercRepository.setIdVisitTerc(
                        idVisitTerc = idVisitTerc,
                        flowApp = flowApp,
                        id = id
                    ).getOrThrow()
                }
                TypeOcupante.PASSAGEIRO -> {
                    movEquipVisitTercPassagRepository.add(
                        idVisitTerc = idVisitTerc,
                        flowApp = flowApp,
                        id = id
                    ).getOrThrow()
                    if(flowApp == FlowApp.CHANGE){
                        movEquipVisitTercRepository.setSend(id).getOrThrow()
                    }
                }
            }
            if(flowApp == FlowApp.CHANGE)
                startProcessSendData()
        }

}
