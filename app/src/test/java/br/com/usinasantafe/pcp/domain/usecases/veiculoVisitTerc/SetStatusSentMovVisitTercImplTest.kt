package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTerc
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class SetStatusSentMovVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = ISetStatusSentMovVisitTerc(movEquipVisitTercRepository)

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository setStatusSent`() =
        runTest {
            val list = listOf(
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 1
                )
            )
            whenever(
                movEquipVisitTercRepository.setSent(list)
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.setSent",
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
                "ISetStatusSentMovVisitTerc -> IMovEquipVisitTercRepository.setSent",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipVisitTercRepository setStatusSent execute successfully`() =
        runTest {
            val list = listOf(
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 1
                )
            )
            whenever(
                movEquipVisitTercRepository.setSent(list)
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