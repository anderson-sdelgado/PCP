package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IDeletePassagColabTest {

    private val movEquipProprioPassagRepository = mock<MovEquipProprioPassagRepository>()
    private val usecase = IDeletePassagColab(
        movEquipProprioPassagRepository = movEquipProprioPassagRepository
    )

    @Test
    fun `Chech return failure Usecase if have error in MovEquipProprioPassagRepository`() =
        runTest {
            whenever(
                movEquipProprioPassagRepository.delete(
                    matricColab = 19759,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioPassagRepository.delete",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                matricColab = 19759,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IDeletePassagColab -> IMovEquipProprioPassagRepository.delete",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipProprioPassagRepository delete execute success`() =
        runTest {
            whenever(
                movEquipProprioPassagRepository.delete(
                    matricColab = 19759,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                matricColab = 19759,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

}