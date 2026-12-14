package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprio
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class ISetStatusSentMovEquipProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val usecase = ISetStatusSentMovProprio(movEquipProprioRepository)

    @Test
    fun `Check return failure if have error in MovEquipProprioRepository setStatusSent`() =
        runTest {
            val list = listOf(
                MovEquipProprio(
                    idMovEquipProprio = 1
                )
            )
            whenever(
                movEquipProprioRepository.setSent(list)
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.setSent",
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
                "ISetStatusSentMovProprio -> IMovEquipProprioRepository.setSent",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipProprioRepository setStatusSent execute successfully`() =
        runTest {
            val list = listOf(
                MovEquipProprio(
                    idMovEquipProprio = 1
                )
            )
            whenever(
                movEquipProprioRepository.setSent(list)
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