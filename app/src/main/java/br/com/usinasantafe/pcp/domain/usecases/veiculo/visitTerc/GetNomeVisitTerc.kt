package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.presenter.model.NomeVisitTercModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetNomeVisitTerc {
    suspend operator fun invoke(
        cpf: String,
        flowApp: FlowApp,
        id: Int
    ): Result<NomeVisitTercModel>
}

class IGetNomeVisitTerc @Inject constructor(
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val terceiroRepository: TerceiroRepository,
    private val visitanteRepository: VisitanteRepository
) : GetNomeVisitTerc {

    override suspend fun invoke(
        cpf: String,
        flowApp: FlowApp,
        id: Int
    ): Result<NomeVisitTercModel> =
        call(getClassAndMethod()) {
            val typeVisitTerc = movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                flowApp = flowApp,
                id = id
            ).getOrThrow()
            val nome = when (typeVisitTerc) {
                TypeVisitTerc.VISITANTE -> visitanteRepository.getNomeByCpf(cpf).getOrThrow()
                TypeVisitTerc.TERCEIRO -> terceiroRepository.getNomeByCpf(cpf).getOrThrow()
            }
            val empresa = when (typeVisitTerc) {
                TypeVisitTerc.VISITANTE -> visitanteRepository.getEmpresasByCpf(cpf).getOrThrow()
                TypeVisitTerc.TERCEIRO -> terceiroRepository.getEmpresasByCpf(cpf).getOrThrow()
            }
            NomeVisitTercModel(
                tipo = typeVisitTerc.name,
                nome = nome,
                empresa = empresa
            )
        }

}
