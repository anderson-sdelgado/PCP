package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetMatricColabTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val usecase = IGetMatricColab(
        movEquipProprioRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipProprioRepository get`() = runTest {
        whenever(
            movEquipProprioRepository.getMatricColabById(id = 1)
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.getMatricColabById",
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
            "IGetMatricColab -> IMovEquipProprioRepository.getMatricColabById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return matricColab if GetMatricColabImpl execute success`() = runTest {
        whenever(
            movEquipProprioRepository.getMatricColabById(id = 1)
        ).thenReturn(
            Result.success(19759)
        )
        val result = usecase(id = 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "19759",
            result.getOrNull()!!
        )
    }
}