package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.variable.MovChave
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class ISetStatusSentMovChaveTest {

    private val movChaveRepository = mock<MovChaveRepository>()
    private val usecase = ISetStatusSentMovChave(movChaveRepository)

    @Test
    fun `Check return failure if have error in MovChaveRepository setSent`() =
        runTest {
            val list = listOf(
                MovChave(
                    idMovChave = 1
                )
            )
            whenever(
                movChaveRepository.setSent(list)
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.setSent",
                    "-",
                    Exception()
                )
            )
            val result = usecase(list)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetStatusSentMovChave -> IMovChaveRepository.setSent",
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
            val list = listOf(
                MovChave(
                    idMovChave = 1
                )
            )
            whenever(
                movChaveRepository.setSent(list)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(list)
            assertEquals(
                true,
                result.isSuccess
            )
        }

}