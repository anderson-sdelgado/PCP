package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class IStartRemoveMovChaveEquipTest {

    private val movChaveEquipRepository = mock<MovChaveEquipRepository>()
    private val usecase = IStartRemoveMovChaveEquip(
        movChaveEquipRepository = movChaveEquipRepository
    )

    @Test
    fun `Check return failure if have error in MovChaveRepository get`() =
        runTest {
            whenever(
                movChaveEquipRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.getById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartRemoveMovChaveEquip -> IMovChaveEquipRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveEquipRepository start`() =
        runTest {
            val entity = MovChaveEquip(
                idMovChaveEquip = 1,
                matricVigiaMovChaveEquip = 19035,
                idLocalMovChaveEquip = 1,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                dthrMovChaveEquip = Date(),
                matricColabMovChaveEquip = 19759,
                idEquipMovChaveEquip = 1,
                observMovChaveEquip = "OBSERVACAO TESTE",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE
            )
            whenever(
                movChaveEquipRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
            )
            entity.observMovChaveEquip = null
            entity.tipoMovChaveEquip = TypeMovKey.REMOVE
            entity.dthrMovChaveEquip = Date()
            entity.statusForeignerMovChaveEquip = StatusForeigner.OUTSIDE
            whenever(
                movChaveEquipRepository.start(entity)
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.start",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartRemoveMovChaveEquip -> IMovChaveEquipRepository.start",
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
                matricVigiaMovChaveEquip = 19035,
                idLocalMovChaveEquip = 1,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                dthrMovChaveEquip = Date(),
                matricColabMovChaveEquip = 19759,
                idEquipMovChaveEquip = 1,
                observMovChaveEquip = "OBSERVACAO TESTE",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE
            )
            whenever(
                movChaveEquipRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
            )
            entity.observMovChaveEquip = null
            entity.tipoMovChaveEquip = TypeMovKey.REMOVE
            entity.dthrMovChaveEquip = Date()
            entity.statusForeignerMovChaveEquip = StatusForeigner.OUTSIDE
            whenever(
                movChaveEquipRepository.start(entity)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
        }

}