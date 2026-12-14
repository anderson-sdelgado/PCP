package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetNomeColab {
    suspend operator fun invoke(matric: String): Result<String>
}

class IGetNomeColab @Inject constructor(
    private val colabRepository: ColabRepository,
) : GetNomeColab {

    override suspend fun invoke(matric: String): Result<String> =
        call(getClassAndMethod()) {
            colabRepository.getNomeByMatric(matric.toInt()).getOrThrow()
        }

}
