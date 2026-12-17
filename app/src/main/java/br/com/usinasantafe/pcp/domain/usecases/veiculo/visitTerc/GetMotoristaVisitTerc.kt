package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetMotoristaVisitTerc {
    suspend operator fun invoke(
        typeVisitTerc: TypeVisitTerc,
        idVisitTerc: Int
    ): Result<String>
}

class IGetMotoristaVisitTerc @Inject constructor(
    private val terceiroRepository: TerceiroRepository,
    private val visitanteRepository: VisitanteRepository
): GetMotoristaVisitTerc {

    override suspend fun invoke(
        typeVisitTerc: TypeVisitTerc,
        idVisitTerc: Int
    ): Result<String> =
        call(getClassAndMethod()) {
            when (typeVisitTerc) {
                TypeVisitTerc.VISITANTE -> {
                    val visitante = visitanteRepository.get(idVisitTerc).getOrThrow()
                    "${visitante.cpfVisitante} - ${visitante.nomeVisitante}"
                }

                TypeVisitTerc.TERCEIRO -> {
                    val terceiro = terceiroRepository.getById(idVisitTerc).getOrThrow()
                    "${terceiro.cpfTerceiro} - ${terceiro.nomeTerceiro}"
                }
            }
        }

}
