package br.com.usinasantafe.pcp.domain.usecases.veiculoResidencia

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.token
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date

class ISendMovResidenciaListTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val configRepository = mock<ConfigRepository>()
    private val usecase = ISendMovResidenciaList(
        movEquipResidenciaRepository,
        configRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository listSend`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.listSend()
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.listSend",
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
                "ISendMovResidenciaList -> IMovEquipResidenciaRepository.listSend",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in ConfigRepository GetConfig`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.listSend()
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipResidencia(
                            idMovEquipResidencia = 1,
                            matricVigiaMovEquipResidencia = 19759,
                            idLocalMovEquipResidencia = 1,
                            tipoMovEquipResidencia = TypeMovEquip.INPUT,
                            dthrMovEquipResidencia = Date(1723213270250),
                            motoristaMovEquipResidencia = "MOTORISTA TESTE",
                            veiculoMovEquipResidencia = "VEICULO TESTE",
                            placaMovEquipResidencia = "PLACA TESTE",
                            observMovEquipResidencia = "OBSERV TESTE",
                            statusMovEquipResidencia = StatusData.OPEN,
                            statusSendMovEquipResidencia = StatusSend.SEND,
                            statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                        )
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
                "ISendMovResidenciaList -> IConfigRepository.getConfig",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository send`() =
        runTest {
            val entityList = listOf(
                MovEquipResidencia(
                    idMovEquipResidencia = 1,
                    matricVigiaMovEquipResidencia = 19759,
                    idLocalMovEquipResidencia = 1,
                    tipoMovEquipResidencia = TypeMovEquip.INPUT,
                    dthrMovEquipResidencia = Date(1723213270250),
                    motoristaMovEquipResidencia = "MOTORISTA TESTE",
                    veiculoMovEquipResidencia = "VEICULO TESTE",
                    placaMovEquipResidencia = "PLACA TESTE",
                    observMovEquipResidencia = "OBSERV TESTE",
                    statusMovEquipResidencia = StatusData.OPEN,
                    statusSendMovEquipResidencia = StatusSend.SEND,
                    statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                )
            )
            val entityConfig = Config(
                idServ = 1,
                number = 16997417840,
                version = "1.00"
            )
            val token = token(
                number = entityConfig.number!!,
                version = entityConfig.version!!,
                idBD = entityConfig.idServ!!
            )
            whenever(
                movEquipResidenciaRepository.listSend()
            ).thenReturn(
                Result.success(entityList)
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(entityConfig)
            )
            whenever(
                movEquipResidenciaRepository.send(
                    list = entityList,
                    number = 16997417840,
                    token = token
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.send",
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
                "ISendMovResidenciaList -> IMovEquipResidenciaRepository.send",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipResidenciaRepository send execute successfully`() =
        runTest {
            val entityList = listOf(
                MovEquipResidencia(
                    idMovEquipResidencia = 1,
                    matricVigiaMovEquipResidencia = 19759,
                    idLocalMovEquipResidencia = 1,
                    tipoMovEquipResidencia = TypeMovEquip.INPUT,
                    dthrMovEquipResidencia = Date(1723213270250),
                    motoristaMovEquipResidencia = "MOTORISTA TESTE",
                    veiculoMovEquipResidencia = "VEICULO TESTE",
                    placaMovEquipResidencia = "PLACA TESTE",
                    observMovEquipResidencia = "OBSERV TESTE",
                    statusMovEquipResidencia = StatusData.OPEN,
                    statusSendMovEquipResidencia = StatusSend.SEND,
                    statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
                )
            )
            val entityConfig = Config(
                idServ = 1,
                number = 16997417840,
                version = "1.00"
            )
            val token = token(
                number = entityConfig.number!!,
                version = entityConfig.version!!,
                idBD = entityConfig.idServ!!
            )
            whenever(
                movEquipResidenciaRepository.listSend()
            ).thenReturn(
                Result.success(entityList)
            )
            whenever(
                configRepository.getConfig()
            ).thenReturn(
                Result.success(entityConfig)
            )
            whenever(
                movEquipResidenciaRepository.send(
                    list = entityList,
                    number = 16997417840,
                    token = token
                )
            ).thenReturn(
                Result.success(entityList)
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            val entity = list[0]
            assertEquals(
                1,
                entity.idMovEquipResidencia
            )
            assertEquals(
                "PLACA TESTE",
                entity.placaMovEquipResidencia
            )
        }
}