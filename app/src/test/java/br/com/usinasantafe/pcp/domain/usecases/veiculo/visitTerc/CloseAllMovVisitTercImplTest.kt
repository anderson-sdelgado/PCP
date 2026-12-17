package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTerc
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class CloseAllMovVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = ICloseAllMovVisitTerc(movEquipVisitTercRepository)

    @Test
    fun `Check return failure if have failure in MovEquipVisitTercRepository listOpen`() = runTest {
        whenever(
            movEquipVisitTercRepository.listOpen()
        ).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRepository.listOpen",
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
            "ICloseAllMovVisitTerc -> IMovEquipVisitTercRepository.listOpen",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have failure in MovEquipVisitTercRepository setClose`() = runTest {
        val movEquipVisitTerc = MovEquipVisitTerc(
            idMovEquipVisitTerc = 1
        )
        whenever(movEquipVisitTercRepository.listOpen()).thenReturn(
            Result.success(
                listOf(
                    movEquipVisitTerc
                )
            )
        )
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
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICloseAllMovVisitTerc -> IMovEquipVisitTercRepository.setClose",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return true if CloseAllMovVisitTercImpl execute successfully`() = runTest {
        val movEquipVisitTerc = MovEquipVisitTerc(
            idMovEquipVisitTerc = 1
        )
        val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
        whenever(movEquipVisitTercRepository.listOpen()).thenReturn(
            Result.success(
                listOf(
                    movEquipVisitTerc
                )
            )
        )
        whenever(
            movEquipVisitTercRepository.setClose(
                1
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val usecase = ICloseAllMovVisitTerc(
            movEquipVisitTercRepository
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
    }
}