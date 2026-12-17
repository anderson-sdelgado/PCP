package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetNroEquipProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val equipRepository = mock<EquipRepository>()
    private val usecase = IGetNroEquipProprio(
        movEquipProprioRepository,
        equipRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipProprioRepository get`() = runTest {
        whenever(
            movEquipProprioRepository.getIdEquipById(id = 1)
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.getIdEquipById",
                "-",
                Exception()
            )
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetNroEquipProprio -> IMovEquipProprioRepository.getIdEquipById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in EquipRepository getNro`() = runTest {
        whenever(
            movEquipProprioRepository.getIdEquipById(
                id = 1
            )
        ).thenReturn(
            Result.success(10)
        )
        whenever(
            equipRepository.getNroById(
                idEquip = 10
            )
        ).thenReturn(
            resultFailure(
                "IEquipRepository.getNroById",
                "-",
                Exception()
            )
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetNroEquipProprio -> IEquipRepository.getNroById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return nroEquip if GetNroEquipImpl execute success`() = runTest {
        whenever(
            movEquipProprioRepository.getIdEquipById(
                id = 1
            )
        ).thenReturn(
            Result.success(10)
        )
        whenever(equipRepository.getNroById(idEquip = 10)).thenReturn(
            Result.success(100)
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "100",
            result.getOrNull()!!
        )
    }
}