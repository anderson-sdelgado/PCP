package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CloseAllMovProprio {
    suspend operator fun invoke(): EmptyResult
}

class ICloseAllMovProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
) : CloseAllMovProprio {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val entityList = movEquipProprioRepository.listOpen().getOrThrow()
            for(entity in entityList){
                movEquipProprioRepository.setClose(entity.idMovEquipProprio!!).getOrThrow()
            }
        }

}
