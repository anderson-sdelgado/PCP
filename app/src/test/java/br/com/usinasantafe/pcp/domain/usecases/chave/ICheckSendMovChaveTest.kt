package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class ICheckSendMovChaveTest {

    private val movChaveRepository = mock<MovChaveRepository>()
    private val usecase = ICheckSendMovChave(movChaveRepository)

    @Test
    fun `Check return failure if have error in MovChaveRepository checkSend`() =
        runTest {
            whenever(
                movChaveRepository.hasSend()
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.hasSend",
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
                "ICheckSendMovChave -> IMovChaveRepository.hasSend",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct if function execute successfully`() =
        runTest {
            whenever(
                movChaveRepository.hasSend()
            ).thenReturn(
                Result.success(true)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
        }

}