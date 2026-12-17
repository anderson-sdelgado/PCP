package br.com.usinasantafe.pcp.external.room.datasource.variable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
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
class IMovEquipProprioRoomDatasourceTest {

    private lateinit var movEquipProprioDao: MovEquipProprioDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java).allowMainThreadQueries().build()
        movEquipProprioDao = db.movEquipProprioDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check exception if not have mov`() = runTest {
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        val exception = try {
            datasource.listOpen()
            null
        } catch (exception: Exception){
            exception
        }
        assertEquals(
            null,
            exception
        )
    }

    @Test
    fun `Check return list if have mov open`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        movEquipProprioDao.insert(
            movEquipProprioRoomModel
        )
        val result = datasource.listOpen()
        assertEquals(
            true,
            result.isSuccess
        )
        val resultList = result.getOrNull()!!
        assertEquals(
            movEquipProprioRoomModel.dthrMovEquipProprio,
            resultList[0].dthrMovEquipProprio
        )
    }

    @Test
    fun `Check alter status in mov open set`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        val id = movEquipProprioDao.insert(
            movEquipProprioRoomModel
        )
        val movEquipProprioRoomModelBefore = movEquipProprioDao.getById(id.toInt())
        assertEquals(
            StatusData.OPEN,
            movEquipProprioRoomModelBefore.statusMovEquipProprio
        )
        val result = datasource.setClose(1)
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(id.toInt())
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            StatusData.CLOSE,
            movEquipProprioRoomModelAfter.statusMovEquipProprio
        )
    }

    @Test
    fun `Check add movEquipProprio`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        val resultSave = datasource.save(movEquipProprioRoomModel)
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
            movEquipProprioRoomModel.dthrMovEquipProprio,
            model.dthrMovEquipProprio
        )
        assertEquals(
            movEquipProprioRoomModel.destinoMovEquipProprio,
            model.destinoMovEquipProprio
        )
    }

    @Test
    fun `Check return true if have mov send`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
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
    fun `Check return false if not have mov send`() = runTest {
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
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
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.listSend()
        assertEquals(
            true,
            result.isSuccess
        )
        val resultList = result.getOrNull()!!
        assertEquals(
            movEquipProprioRoomModel.dthrMovEquipProprio,
            resultList[0].dthrMovEquipProprio
        )
        assertEquals(
            1,
            resultList[0].idMovEquipProprio
        )
    }

    @Test
    fun `Sent - Check return failure if not have mov`() = runTest {
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        val result = datasource.setSent(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipProprioRoomDatasource.setSent",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException: Cannot invoke \"br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel.setStatusSendMovEquipProprio(br.com.usinasantafe.pcp.utils.StatusSend)\" because \"movEquipProprioRoomModel\" is null",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Sent - Check return true if setSent execute correctly`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setSent(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            "TESTE OBSERV",
            movEquipProprioRoomModelAfter.observMovEquipProprio
        )
        assertEquals(
            StatusSend.SENT,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Check return failure in get if not have mov with id researched`() = runTest {
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        val exception = try {
            datasource.getById(1)
            null
        } catch (exception: Exception){
            exception
        }
        assertEquals(
            null,
            exception
        )
    }

    @Test
    fun `Check return roomModel if get execute correctly`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.getById(1)
        assertEquals(
            true,
            result.isSuccess
        )
        val roomModel = result.getOrNull()!!
        assertEquals(
            "TESTE OBSERV",
            roomModel.observMovEquipProprio
        )
    }

    @Test
    fun `Check return true if setIdEquip execute correctly`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SENDING
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setIdEquip(10, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            10,
            movEquipProprioRoomModelAfter.idEquipMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Check return true if setMatricColab execute correctly`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SENDING
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setMatricColab(18017, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            18017,
            movEquipProprioRoomModelAfter.matricColabMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Check return true if setDestino execute correctly`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SENDING
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setDestino("TESTE ALTERAR DESTINO", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            "TESTE ALTERAR DESTINO",
            movEquipProprioRoomModelAfter.destinoMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Check return true if setNotaFiscal execute correctly`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SENDING
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setNotaFiscal(123456, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            123456,
            movEquipProprioRoomModelAfter.notaFiscalMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Check return true if setNotaFiscal execute correctly and value is null`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SENDING
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setNotaFiscal(null, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            null,
            movEquipProprioRoomModelAfter.notaFiscalMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Check return true if setObserv execute correctly`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SENDING
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setObserv("TESTE ALTERAR OBSERV", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            "TESTE ALTERAR OBSERV",
            movEquipProprioRoomModelAfter.observMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Check return true if setObserv execute correctly and value is null`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SENDING
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setObserv(null, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            null,
            movEquipProprioRoomModelAfter.observMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Send - Check return failure if not have mov`() = runTest {
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        val result = datasource.setSend(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipProprioRoomDatasource.setSend",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException: Cannot invoke \"br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel.setStatusSendMovEquipProprio(br.com.usinasantafe.pcp.utils.StatusSend)\" because \"movEquipProprioRoomModel\" is null",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Send - Check return true if setSend execute correctly`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
        val result = datasource.setSend(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipProprioDao.getById(1)
        assertEquals(
            "TESTE OBSERV",
            movEquipProprioRoomModelAfter.observMovEquipProprio
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipProprio
        )
    }

    @Test
    fun `Check data returned in listSent`() =
        runTest {
            val roomModel1 = MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SENT
            )
            val roomModel2 = MovEquipProprioRoomModel(
                idMovEquipProprio = 2,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SENT
            )
            val roomModel3 = MovEquipProprioRoomModel(
                idMovEquipProprio = 3,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            movEquipProprioDao.insert(roomModel1)
            movEquipProprioDao.insert(roomModel2)
            movEquipProprioDao.insert(roomModel3)
            val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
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
                list[0].idMovEquipProprio
            )
            assertEquals(
                2,
                list[1].idMovEquipProprio
            )
        }

    @Test
    fun `Check data returned in delete`() =
        runTest {
            val roomModel1 = MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SENT
            )
            val roomModel2 = MovEquipProprioRoomModel(
                idMovEquipProprio = 2,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SENT
            )
            movEquipProprioDao.insert(roomModel1)
            movEquipProprioDao.insert(roomModel2)
            val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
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
                list[0].idMovEquipProprio
            )
        }

    @Test
    fun `Check return true if have mov open`() = runTest {
        val movEquipProprioRoomModel = MovEquipProprioRoomModel(
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.SEND
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(movEquipProprioRoomModel)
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
    fun `Check return false if not have mov open`() = runTest {
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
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
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)

        val result = datasource.listFoto(1)

        assertEquals(true, result.isFailure)
    }

    @Test
    fun `ListFoto - returns photos stored for movement`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        val model = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.STARTED,
            fotoList = fotos
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(model)

        val result = datasource.listFoto(1)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `AddFoto - adds photo to movement`() = runTest {
        val model = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.STARTED,
            fotoList = emptyList()
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(model)

        val result = datasource.addFoto("foto-1", 1)

        assertEquals(true, result.isSuccess)
        assertEquals(listOf("foto-1"), datasource.listFoto(1).getOrThrow())
    }

    @Test
    fun `RemoveFoto - removes photo from movement`() = runTest {
        val model = MovEquipProprioRoomModel(
            idMovEquipProprio = 1,
            matricVigiaMovEquipProprio = 19759,
            idLocalMovEquipProprio = 1,
            tipoMovEquipProprio = TypeMovEquip.INPUT,
            dthrMovEquipProprio = 1723213270250,
            idEquipMovEquipProprio = 1,
            matricColabMovEquipProprio = 19759,
            destinoMovEquipProprio = "TESTE DESTINO",
            notaFiscalMovEquipProprio = 123456789,
            observMovEquipProprio = "TESTE OBSERV",
            statusMovEquipProprio = StatusData.OPEN,
            statusSendMovEquipProprio = StatusSend.STARTED,
            fotoList = listOf("foto-1", "foto-2")
        )
        val datasource = IMovEquipProprioRoomDatasource(movEquipProprioDao)
        datasource.save(model)

        val result = datasource.removeFoto("foto-1", 1)

        assertEquals(true, result.isSuccess)
        assertEquals(listOf("foto-2"), datasource.listFoto(1).getOrThrow())
    }

}