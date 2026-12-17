package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class CheckSendMovProprioImplTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val usecase = ICheckSendMovProprio(
        movEquipProprioRepository = movEquipProprioRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipProprioRepository checkSend`() =
        runTest {
            whenever(
                movEquipProprioRepository.hasSend()
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.hasSend",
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
                "ICheckSendMovProprio -> IMovEquipProprioRepository.hasSend",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if have mov to send`() =
        runTest {
            whenever(
                movEquipProprioRepository.hasSend()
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

    @Test
    fun `Check return false if not have mov to send`() =
        runTest {
            whenever(
                movEquipProprioRepository.hasSend()
            ).thenReturn(
                Result.success(false)
            )
            val result = usecase()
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