package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.entities.variable.MovChave
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class ISendMovChaveListTest {

    private val movChaveRepository = mock<MovChaveRepository>()
    private val configRepository = mock<ConfigRepository>()
    private val usecase = ISendMovChaveList(
        movChaveRepository,
        configRepository
    )

    @Test
    fun `Check return failure if have error in MovChaveRepository listSend`() =
        runTest {
            whenever(
                movChaveRepository.listSend()
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.listSend",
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
                "ISendMovChaveList -> IMovChaveRepository.listSend",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in ConfigRepository getConfig`() =
        runTest {
            val entity = MovChave(
                idMovChave = 1,
                matricVigiaMovChave = 19759,
                dthrMovChave = Date(1723213270250),
                tipoMovChave = TypeMovKey.REMOVE,
                idLocalMovChave = 1,
                idChaveMovChave = 1,
                matricColabMovChave = 19035,
                statusMovChave = StatusData.OPEN,
                statusSendMovChave = StatusSend.SEND,
                statusForeignerMovChave = StatusForeigner.INSIDE,
                observMovChave = "Teste",
                uuidMainMovChave = "UUID"
            )
            whenever(
                movChaveRepository.listSend()
            ).thenReturn(
                Result.success(
                    listOf(
                        entity
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                resultFailure(
                    "IConfigRepository.getConfig",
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
                "ISendMovChaveList -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveRepository send`() =
        runTest {
            val entity = MovChave(
                idMovChave = 1,
                matricVigiaMovChave = 19759,
                dthrMovChave = Date(1723213270250),
                tipoMovChave = TypeMovKey.REMOVE,
                idLocalMovChave = 1,
                idChaveMovChave = 1,
                matricColabMovChave = 19035,
                statusMovChave = StatusData.OPEN,
                statusSendMovChave = StatusSend.SEND,
                statusForeignerMovChave = StatusForeigner.INSIDE,
                observMovChave = "Teste",
                uuidMainMovChave = "UUID"
            )
            whenever(
                movChaveRepository.listSend()
            ).thenReturn(
                Result.success(
                    listOf(
                        entity
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        number = 16997417840,
                        version = "1.00",
                        idServ = 1
                    )
                )
            )
            whenever(
                movChaveRepository.send(
                    list = listOf(entity),
                    number = 16997417840,
                    token = token(
                        number = 16997417840,
                        version = "1.00",
                        idBD = 1
                    )
                )
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.send",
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
                "ISendMovChaveList -> IMovChaveRepository.send",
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
                matricVigiaMovChave = 19759,
                dthrMovChave = Date(1723213270250),
                tipoMovChave = TypeMovKey.REMOVE,
                idLocalMovChave = 1,
                idChaveMovChave = 1,
                matricColabMovChave = 19035,
                statusMovChave = StatusData.OPEN,
                statusSendMovChave = StatusSend.SEND,
                statusForeignerMovChave = StatusForeigner.INSIDE,
                observMovChave = "Teste",
                uuidMainMovChave = "UUID"
            )
            val listReturn = listOf(
                MovChave(
                    idMovChave = 1,
                )
            )
            whenever(
                movChaveRepository.listSend()
            ).thenReturn(
                Result.success(
                    listOf(
                        entity
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        number = 16997417840,
                        version = "1.00",
                        idServ = 1
                    )
                )
            )
            whenever(
                movChaveRepository.send(
                    list = listOf(entity),
                    number = 16997417840,
                    token = token(
                        number = 16997417840,
                        version = "1.00",
                        idBD = 1
                    )
                )
            ).thenReturn(
                Result.success(listReturn)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            val listResult = result.getOrNull()!!
            assertEquals(
                1,
                listResult.size
            )
            val entityResult = listResult[0]
            assertEquals(
                1,
                entityResult.idMovChave
            )
        }
}