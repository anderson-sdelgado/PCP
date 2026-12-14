package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.domain.entities.stable.Local
import br.com.usinasantafe.pcp.domain.repositories.stable.LocalRepository
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import javax.inject.Inject

interface GetLocalList {
    suspend operator fun invoke(): Result<List<Local>>
}

class IGetLocalList @Inject constructor(
    private val localRepository: LocalRepository
): GetLocalList {

    override suspend fun invoke(): Result<List<Local>> =
        call(getClassAndMethod()) {
            localRepository.listAll().getOrThrow()
        }

}
