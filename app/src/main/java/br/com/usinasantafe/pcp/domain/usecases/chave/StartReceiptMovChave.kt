package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import java.util.Date
import javax.inject.Inject

interface StartReceiptMovChave {
    suspend operator fun invoke(id: Int): EmptyResult
}

class IStartReceiptMovChave @Inject constructor(
    private val movChaveRepository: MovChaveRepository
): StartReceiptMovChave {

    override suspend fun invoke(id: Int): EmptyResult =
        call(getClassAndMethod()) {
            val movChave = movChaveRepository.getById(id).getOrThrow()
            movChave.observMovChave = null
            movChave.tipoMovChave = TypeMovKey.RECEIPT
            movChave.dthrMovChave = Date()
            movChave.statusForeignerMovChave = StatusForeigner.OUTSIDE
            movChaveRepository.start(movChave).getOrThrow()
        }

}
