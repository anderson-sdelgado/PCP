package br.com.usinasantafe.pcp.external.room.datasource.variable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipResidenciaDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipResidenciaRoomDatasourceTest {

    private lateinit var movEquipResidenciaDao: MovEquipResidenciaDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java
        ).allowMainThreadQueries().build()
        movEquipResidenciaDao = db.movEquipResidenciaDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check exception if not have mov`() = runTest {
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        val exception = try {
            datasource.listOpen()
            null
        } catch (exception: Exception) {
            exception
        }
        assertEquals(
            null,
            exception
        )
    }

    @Test
    fun `Check return true if have mov open`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        movEquipResidenciaDao.insert(
            movEquipResidenciaRoomModel
        )
        val result = datasource.listOpen()
        assertEquals(
            true,
            result.isSuccess
        )
        val model = result.getOrNull()!![0]
        assertEquals(
            "MOTORISTA TESTE",
            model.motoristaMovEquipResidencia
        )
        assertEquals(
            "PLACA TESTE",
            model.placaMovEquipResidencia
        )
    }

    @Test
    fun `Check alter status in mov open set`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        movEquipResidenciaDao.insert(
            movEquipResidenciaRoomModel
        )
        val roomModelBefore = movEquipResidenciaDao.getById(1)
        assertEquals(
            StatusData.OPEN,
            roomModelBefore.statusMovEquipResidencia
        )
        val result = datasource.setClose(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipResidenciaDao.getById(1)
        assertEquals(
            StatusData.CLOSE,
            roomModelAfter.statusMovEquipResidencia
        )
    }

    @Test
    fun `Check add movEquipResidencia`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        val resultSave = datasource.save(movEquipResidenciaRoomModel)
        val id = resultSave.getOrNull()!!
        assertEquals(
            1,
            id.toInt()
        )
        val resultList = datasource.listOpen()
        assertEquals(
            true,
            resultList.isSuccess
        )
        val model = resultList.getOrNull()!![0]
        assertEquals(
            movEquipResidenciaRoomModel.dthrMovEquipResidencia,
            model.dthrMovEquipResidencia
        )
        assertEquals(
            movEquipResidenciaRoomModel.placaMovEquipResidencia,
            model.placaMovEquipResidencia
        )
    }

    @Test
    fun `Check return failure in get if not have mov with id researched`() = runTest {
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        val exception = try {
            datasource.getById(1)
            null
        } catch (exception: Exception) {
            exception
        }
        assertEquals(
            null,
            exception
        )
    }

    @Test
    fun `Check return roomModel if get execute correctly`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(movEquipResidenciaRoomModel)
        val result = datasource.getById(1)
        assertEquals(
            true,
            result.isSuccess
        )
        val roomModel = result.getOrNull()!!
        assertEquals(
            "OBSERV TESTE",
            roomModel.observMovEquipResidencia
        )
    }

    @Test
    fun `Check return true if setMotorista execute correctly`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(movEquipResidenciaRoomModel)
        val result = datasource.setMotorista("MOTORISTA TESTE ALTERAR", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipResidenciaDao.getById(1)
        assertEquals(
            "MOTORISTA TESTE ALTERAR",
            roomModelAfter.motoristaMovEquipResidencia
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipResidencia
        )
    }

    @Test
    fun `Check return true if setObserv execute correctly`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(movEquipResidenciaRoomModel)
        val result = datasource.setObserv("OBSERV TESTE ALTERAR", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipResidenciaDao.getById(1)
        assertEquals(
            "OBSERV TESTE ALTERAR",
            roomModelAfter.observMovEquipResidencia
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipResidencia
        )
    }

    @Test
    fun `Check return true if setObserv execute correctly null`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(movEquipResidenciaRoomModel)
        val result = datasource.setObserv(null, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipResidenciaDao.getById(1)
        assertEquals(
            null,
            roomModelAfter.observMovEquipResidencia
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipResidencia
        )
    }

    @Test
    fun `Check return true if setOutside execute correctly null`() = runTest {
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        movEquipResidenciaDao.insert(
            movEquipResidenciaRoomModel
        )
        val roomModelBefore = movEquipResidenciaDao.getById(1)
        assertEquals(
            StatusForeigner.INSIDE,
            roomModelBefore.statusMovEquipForeignerResidencia
        )
        val result = datasource.setOutside(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipResidenciaDao.getById(1)
        assertEquals(
            StatusForeigner.OUTSIDE,
            roomModelAfter.statusMovEquipForeignerResidencia
        )
    }

    @Test
    fun `Check return true if setPlaca execute correctly`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(movEquipResidenciaRoomModel)
        val result = datasource.setPlaca(
            "PLACA TESTE ALTERAR",
            1
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipResidenciaDao.getById(1)
        assertEquals(
            "PLACA TESTE ALTERAR",
            roomModelAfter.placaMovEquipResidencia
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipResidencia
        )
    }

    @Test
    fun `Check return true if setVeiculo execute correctly`() = runTest {
        val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(movEquipResidenciaRoomModel)
        val result = datasource.setVeiculo("VEICULO TESTE ALTERAR", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipResidenciaDao.getById(1)
        assertEquals(
            "VEICULO TESTE ALTERAR",
            roomModelAfter.veiculoMovEquipResidencia
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipResidencia
        )
    }

    @Test
    fun `CheckSend - Check return true if have mov send`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
            val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
            datasource.save(movEquipResidenciaRoomModel)
            val result = datasource.hasSend()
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
    fun `CheckSend - Check return false if not have mov send`() =
        runTest {
            val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
            val result = datasource.hasSend()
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
    fun `Check return list if have mov send`() = runTest {
        val roomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(roomModel)
        val result = datasource.listSend()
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
            roomModel.dthrMovEquipResidencia,
            entity.dthrMovEquipResidencia
        )
        assertEquals(
            "MOTORISTA TESTE",
            entity.motoristaMovEquipResidencia
        )
    }

    @Test
    fun `Check return list empty if not have mov send`() = runTest {
        val roomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(roomModel)
        val result = datasource.listSend()
        assertEquals(
            true,
            result.isSuccess
        )
        val list = result.getOrNull()!!
        assertEquals(
            0,
            list.size
        )
    }

    @Test
    fun `setSent - Check return failure in setSent if not have mov`() = runTest {
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        val result = datasource.setSent(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipResidenciaRoomDatasource.setSent",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException: Cannot invoke \"br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipResidenciaRoomModel.setStatusSendMovEquipResidencia(br.com.usinasantafe.pcp.utils.StatusSend)\" because \"roomModel\" is null",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `setSent - Check return true if setSent execute correctly`() = runTest {
        val roomModel = MovEquipResidenciaRoomModel(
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
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(roomModel)
        val result = datasource.setSent(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipResidenciaDao.getById(1)
        assertEquals(
            StatusSend.SENT,
            roomModelAfter.statusSendMovEquipResidencia
        )
        assertEquals(
            "OBSERV TESTE",
            roomModelAfter.observMovEquipResidencia
        )
    }

    @Test
    fun `Check data returned in listSent`() =
        runTest {
            val roomModel1 = MovEquipResidenciaRoomModel(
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
            val roomModel2 = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 2,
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
            val roomModel3 = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 3,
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
            movEquipResidenciaDao.insert(roomModel1)
            movEquipResidenciaDao.insert(roomModel2)
            movEquipResidenciaDao.insert(roomModel3)
            val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
            val result = datasource.listSent()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                2,
                list.size
            )
            assertEquals(
                1,
                list[0].idMovEquipResidencia
            )
            assertEquals(
                2,
                list[1].idMovEquipResidencia
            )
        }

    @Test
    fun `Check data returned in delete`() =
        runTest {
            val roomModel1 = MovEquipResidenciaRoomModel(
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
            val roomModel2 = MovEquipResidenciaRoomModel(
                idMovEquipResidencia = 2,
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
            movEquipResidenciaDao.insert(roomModel1)
            movEquipResidenciaDao.insert(roomModel2)
            val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
            val result = datasource.deleteById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val resultList = datasource.listSent()
            assertEquals(
                true,
                resultList.isSuccess
            )
            val list = resultList.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            assertEquals(
                2,
                list[0].idMovEquipResidencia
            )
        }

    @Test
    fun `CheckOpen - Check return true if have mov open`() =
        runTest {
            val movEquipResidenciaRoomModel = MovEquipResidenciaRoomModel(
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
            val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
            datasource.save(movEquipResidenciaRoomModel)
            val result = datasource.hasOpen()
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
    fun `CheckOpen - Check return false if not have mov open`() =
        runTest {
            val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
            val result = datasource.hasOpen()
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
    fun `ListFoto - returns failure when movement does not exist`() = runTest {
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)

        val result = datasource.listFoto(1)

        assertEquals(true, result.isFailure)
    }

    @Test
    fun `ListFoto - returns photos stored for movement`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        val model = MovEquipResidenciaRoomModel(
            idMovEquipResidencia = 1,
            matricVigiaMovEquipResidencia = 19759,
            idLocalMovEquipResidencia = 1,
            tipoMovEquipResidencia = TypeMovEquip.INPUT,
            dthrMovEquipResidencia = 1723213270250,
            motoristaMovEquipResidencia = "MOTORISTA",
            veiculoMovEquipResidencia = "VEICULO",
            placaMovEquipResidencia = "ABC1234",
            observMovEquipResidencia = "TESTE OBSERV",
            statusMovEquipResidencia = StatusData.OPEN,
            statusSendMovEquipResidencia = StatusSend.STARTED,
            statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            fotoList = fotos
        )
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(model)

        val result = datasource.listFoto(1)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `AddFoto - adds photo to movement`() = runTest {
        val model = MovEquipResidenciaRoomModel(
            idMovEquipResidencia = 1,
            matricVigiaMovEquipResidencia = 19759,
            idLocalMovEquipResidencia = 1,
            tipoMovEquipResidencia = TypeMovEquip.INPUT,
            dthrMovEquipResidencia = 1723213270250,
            motoristaMovEquipResidencia = "MOTORISTA",
            veiculoMovEquipResidencia = "VEICULO",
            placaMovEquipResidencia = "ABC1234",
            observMovEquipResidencia = "TESTE OBSERV",
            statusMovEquipResidencia = StatusData.OPEN,
            statusSendMovEquipResidencia = StatusSend.STARTED,
            statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            fotoList = emptyList()
        )
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(model)

        val result = datasource.addFoto("foto-1", 1)

        assertEquals(true, result.isSuccess)
        assertEquals(listOf("foto-1"), datasource.listFoto(1).getOrThrow())
    }

    @Test
    fun `RemoveFoto - removes photo from movement`() = runTest {
        val model = MovEquipResidenciaRoomModel(
            idMovEquipResidencia = 1,
            matricVigiaMovEquipResidencia = 19759,
            idLocalMovEquipResidencia = 1,
            tipoMovEquipResidencia = TypeMovEquip.INPUT,
            dthrMovEquipResidencia = 1723213270250,
            motoristaMovEquipResidencia = "MOTORISTA",
            veiculoMovEquipResidencia = "VEICULO",
            placaMovEquipResidencia = "ABC1234",
            observMovEquipResidencia = "TESTE OBSERV",
            statusMovEquipResidencia = StatusData.OPEN,
            statusSendMovEquipResidencia = StatusSend.STARTED,
            statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            fotoList = listOf("foto-1", "foto-2")
        )
        val datasource = IMovEquipResidenciaRoomDatasource(movEquipResidenciaDao)
        datasource.save(model)

        val result = datasource.removeFoto("foto-1", 1)

        assertEquals(true, result.isSuccess)
        assertEquals(listOf("foto-2"), datasource.listFoto(1).getOrThrow())
    }

}