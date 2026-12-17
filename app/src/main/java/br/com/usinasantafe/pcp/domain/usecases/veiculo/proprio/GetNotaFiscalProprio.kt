package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetNotaFiscalProprio {
    suspend operator fun invoke(
        id: Int
    ): Result<String?>
}

class IGetNotaFiscalProprio @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository
) : GetNotaFiscalProprio {

    override suspend fun invoke(
        id: Int
    ): Result<String?> =
        call(getClassAndMethod()) {
            val notaFiscalVal = movEquipProprioRepository.getNotaFiscalById(id = id).getOrThrow()
            if(notaFiscalVal == null) null else notaFiscalVal.toString()
        }

}
