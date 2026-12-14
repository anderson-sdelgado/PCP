package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.domain.entities.stable.Local
import br.com.usinasantafe.pcp.domain.repositories.stable.LocalRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class IGetLocalListTest {

    private val localRepository = mock<LocalRepository>()
    private val usecase = IGetLocalList(
        localRepository = localRepository
    )

    @Test
    fun `Check return failure if have failure in getAll`() = runTest {

        whenever(
            localRepository.listAll()
        ).thenReturn(
            resultFailure(
                "ILocalRepository.listAll",
                "-",
                Exception()
            )
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetLocalList -> ILocalRepository.listAll",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return success`() = runTest {
        whenever(
            localRepository.listAll()
        ).thenReturn(
            Result.success(
                listOf(
                    Local(
                        idLocal = 1,
                        descrLocal = "USINA"
                    )
                )
            )
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        val locals = result.getOrNull()!!
        assertEquals(
            "USINA",
            locals[0].descrLocal
        )
    }
}