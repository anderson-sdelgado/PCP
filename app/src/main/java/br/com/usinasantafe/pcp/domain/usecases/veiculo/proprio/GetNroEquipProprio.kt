package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetNroEquipProprio {
    suspend operator fun invoke(id: Int): Result<String>
}

class IGetNroEquipProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val equipRepository: EquipRepository
): GetNroEquipProprio {

    override suspend fun invoke(id: Int): Result<String> =
        call(getClassAndMethod()) {
            val idEquip = movEquipProprioRepository.getIdEquipById(id = id).getOrThrow()
            val nroEquip = equipRepository.getNroById(idEquip = idEquip).getOrThrow()
            nroEquip.toString()
        }

}
