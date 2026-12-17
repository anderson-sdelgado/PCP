package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetTypeMov {
    suspend operator fun invoke(): Result<TypeMovEquip>
}

class IGetTypeMov @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
) : GetTypeMov {

    override suspend fun invoke(): Result<TypeMovEquip> =
        call(getClassAndMethod()) {
            movEquipProprioRepository.getTipoMovById().getOrThrow()
        }

}
