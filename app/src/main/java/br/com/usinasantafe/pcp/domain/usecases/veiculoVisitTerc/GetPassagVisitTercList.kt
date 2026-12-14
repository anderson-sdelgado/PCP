package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.presenter.model.PassagVisitTercModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetPassagVisitTercList {
    suspend operator fun invoke(
        flowApp: FlowApp,
        id: Int
    ): Result<List<PassagVisitTercModel>>
}

class IGetPassagVisitTercList @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
    private val terceiroRepository: TerceiroRepository,
    private val visitanteRepository: VisitanteRepository
) : GetPassagVisitTercList {

    override suspend fun invoke(
        flowApp: FlowApp,
        id: Int
    ): Result<List<PassagVisitTercModel>> =
        call(getClassAndMethod()) {
            val passagList = movEquipVisitTercPassagRepository.list(flowApp, id).getOrThrow()
            if (passagList.isEmpty())
                return@call emptyList()
            val typeVisitTerc = movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = flowApp,
                id = id
            ).getOrThrow()
            passagList.map {
                when (typeVisitTerc) {
                    TypeVisitTerc.VISITANTE -> {
                        val cpf = visitanteRepository.getCpfById(it.idVisitTerc!!).getOrThrow()
                        val nome = visitanteRepository.getNomeByCpf(cpf).getOrThrow()
                        PassagVisitTercModel(
                            id = it.idVisitTerc!!,
                            cpf = cpf,
                            nome = nome
                        )
                    }

                    TypeVisitTerc.TERCEIRO -> {
                        val cpf = terceiroRepository.getCpfById(it.idVisitTerc!!).getOrThrow()
                        val nome = terceiroRepository.getNomeByCpf(cpf).getOrThrow()
                        PassagVisitTercModel(
                            id = it.idVisitTerc!!,
                            cpf = cpf,
                            nome = nome
                        )
                    }
                }
            }
        }

}
