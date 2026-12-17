package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.entities.stable.Equip
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface ListEquipSeg {
    suspend operator fun invoke(
        flowApp: FlowApp,
        id: Int
    ): Result<List<Equip>>
}

class IListEquipSeg @Inject constructor(
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository,
    private val equipRepository: EquipRepository
) : ListEquipSeg {

    override suspend fun invoke(
        flowApp: FlowApp,
        id: Int
    ): Result<List<Equip>> =
        call(getClassAndMethod()) {
            val equipList = movEquipProprioEquipSegRepository.list(flowApp, id).getOrThrow()
            equipList.map {
                equipRepository.getById(it.idEquip!!).getOrThrow()
            }
        }

}
