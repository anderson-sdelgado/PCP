package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface CheckMatricColab {
    suspend operator fun invoke(matricColab: String): Result<Boolean>
}

class ICheckMatricColab @Inject constructor(
    private val colabRepository: ColabRepository
): CheckMatricColab {

    override suspend fun invoke(matricColab: String): Result<Boolean> =
        call(getClassAndMethod()) {
            val matric = matricColab.toInt()
            colabRepository.hasMatric(matric).getOrThrow()
        }

}
