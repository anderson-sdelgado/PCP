package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.usecases.common.ICheckNroEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ICheckNroEquipTest {

    private val equipRepository = mock<EquipRepository>()
    private val usecase = ICheckNroEquip(
        equipRepository = equipRepository
    )

    @Test
    fun `Check return failure if matric is incorrect`() = runTest {
        val result = usecase("100a")
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckNroEquip -> For input string: \"100a\"",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return failure if have error in Repository`() = runTest {
        whenever(
            equipRepository.hasNro(100)
        ).thenReturn(
            resultFailure(
                "IEquipRepository.hasNro",
                "-",
                Exception()
            )
        )
        val result = usecase("100")
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ICheckNroEquip -> IEquipRepository.hasNro",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return true in executed correctly`() = runTest {
        whenever(
            equipRepository.hasNro(19759)
        ).thenReturn(
            Result.success(true)
        )
        val result = usecase("19759")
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
    fun `Check return false in executed correctly`() = runTest {
        whenever(
            equipRepository.hasNro(19759)
        ).thenReturn(
            Result.success(false)
        )
        val result = usecase("19759")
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