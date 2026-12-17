package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class SaveMovEquipVisitTercImplTest {

    private val configRepository = mock<ConfigRepository>()
    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val movEquipVisitTercPassagRepository = mock<MovEquipVisitTercPassagRepository>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val usecase = ISaveMovEquipVisitTerc(
        configRepository,
        movEquipVisitTercRepository,
        movEquipVisitTercPassagRepository,
        startProcessSendData,
    )

    @Test
    fun `Chech return failure if have error in ConfigRepository CloseMovVisitTerc`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.setOutside(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.setOutside",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovEquip.OUTPUT,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipVisitTerc -> IMovEquipVisitTercRepository.setOutside",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Chech return failure if have error in ConfigRepository getConfig`() =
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
                typeMov = TypeMovEquip.OUTPUT,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipVisitTerc -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Chech return failure if have error in MovEquipVisitTercRepository Save`() =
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
                movEquipVisitTercRepository.save(19759, 1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.save",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovEquip.OUTPUT,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipVisitTerc -> IMovEquipVisitTercRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Chech return failure if have error in MovEquipVisitTercPassagRepository Save`() =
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
                movEquipVisitTercRepository.save(19759, 1)
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercPassagRepository.save(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercPassagRepository.save",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeMov = TypeMovEquip.OUTPUT,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovEquipVisitTerc -> IMovEquipVisitTercPassagRepository.save",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Chech return true if SaveMovEquipVisitTercImpl execute successfully`() =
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
                movEquipVisitTercRepository.save(19759, 1)
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercPassagRepository.save(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                typeMov = TypeMovEquip.OUTPUT,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }
}