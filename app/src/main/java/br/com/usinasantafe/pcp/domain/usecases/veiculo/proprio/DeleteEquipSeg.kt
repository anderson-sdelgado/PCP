package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface DeleteEquipSeg {
    suspend operator fun invoke(
        idEquip: Int,
        flowApp: FlowApp,
        id: Int,
    ): EmptyResult
}

class IDeleteEquipSeg @Inject constructor(
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository
) : DeleteEquipSeg {

    override suspend fun invoke(
        idEquip: Int,
        flowApp: FlowApp,
        id: Int,
    ): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioEquipSegRepository.delete(
                idEquip = idEquip,
                flowApp = flowApp,
                id = id
            ).getOrThrow()
        }

}
