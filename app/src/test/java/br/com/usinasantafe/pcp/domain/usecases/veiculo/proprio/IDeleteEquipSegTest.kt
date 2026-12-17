package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IDeleteEquipSegTest {

    private val movEquipProprioEquipSegRepository = mock<MovEquipProprioEquipSegRepository>()
    private val usecase = IDeleteEquipSeg(
        movEquipProprioEquipSegRepository = movEquipProprioEquipSegRepository
    )

    @Test
    fun `Chech return failure Usecase if have error in MovEquipProprioEquipSegRepository`() =
        runTest {
            whenever(
                movEquipProprioEquipSegRepository.delete(
                    idEquip = 10,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioEquipSegRepository.delete",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                idEquip = 10,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IDeleteEquipSeg -> IMovEquipProprioEquipSegRepository.delete",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Chech return true if MovEquipProprioEquipSegRepository delete execute success`() =
        runTest {
            whenever(
                movEquipProprioEquipSegRepository.delete(
                    idEquip = 10,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                idEquip = 10,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

}