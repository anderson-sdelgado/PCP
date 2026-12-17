package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class CloseMovVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = ICloseMovVisitTerc(movEquipVisitTercRepository)

    @Test
    fun `Check return failure if have failure in MovEquipVisitTercRepository setClose`() = runTest {
        whenever(
            movEquipVisitTercRepository.setClose(
                1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRepository.setClose",
                "-",
                Exception()
            )
        )
        val result = usecase(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICloseMovVisitTerc -> IMovEquipVisitTercRepository.setClose",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return true if CloseMovVisitTercImpl execute successfully`() = runTest {
        whenever(
            movEquipVisitTercRepository.setClose(
                1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val usecase = ICloseMovVisitTerc(
            movEquipVisitTercRepository
        )
        val result = usecase(1)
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