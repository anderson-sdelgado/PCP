package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class CleanPassagVisitTercImplTest {

    private val movEquipVisitTercPassagRepository = mock<MovEquipVisitTercPassagRepository>()
    private val usecase = ICleanPassagVisitTerc(movEquipVisitTercPassagRepository)

    @Test
    fun `Check return failure Datasource if have error in cleanPassag`() = runTest {
        whenever(
            movEquipVisitTercPassagRepository.clean()
        ).thenReturn(
            resultFailure(
                "IMovEquipVisitTercPassagRepository.clean",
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
            "ICleanPassagVisitTerc -> IMovEquipVisitTercPassagRepository.clean",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            Exception().toString(),
            result.exceptionOrNull()!!.cause.toString()
        )
    }
    
    @Test
    fun `Check return true Datasource if cleanPassag execute success`() = runTest {
        whenever(
            movEquipVisitTercPassagRepository.clean()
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