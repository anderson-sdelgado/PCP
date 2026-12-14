package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.variable.MovChave
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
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

class IStartReceiptMovChaveTest {

    private val movChaveRepository = mock<MovChaveRepository>()
    private val usecase = IStartReceiptMovChave(
        movChaveRepository = movChaveRepository
    )

    @Test
    fun `Check return failure if have error in MovChaveRepository get`() =
        runTest {
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.getById",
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
                "IStartReceiptMovChave -> IMovChaveRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveRepository start`() =
        runTest {
            val entity = MovChave(
                idMovChave = 1,
                matricVigiaMovChave = 19035,
                idLocalMovChave = 1,
                tipoMovChave = TypeMovKey.REMOVE,
                dthrMovChave = Date(),
                matricColabMovChave = 19759,
                idChaveMovChave = 1,
                observMovChave = "OBSERVACAO TESTE",
                statusMovChave = StatusData.OPEN,
                statusSendMovChave = StatusSend.SEND,
                statusForeignerMovChave = StatusForeigner.INSIDE
            )
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
            )
            entity.observMovChave = null
            entity.tipoMovChave = TypeMovKey.RECEIPT
            entity.dthrMovChave = Date()
            entity.statusForeignerMovChave = StatusForeigner.OUTSIDE
            whenever(
                movChaveRepository.start(entity)
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.start",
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
                "IStartReceiptMovChave -> IMovChaveRepository.start",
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
            val entity = MovChave(
                idMovChave = 1,
                matricVigiaMovChave = 19035,
                idLocalMovChave = 1,
                tipoMovChave = TypeMovKey.REMOVE,
                dthrMovChave = Date(),
                matricColabMovChave = 19759,
                idChaveMovChave = 1,
                observMovChave = "OBSERVACAO TESTE",
                statusMovChave = StatusData.OPEN,
                statusSendMovChave = StatusSend.SEND,
                statusForeignerMovChave = StatusForeigner.INSIDE
            )
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
            )
            entity.observMovChave = null
            entity.tipoMovChave = TypeMovKey.RECEIPT
            entity.dthrMovChave = Date()
            entity.statusForeignerMovChave = StatusForeigner.OUTSIDE
            whenever(
                movChaveRepository.start(entity)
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