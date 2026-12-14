package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class ISetStatusSendTest {

    private val configRepository = mock<ConfigRepository>()
    private val usecase = ISetStatusSend(
        configRepository = configRepository
    )

    @Test
    fun `Check return failure if have error in ConfigRepository setSend`() =
        runTest {
            whenever(
                configRepository.setStatusSend(
                    StatusSend.SEND
                )
            ).thenReturn(
                resultFailure(
                    "IConfigRepository.setStatusSend",
                    "-",
                    Exception()
                )
            )
            val result = usecase(StatusSend.SEND)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetStatusSend -> IConfigRepository.setStatusSend",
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
                configRepository.setStatusSend(
                    StatusSend.SEND
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(StatusSend.SEND)
            assertEquals(
                true,
                result.isSuccess
            )
        }

}