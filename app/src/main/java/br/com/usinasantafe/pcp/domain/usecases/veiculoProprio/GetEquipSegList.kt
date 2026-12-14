package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.entities.stable.Equip
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetEquipSegList {
    suspend operator fun invoke(
        flowApp: FlowApp,
        id: Int
    ): Result<List<Equip>>
}

class IGetEquipSegList @Inject constructor(
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository,
    private val equipRepository: EquipRepository
) : GetEquipSegList {

    override suspend fun invoke(
        flowApp: FlowApp,
        id: Int
    ): Result<List<Equip>> =
        call(getClassAndMethod()) {
            val equipList = movEquipProprioEquipSegRepository.list(
                flowApp = flowApp,
                id = id
            ).getOrThrow()
            equipList.map {
                equipRepository.getById(it.idEquip!!).getOrThrow()
            }
        }

}
