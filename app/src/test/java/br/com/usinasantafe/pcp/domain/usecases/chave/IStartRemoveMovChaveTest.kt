package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class IStartRemoveMovChaveTest {

    private val movChaveRepository = mock<MovChaveRepository>()
    private val usecase = IStartRemoveMovChave(
        movChaveRepository = movChaveRepository
    )

    @Test
    fun `Check return failure if have error in MovChaveRepository start`() =
        runTest {
            whenever(
                movChaveRepository.start()
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.start",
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
                "IStartRemoveMovChave -> IMovChaveRepository.start",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if IStartRemoveChave execute successfully`() =
        runTest {
            whenever(
                movChaveRepository.start()
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
        }

}