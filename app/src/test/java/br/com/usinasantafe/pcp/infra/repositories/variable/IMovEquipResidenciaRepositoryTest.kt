package br.com.usinasantafe.pcp.infra.repositories.variable

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.infra.datasource.retrofit.variable.MovEquipResidenciaRetrofitDatasource
import br.com.usinasantafe.pcp.infra.datasource.room.variable.MovEquipResidenciaRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipResidenciaSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipResidenciaRetrofitModelInput
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipResidenciaRetrofitModelOutput
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.entityToRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipResidenciaSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.sharedPreferencesModelToEntity
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class IMovEquipResidenciaRepositoryTest {

    private val movEquipResidenciaSharedPreferencesDatasource = mock<MovEquipResidenciaSharedPreferencesDatasource>()
    private val movEquipResidenciaRoomDatasource = mock<MovEquipResidenciaRoomDatasource>()
    private val movEquipResidenciaRetrofitDatasource = mock<MovEquipResidenciaRetrofitDatasource>()
    private val repository = IMovEquipResidenciaRepository(
        movEquipResidenciaSharedPreferencesDatasource,
        movEquipResidenciaRoomDatasource,
        movEquipResidenciaRetrofitDatasource
    )

    @Test
    fun `Check failure Datasource in MovEquipResidenciaRoomDatasource listOpen`() = runTest {
        whenever(
            movEquipResidenciaRoomDatasource.listOpen()
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.listOpen()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipResidenciaRepository.listOpen",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return true if have success in MovEquipResidenciaRoomDatasource listOpen`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            val movEquipResidencia = MovEquipResidencia(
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
            whenever(
                movEquipResidenciaRoomDatasource.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        movEquipResidenciaRoomModel
                    )
                )
            )
            val result = repository.listOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            val resultList = result.getOrNull()!!
            assertEquals(
                movEquipResidencia,
                resultList[0]
            )
        }

    @Test
    fun `Check failure Datasource in MovEquipResidenciaRoomDatasource setClose`() = runTest {
        whenever(
            movEquipResidenciaRoomDatasource.setClose(1)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.setClose(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipResidenciaRepository.setClose",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return true if have success in MovEquipResidenciaRoomDatasource setClose`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setClose(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setClose(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Get - Check return failure if have error in MovEquipResidenciaRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.getById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return entity if Get execute successfully`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipResidenciaRoomModel)
            )
            val result = repository.getById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val entity = result.getOrNull()!!
            assertEquals(
                "PLACA TESTE",
                entity.placaMovEquipResidencia
            )
            assertEquals(
                "MOTORISTA TESTE",
                entity.motoristaMovEquipResidencia
            )
            assertEquals(
                "VEICULO TESTE",
                entity.veiculoMovEquipResidencia
            )
        }

    @Test
    fun `GetMotorista - Check return failure if have error in MovEquipResidenciaRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getMotoristaById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.getMotoristaById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return motorista if GetMotorista execute successfully`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipResidenciaRoomModel)
            )
            val result = repository.getMotoristaById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "MOTORISTA TESTE",
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetObserv - Check return failure if have error in MovEquipResidenciaRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getObservById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.getObservById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return observacao if GetObserv execute successfully`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipResidenciaRoomModel)
            )
            val result = repository.getObservById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "OBSERV TESTE",
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetPlaca - Check return failure if have error in MovEquipResidenciaRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getPlacaById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.getPlacaById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return placa if GetPlaca execute successfully`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipResidenciaRoomModel)
            )
            val result = repository.getPlacaById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "PLACA TESTE", result.getOrNull()!!
            )
        }

    @Test
    fun `GetVeiculo - Check return failure if have error in MovEquipResidenciaRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getVeiculoById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.getVeiculoById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return veiculo if GetVeiculo execute successfully`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipResidenciaRoomModel)
            )
            val result = repository.getVeiculoById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "VEICULO TESTE", result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRoomDatasource listInputOpen`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.listInside()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.listInside()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.listInside",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if have success in MovEquipResidenciaRoomDatasource listInputOpen`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        movEquipResidenciaRoomModel
                    )
                )
            )
            val result = repository.listOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            val resultList = result.getOrNull()!!
            assertEquals(
                1, 
                resultList[0].idMovEquipResidencia
            )
            assertEquals(
                19759, 
                resultList[0].matricVigiaMovEquipResidencia
            )
            assertEquals(
                1, 
                resultList[0].idLocalMovEquipResidencia
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaSharedPreferencesDatasource Get`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRoomDatasource Save`() =
        runTest {
            val movEquipResidenciaSharedPreferencesModel = MovEquipResidenciaSharedPreferencesModel(
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
            )
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(movEquipResidenciaSharedPreferencesModel)
            )
            val movEquipResidenciaRoomModel =
                movEquipResidenciaSharedPreferencesModel.sharedPreferencesModelToEntity()
                    .entityToRoomModel(
                        matricVigia = 19759,
                        idLocal = 1
                    )
            whenever(
                movEquipResidenciaRoomDatasource.save(movEquipResidenciaRoomModel)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRoomDatasource Save return is 0`() =
        runTest {
            val movEquipResidenciaSharedPreferencesModel = MovEquipResidenciaSharedPreferencesModel(
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
            )
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(movEquipResidenciaSharedPreferencesModel)
            )
            val movEquipResidenciaRoomModel =
                movEquipResidenciaSharedPreferencesModel.sharedPreferencesModelToEntity()
                    .entityToRoomModel(
                        matricVigia = 19759,
                        idLocal = 1
                    )
            whenever(
                movEquipResidenciaRoomDatasource.save(movEquipResidenciaRoomModel)
            ).thenReturn(
                Result.success(0)
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.save -> Id is 0",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception: Id is 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaSharedPreferencesDatasource clean`() =
        runTest {
            val movEquipResidenciaSharedPreferencesModel = MovEquipResidenciaSharedPreferencesModel(
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
            )
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(movEquipResidenciaSharedPreferencesModel)
            )
            val movEquipResidenciaRoomModel =
                movEquipResidenciaSharedPreferencesModel.sharedPreferencesModelToEntity()
                    .entityToRoomModel(
                        matricVigia = 19759,
                        idLocal = 1
                    )
            whenever(
                movEquipResidenciaRoomDatasource.save(movEquipResidenciaRoomModel)
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.clean()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if MovEquipResidenciaRepositoryImpl save execute successfully`() =
        runTest {
            val movEquipResidenciaSharedPreferencesModel = MovEquipResidenciaSharedPreferencesModel(
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
            )
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(movEquipResidenciaSharedPreferencesModel)
            )
            val movEquipResidenciaRoomModel =
                movEquipResidenciaSharedPreferencesModel.sharedPreferencesModelToEntity()
                    .entityToRoomModel(
                        matricVigia = 19759,
                        idLocal = 1
                    )
            whenever(
                movEquipResidenciaRoomDatasource.save(movEquipResidenciaRoomModel)
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.clean()
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                1,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaSharedPreferencesDatasource setMotorista - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.setMotorista(
                    motorista = "MOTORISTA TESTE"
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setMotorista(
                motorista = "MOTORISTA TESTE",
                flowApp = FlowApp.ADD,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setMotorista",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRoomDatasource setMotorista - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setMotorista(
                    motorista = "MOTORISTA TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setMotorista(
                motorista = "MOTORISTA TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setMotorista",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetMotorista execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.setMotorista(
                    motorista = "MOTORISTA TESTE"
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setMotorista(
                motorista = "MOTORISTA TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return true if SetMotorista execute successfully - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setMotorista(
                    motorista = "MOTORISTA TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setMotorista(
                motorista = "MOTORISTA TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaSharedPreferencesDatasource setObserv - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.setObserv(
                    observ = "OBSERV TESTE"
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setObserv(
                observ = "OBSERV TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setObserv",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRoomDatasource setObserv - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setObserv(
                    observ = "OBSERV TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setObserv(
                observ = "OBSERV TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setObserv",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetObserv execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.setObserv(
                    observ = "OBSERV TESTE"
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = "OBSERV TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return true if SetObserv execute successfully - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setObserv(
                    observ = "OBSERV TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = "OBSERV TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaSharedPreferencesDatasource setPlaca - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.setPlaca(
                    placa = "PLACA TESTE"
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setPlaca(
                placa = "PLACA TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setPlaca",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRoomDatasource setPlaca - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setPlaca(
                    placa = "PLACA TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setPlaca(
                placa = "PLACA TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setPlaca",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetPlaca execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.setPlaca(
                    placa = "PLACA TESTE"
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setPlaca(
                placa = "PLACA TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return true if SetPlaca execute successfully - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setPlaca(
                    placa = "PLACA TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setPlaca(
                placa = "PLACA TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaSharedPreferencesDatasource setVeiculo - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.setVeiculo(
                    veiculo = "VEICULO TESTE"
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setVeiculo(
                veiculo = "VEICULO TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setVeiculo",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRoomDatasource setVeiculo - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setVeiculo(
                    veiculo = "VEICULO TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setVeiculo(
                veiculo = "VEICULO TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setVeiculo",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetVeiculo execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.setVeiculo(
                    veiculo = "VEICULO TESTE"
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setVeiculo(
                veiculo = "VEICULO TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return true if SetVeiculo execute successfully - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setVeiculo(
                    veiculo = "VEICULO TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setVeiculo(
                veiculo = "VEICULO TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource start`() =
        runTest {
            val movEquipResidencia = MovEquipResidencia(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 1000,
                idLocalMovEquipResidencia = 1000,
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
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.save(
                    movEquipResidencia.sharedPreferencesModelToEntity()
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.start(movEquipResidencia)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.start",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if Start execute successfully`() =
        runTest {
            val movEquipResidencia = MovEquipResidencia(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 1000,
                idLocalMovEquipResidencia = 1000,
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
            whenever(
                movEquipResidenciaSharedPreferencesDatasource.save(
                    movEquipResidencia.sharedPreferencesModelToEntity()
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.start(movEquipResidencia)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()
            )
        }

    @Test
    fun `Check failure Datasource in MovEquipResidenciaRoomDatasource setOutside`() = runTest {
        whenever(
            movEquipResidenciaRoomDatasource.setOutside(1)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.setOutside(1)
        assertEquals(
                true,
                result.isFailure
            )
        assertEquals(
            "IMovEquipResidenciaRepository.setOutside",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return true if have success in MovEquipResidenciaRoomDatasource setOutside`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setOutside(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipResidenciaRoomDatasource checkSend`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.hasSend()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.hasSend()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.hasSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `CheckSend - Check return false if not have MovEquipResidencia to send`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.hasSend()
            ).thenReturn(
                Result.success(false)
            )
            val result = repository.hasSend()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                false,
                result.getOrNull()!!
            )
        }

    @Test
    fun `CheckSend - Check return true if have MovEquipResidencia to send`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.hasSend()
            ).thenReturn(
                Result.success(true)
            )
            val result = repository.hasSend()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipResidenciaRoomDatasource listSend`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.listSend()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.listSend()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.listSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if MovEquipVisitTercRepository listSend execute successfully`() =
        runTest {
            val roomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.listSend()
            ).thenReturn(
                Result.success(
                    listOf(roomModel)
                )
            )
            val result = repository.listSend()
            assertEquals(
                true,
                result.isSuccess
            )
            val resultList = result.getOrNull()!!
            assertEquals(
                1,
                resultList[0].idMovEquipResidencia
            )
            assertEquals(
                "OBSERV TESTE",
                resultList[0].observMovEquipResidencia
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipProprioRetrofitDatasource send`() =
        runTest {
            val retrofitModel = MovEquipResidenciaRetrofitModelOutput(
                idMovEquipResidencia = 1,
                nroMatricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT.ordinal + 1,
                dthrMovEquipResidencia = Date(1723213270250).dateToString(),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                nroAparelhoMovEquipResidencia = 16997417840L
            )
            val entity = MovEquipResidencia(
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
            val retrofitModelList = listOf(retrofitModel)
            val list = listOf(entity)
            val token = "123456"
            val number = 16997417840L
            whenever(
                movEquipResidenciaRetrofitDatasource.send(
                    list = retrofitModelList,
                    token = token
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.send(
                list = list,
                token = token,
                number = number
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.send",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if Send execute successfully`() =
        runTest {
            val retrofitModel = MovEquipResidenciaRetrofitModelOutput(
                idMovEquipResidencia = 1,
                nroMatricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT.ordinal + 1,
                dthrMovEquipResidencia = Date(1723213270250).dateToString(),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                nroAparelhoMovEquipResidencia = 16997417840L
            )
            val entity = MovEquipResidencia(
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
            val retrofitModelInput = MovEquipResidenciaRetrofitModelInput(
                idMovEquipResidencia = 1,
            )
            val retrofitModelList = listOf(retrofitModel)
            val entityList = listOf(entity)
            val token = "123456"
            val number = 16997417840L
            whenever(
                movEquipResidenciaRetrofitDatasource.send(
                    list = retrofitModelList,
                    token = token
                )
            ).thenReturn(
                Result.success(
                    listOf(retrofitModelInput)
                )
            )
            val result = repository.send(
                list = entityList,
                token = token,
                number = number
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            val entityRet = list[0]
            assertEquals(
                1,
                entityRet.idMovEquipResidencia
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRoomDatasource setSent`() =
        runTest {
            val entity = MovEquipResidencia(
                idMovEquipResidencia = 1,
            )
            whenever(
                movEquipResidenciaRoomDatasource.setSent(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setSent(
                list = listOf(
                    entity
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure with 2 elements if have error in MovEquipResidenciaRoomDatasource setSent`() =
        runTest {
            val entity1 = MovEquipResidencia(
                idMovEquipResidencia = 1,
            )
            val entity2 = MovEquipResidencia(
                idMovEquipResidencia = 2,
            )
            whenever(
                movEquipResidenciaRoomDatasource.setSent(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipResidenciaRoomDatasource.setSent(2)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setSent(
                list = listOf(
                    entity1,
                    entity2
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.setSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true with 2 elements if MovEquipResidenciaRoomDatasource setSent execute successfully`() =
        runTest {
            val entity1 = MovEquipResidencia(
                idMovEquipResidencia = 1,
            )
            val entity2 = MovEquipResidencia(
                idMovEquipResidencia = 2,
            )
            whenever(
                movEquipResidenciaRoomDatasource.setSent(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipResidenciaRoomDatasource.setSent(2)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setSent(
                list = listOf(
                    entity1,
                    entity2
                )
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in movEquipResidenciaRoomDatasource deleteById`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.deleteById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.deleteById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.deleteById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in movEquipResidenciaRoomDatasource delete`() =
        runTest {
            val roomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(roomModel)
            )
            whenever(
                movEquipResidenciaRoomDatasource.deleteById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.deleteById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.deleteById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if MovEquipProprioRepository delete execute successfully`() =
        runTest {
            val roomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(roomModel)
            )
            whenever(
                movEquipResidenciaRoomDatasource.deleteById(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.deleteById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipResidenciaRoomDatasource listSent`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.listSent()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.listSent()
                assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.listSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if MovEquipResidenciaRepository listSent execute successfully`() =
        runTest {
            val roomModel = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 19759,
                idLocalMovEquipResidencia = 1,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = 1723213270250,
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERV TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SENT,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRoomDatasource.listSent()
            ).thenReturn(
                Result.success(
                    listOf(roomModel)
                )
            )
            val result = repository.listSent()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(1, list.size)
            val model = list[0]
            assertEquals(
                1,
                model.idMovEquipResidencia
            )
            assertEquals(
                "PLACA TESTE",
                model.placaMovEquipResidencia
            )
            assertEquals(
                StatusSend.SENT,
                model.statusSendMovEquipResidencia
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipResidenciaRoomDatasource checkOpen`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.hasOpen()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.hasOpen()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipResidenciaRepository.hasOpen",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `CheckOpen - Check return false if not have MovEquipResidencia to open`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.hasOpen()
            ).thenReturn(
                Result.success(false)
            )
            val result = repository.hasOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                false,
                result.getOrNull()!!
            )
        }

    @Test
    fun `CheckSend - Check return true if have MovEquipResidencia to open`() =
        runTest {
            whenever(
                movEquipResidenciaRoomDatasource.hasOpen()
            ).thenReturn(
                Result.success(true)
            )
            val result = repository.hasOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
        }

    @Test
    fun `listFoto ADD - returns failure from SharedPreferences datasource`() = runTest {
        whenever(movEquipResidenciaSharedPreferencesDatasource.listFoto()).thenReturn(
            resultFailure(
                "IMovEquipResidenciaSharedPreferencesDatasource.listFoto",
                "-",
                Exception()
            )
        )

        val result = repository.listFoto(FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipResidenciaRepository.listFoto -> IMovEquipResidenciaSharedPreferencesDatasource.listFoto",
            result.exceptionOrNull()!!.message
        )
        assertEquals("java.lang.Exception", result.exceptionOrNull()!!.cause.toString())
    }

    @Test
    fun `listFoto ADD - returns photos from SharedPreferences datasource`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipResidenciaSharedPreferencesDatasource.listFoto())
            .thenReturn(Result.success(fotos))

        val result = repository.listFoto(FlowApp.ADD, 17)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `listFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipResidenciaRoomDatasource.listFoto(17)).thenReturn(
            resultFailure(
                "IMovEquipResidenciaRoomDatasource.listFoto",
                "-",
                Exception()
            )
        )

        val result = repository.listFoto(FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipResidenciaRepository.listFoto -> IMovEquipResidenciaRoomDatasource.listFoto",
            result.exceptionOrNull()!!.message
        )
        assertEquals("java.lang.Exception", result.exceptionOrNull()!!.cause.toString())
    }

    @Test
    fun `listFoto CHANGE - returns photos from Room datasource for requested movement`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipResidenciaRoomDatasource.listFoto(17)).thenReturn(Result.success(fotos))

        val result = repository.listFoto(FlowApp.CHANGE, 17)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `addFoto ADD - returns failure from SharedPreferences datasource`() = runTest {
        whenever(movEquipResidenciaSharedPreferencesDatasource.addFoto("foto-1")).thenReturn(
            resultFailure(
                "IMovEquipResidenciaSharedPreferencesDatasource.addFoto",
                "-",
                Exception()
            )
        )

        val result = repository.addFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipResidenciaRepository.addFoto -> IMovEquipResidenciaSharedPreferencesDatasource.addFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `addFoto ADD - returns success from SharedPreferences datasource`() = runTest {
        whenever(movEquipResidenciaSharedPreferencesDatasource.addFoto("foto-1"))
            .thenReturn(Result.success(Unit))

        val result = repository.addFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `addFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipResidenciaRoomDatasource.addFoto("foto-1", 17)).thenReturn(
            resultFailure(
                "IMovEquipResidenciaRoomDatasource.addFoto",
                "-",
                Exception()
            )
        )

        val result = repository.addFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipResidenciaRepository.addFoto -> IMovEquipResidenciaRoomDatasource.addFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `addFoto CHANGE - returns success from Room datasource`() = runTest {
        whenever(movEquipResidenciaRoomDatasource.addFoto("foto-1", 17)).thenReturn(Result.success(Unit))

        val result = repository.addFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `removeFoto ADD - returns failure from SharedPreferences datasource`() = runTest {
        whenever(movEquipResidenciaSharedPreferencesDatasource.removeFoto("foto-1")).thenReturn(
            resultFailure(
                "IMovEquipResidenciaSharedPreferencesDatasource.removeFoto",
                "-",
                Exception()
            )
        )

        val result = repository.removeFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipResidenciaRepository.removeFoto -> IMovEquipResidenciaSharedPreferencesDatasource.removeFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `removeFoto ADD - returns success from SharedPreferences datasource`() = runTest {
        whenever(movEquipResidenciaSharedPreferencesDatasource.removeFoto("foto-1"))
            .thenReturn(Result.success(Unit))

        val result = repository.removeFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `removeFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipResidenciaRoomDatasource.removeFoto("foto-1", 17)).thenReturn(
            resultFailure(
                "IMovEquipResidenciaRoomDatasource.removeFoto",
                "-",
                Exception()
            )
        )

        val result = repository.removeFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipResidenciaRepository.removeFoto -> IMovEquipResidenciaRoomDatasource.removeFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `removeFoto CHANGE - returns success from Room datasource`() = runTest {
        whenever(movEquipResidenciaRoomDatasource.removeFoto("foto-1", 17)).thenReturn(Result.success(Unit))

        val result = repository.removeFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isSuccess)
    }

}