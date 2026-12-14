package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.entities.stable.Colab
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetPassagColabList {
    suspend operator fun invoke(
        flowApp: FlowApp,
        id: Int
    ): Result<List<Colab>>
}

class IGetPassagColabList @Inject constructor(
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository,
    private val colabRepository: ColabRepository
) : GetPassagColabList {

    override suspend fun invoke(
        flowApp: FlowApp,
        id: Int
    ): Result<List<Colab>> =
        call(getClassAndMethod()) {
            val passagList = movEquipProprioPassagRepository.list(flowApp, id).getOrThrow()
            passagList.map {
                val nomeColab = colabRepository.getNomeByMatric(it.matricColab!!).getOrThrow()
                Colab(
                    matricColab = it.matricColab!!,
                    nomeColab = nomeColab
                )
            }
        }

}
