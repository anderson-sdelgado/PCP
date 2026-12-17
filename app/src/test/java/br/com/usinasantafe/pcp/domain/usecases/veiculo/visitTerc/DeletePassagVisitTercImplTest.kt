package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class DeletePassagVisitTercImplTest {

    private val movEquipVisitTercPassagRepository = mock<MovEquipVisitTercPassagRepository>()
    private val usecase = IDeletePassagVisitTerc(movEquipVisitTercPassagRepository)

    @Test
    fun `Chech return failure Usecase if have error in MovEquipVisitTercPassagRepository delete`() =
        runTest {
            whenever(
                movEquipVisitTercPassagRepository.delete(
                    idVisitTerc = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercPassagRepository.delete",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                idVisitTerc = 1,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IDeletePassagVisitTerc -> IMovEquipVisitTercPassagRepository.delete",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipVisitTercPassagRepository delete execute success`() =
        runTest {
            whenever(
                movEquipVisitTercPassagRepository.delete(
                    idVisitTerc = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                idVisitTerc = 1,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }
}