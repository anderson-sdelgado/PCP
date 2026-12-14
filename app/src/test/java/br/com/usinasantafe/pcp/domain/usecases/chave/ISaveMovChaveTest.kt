package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.entities.variable.MovChave
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.any
import org.mockito.kotlin.eq
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class ISaveMovChaveTest {

    private val configRepository = mock<ConfigRepository>()
    private val movChaveRepository = mock<MovChaveRepository>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val usecase = ISaveMovChave(
        configRepository = configRepository,
        movChaveRepository = movChaveRepository,
        startProcessSendData = startProcessSendData,
    )

    @Test
    fun `Check return failure if have error in ConfigRepository getConfig - REMOVE`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                resultFailure(
                    "IConfigRepository.getConfig",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveRepository save - REMOVE`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        matricVigia = 19759,
                        idLocal = 1
                    )
                )
            )
            whenever(
                movChaveRepository.save(
                    matricVigia = eq(19759),
                    idLocal = eq(1),
                    uuid = any()
                )
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.save",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IMovChaveRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct if function execute successfully - REMOVE`() =
        runTest {
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        matricVigia = 19759,
                        idLocal = 1
                    )
                )
            )
            whenever(
                movChaveRepository.save(
                    matricVigia = eq(19759),
                    idLocal = eq(1),
                    uuid = any()
                )
            ).thenReturn(
                Result.success(1)
            )
            val result = usecase(
                typeMov = TypeMovKey.REMOVE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

    @Test
    fun `Check return failure if have error in SetStatusOutsideMovChave - RECEIPT`() =
        runTest {
            whenever(
                movChaveRepository.setOutside(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.setOutside",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IMovChaveRepository.setOutside",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveRepository get - RECEIPT`() =
        runTest {
            whenever(
                movChaveRepository.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.getById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IMovChaveRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in ConfigRepository getConfig - RECEIPT`() =
        runTest {
            whenever(
                movChaveRepository.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                Result.success(
                    MovChave(
                        uuidMainMovChave = "UUID"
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
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovChaveRepository save - RECEIPT`() =
        runTest {
            whenever(
                movChaveRepository.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                Result.success(
                    MovChave(
                        uuidMainMovChave = "UUID"
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        matricVigia = 19759,
                        idLocal = 1
                    )
                )
            )
            whenever(
                movChaveRepository.save(
                    matricVigia = 19759,
                    idLocal = 1,
                    uuid = "UUID"
                )
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.save",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChave -> IMovChaveRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct if function execute successfully - RECEIPT`() =
        runTest {
            whenever(
                movChaveRepository.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                Result.success(
                    MovChave(
                        uuidMainMovChave = "UUID"
                    )
                )
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(
                    Config(
                        matricVigia = 19759,
                        idLocal = 1
                    )
                )
            )
            whenever(
                movChaveRepository.save(
                    matricVigia = 19759,
                    idLocal = 1,
                    uuid = "UUID"
                )
            ).thenReturn(
                Result.success(1)
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

}