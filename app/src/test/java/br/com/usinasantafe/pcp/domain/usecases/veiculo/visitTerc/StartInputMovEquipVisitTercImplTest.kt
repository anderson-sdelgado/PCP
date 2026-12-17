package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class StartInputMovEquipVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val movEquipVisitTercPassagRepository = mock<MovEquipVisitTercPassagRepository>()
    private val usecase = IStartInputMovEquipVisitTerc(
        movEquipVisitTercRepository,
        movEquipVisitTercPassagRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository start`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.start()
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.start",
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
                "IStartInputMovEquipVisitTerc -> IMovEquipVisitTercRepository.start",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercPassagRepository clear`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.start()
            ).thenReturn(
                Result.success(Unit)
            )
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
                "IStartInputMovEquipVisitTerc -> IMovEquipVisitTercPassagRepository.clean",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if StartMovEquipVisitTercImpl execute successfully`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.start()
            ).thenReturn(
                Result.success(Unit)
            )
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