package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ICheckMatricColabTest {

    @Test
    fun `Check return failure if matric is incorrect`() = runTest {
        val colabRepository = mock<ColabRepository>()
        val usecase = ICheckMatricColab(colabRepository)
        val result = usecase("19759a")
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckMatricColab -> For input string: \"19759a\"",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NumberFormatException: For input string: \"19759a\"",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in Repository`() = runTest {
        val colabRepository = mock<ColabRepository>()
        whenever(
            colabRepository.hasMatric(19759)
        ).thenReturn(
            resultFailure(
                "IColabRepository.hasMatric",
                "-",
                Exception()
            )
        )
        val usecase = ICheckMatricColab(colabRepository)
        val result = usecase("19759")
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckMatricColab -> IColabRepository.hasMatric",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return true in executed correctly`() = runTest {
        val colabRepository = mock<ColabRepository>()
        whenever(colabRepository.hasMatric(19759)).thenReturn(
            Result.success(true)
        )
        val usecase = ICheckMatricColab(colabRepository)
        val result = usecase("19759")
        assertTrue(result.isSuccess)
        assertEquals(true, result.getOrNull()!!)
    }

    @Test
    fun `Check return false in executed correctly`() = runTest {
        val colabRepository = mock<ColabRepository>()
        whenever(
            colabRepository.hasMatric(19759)
        ).thenReturn(
            Result.success(false)
        )
        val usecase = ICheckMatricColab(colabRepository)
        val result = usecase("19759")
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }
}