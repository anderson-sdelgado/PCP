package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ICleanEquipSegTest {

    private val movEquipProprioEquipSegRepository = mock<MovEquipProprioEquipSegRepository>()
    private val usecase = ICleanEquipSeg(
        movEquipProprioEquipSegRepository = movEquipProprioEquipSegRepository
    )

    @Test
    fun `Chech return failure Datasource if have error in cleanEquipSeg`() = runTest {
        whenever(
            movEquipProprioEquipSegRepository.clean()
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioEquipSegRepository.clean",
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
            "ICleanEquipSeg -> IMovEquipProprioEquipSegRepository.clean",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            Exception().toString(),
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Chech return true Datasource if cleanEquipSeg execute success`() = runTest {
        whenever(
            movEquipProprioEquipSegRepository.clean()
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