package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprio
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface SetStatusSentMovProprio {
    suspend operator fun invoke(list: List<MovEquipProprio>): EmptyResult
}

class ISetStatusSentMovProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository
): SetStatusSentMovProprio {

    override suspend fun invoke(list: List<MovEquipProprio>): EmptyResult =
        call(getClassAndMethod()) {
            movEquipProprioRepository.setSent(list).getOrThrow()
        }

}
