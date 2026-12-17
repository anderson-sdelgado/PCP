package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class IStartMovEquipProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val movEquipProprioEquipSegRepository = mock<MovEquipProprioEquipSegRepository>()
    private val movEquipProprioPassagRepository = mock<MovEquipProprioPassagRepository>()
    private val usecase = IStartMovEquipProprio(
        movEquipProprioRepository,
        movEquipProprioEquipSegRepository,
        movEquipProprioPassagRepository
    )

    @Test
    fun `Check return failure if have failure in MovEquipProprioRepository Start`() = runTest {
        whenever(
            movEquipProprioRepository.start(TypeMovEquip.INPUT)
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.start",
                "-",
                Exception()
            )
        )
        val result = usecase(TypeMovEquip.INPUT)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IStartMovEquipProprio -> IMovEquipProprioRepository.start",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have failure in MovEquipProprioSegRepository clear`() = runTest {
        whenever(
            movEquipProprioRepository.start(TypeMovEquip.INPUT)
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            movEquipProprioEquipSegRepository.clean()
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioEquipSegRepository.clean",
                "-",
                Exception()
            )
        )
        val result = usecase(TypeMovEquip.INPUT)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IStartMovEquipProprio -> IMovEquipProprioEquipSegRepository.clean",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have failure in MovEquipProprioPassagRepository clear`() = runTest {
        whenever(
            movEquipProprioRepository.start(TypeMovEquip.INPUT)
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            movEquipProprioEquipSegRepository.clean()
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            movEquipProprioPassagRepository.clean()
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioPassagRepository.clean",
                "-",
                Exception()
            )
        )
        val result = usecase(TypeMovEquip.INPUT)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IStartMovEquipProprio -> IMovEquipProprioPassagRepository.clean",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return true if execute correctly`() = runTest {
        whenever(
            movEquipProprioRepository.start(TypeMovEquip.INPUT)
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            movEquipProprioEquipSegRepository.clean()
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            movEquipProprioPassagRepository.clean()
        ).thenReturn(
            Result.success(Unit)
        )
        val result = usecase(TypeMovEquip.INPUT)
        assertEquals(
            true,
            result.isSuccess
        )
    }
}