package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprio
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ICloseAllMovProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val usecase = ICloseAllMovProprio(
        movEquipProprioRepository,
    )

    @Test
    fun `Check return failure if have failure in MovEquipProprioRepository listOpen`() = runTest {
        whenever(
            movEquipProprioRepository.listOpen()
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.listOpen",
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
            "ICloseAllMovProprio -> IMovEquipProprioRepository.listOpen",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have failure in MovEquipProprioRepository setClose`() = runTest {
        val movEquipProprio = MovEquipProprio(
            idMovEquipProprio = 1
        )
        whenever(
            movEquipProprioRepository.listOpen()
        ).thenReturn(
            Result.success(
                listOf(
                    movEquipProprio
                )
            )
        )
        whenever(
            movEquipProprioRepository.setClose(
                1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.setClose",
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
            "ICloseAllMovProprio -> IMovEquipProprioRepository.setClose",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return true if CloseAllMovProprioImpl execute successfully`() = runTest {
        val movEquipProprio = MovEquipProprio(
            idMovEquipProprio = 1
        )
        whenever(
            movEquipProprioRepository.listOpen()
        ).thenReturn(
            Result.success(
                listOf(
                    movEquipProprio
                )
            )
        )
        whenever(
            movEquipProprioRepository.setClose(
                1
            )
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