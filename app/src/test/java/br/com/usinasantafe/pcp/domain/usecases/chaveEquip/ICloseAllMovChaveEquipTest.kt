package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class ICloseAllMovChaveEquipTest {

    private val movChaveEquipRepository = mock<MovChaveEquipRepository>()
    private val usecase = ICloseAllMovChaveEquip(
        movChaveEquipRepository
    )

    @Test
    fun `Check return failure if have error in MovChaveRepository listOpen`() =
        runTest {
            whenever(
                movChaveEquipRepository.listOpen()
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.listOpen",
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
                "ICloseAllMovChaveEquip -> IMovChaveEquipRepository.listOpen",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveRepository setClose`() =
        runTest {
            val entity = MovChaveEquip(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date(),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip= 1,
                idLocalMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                matricVigiaMovChaveEquip = 19035,
                observMovChaveEquip = "teste",
            )
            whenever(
                movChaveEquipRepository.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        entity
                    )
                )
            )
            whenever(
                movChaveEquipRepository.setClose(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.setClose",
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
                "ICloseAllMovChaveEquip -> IMovChaveEquipRepository.setClose",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct if function execute successfully`() =
        runTest {
            val entity = MovChaveEquip(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date(),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip= 1,
                idLocalMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                matricVigiaMovChaveEquip = 19035,
                observMovChaveEquip = "teste",
            )
            whenever(
                movChaveEquipRepository.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        entity
                    )
                )
            )
            whenever(
                movChaveEquipRepository.setClose(1)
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