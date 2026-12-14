package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.utils.AppError
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class IGetStatusSendTest {

    private val configRepository = mock<ConfigRepository>()
    private val usecase = IGetStatusSend(
        configRepository = configRepository
    )

    @Test
    fun `Check throw failure if status flow fails`() =
        runTest {
            whenever(
                configRepository.getStatusSend()
            ).thenReturn(
                flow { throw Exception() }
            )
            val error = assertFailsWith<AppError> {
                usecase().toList()
            }
            assertEquals("IGetStatusSend", error.message)
            assertEquals("java.lang.Exception", error.cause.toString())
        }

    @Test
    fun `Check return correct if function execute successfully`() =
        runTest {
            whenever(
                configRepository.getStatusSend()
            ).thenReturn(
                flowOf(StatusSend.SEND)
            )
            val resultFlow = usecase()
            val list = resultFlow.toList()
            assertEquals(1, list.count())
            assertEquals(StatusSend.SEND, list[0])
        }

}