package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ICleanPassagColabTest {

    private val movEquipProprioPassagRepository = mock<MovEquipProprioPassagRepository>()
    private val usecase = ICleanPassagColab(
        movEquipProprioPassagRepository = movEquipProprioPassagRepository
    )

    @Test
    fun `Chech return failure Datasource if have error in cleanPassag`() = runTest {
        whenever(
            movEquipProprioPassagRepository.clean()
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioPassagRepository.clean",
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
            "ICleanPassagColab -> IMovEquipProprioPassagRepository.clean",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            Exception().toString(),
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Chech return true Datasource if cleanPassag execute success`() = runTest {
        whenever(
            movEquipProprioPassagRepository.clean()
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