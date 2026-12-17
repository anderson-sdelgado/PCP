package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface StartMovEquipProprio {
    suspend operator fun invoke(typeMov: TypeMovEquip): EmptyResult
}

class IStartMovEquipProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository,
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository
): StartMovEquipProprio {

    override suspend fun invoke(typeMov: TypeMovEquip): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioRepository.start(typeMov).getOrThrow()
            movEquipProprioEquipSegRepository.clean().getOrThrow()
            movEquipProprioPassagRepository.clean().getOrThrow()
        }

}
