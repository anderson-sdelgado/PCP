package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface DeletePassagColab {
    suspend operator fun invoke(
        matricColab: Int,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult
}

class IDeletePassagColab @Inject constructor(
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository
): DeletePassagColab {

    override suspend fun invoke(
        matricColab: Int,
        flowApp: FlowApp,
        id: Int
    ): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioPassagRepository.delete(
                matricColab = matricColab,
                flowApp = flowApp,
                id = id
            ).getOrThrow()
        }

}
