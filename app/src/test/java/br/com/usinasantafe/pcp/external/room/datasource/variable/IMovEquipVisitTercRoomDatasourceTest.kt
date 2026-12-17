package br.com.usinasantafe.pcp.external.room.datasource.variable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipVisitTercRoomDatasourceTest {

    private lateinit var movEquipVisitTercDao: MovEquipVisitTercDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java
        ).allowMainThreadQueries().build()
        movEquipVisitTercDao = db.movEquipVisitTercDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check exception if not have mov`() = runTest {
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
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
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        movEquipVisitTercDao.insert(
            movEquipVisitTercRoomModel
        )
        val result = datasource.listOpen()
        assertEquals(
            true,
            result.isSuccess
        )
        val model = result.getOrNull()!![0]
        assertEquals(
            "VEICULO TESTE",
            model.veiculoMovEquipVisitTerc
        )
    }

    @Test
    fun `Check alter status in mov open set`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        movEquipVisitTercDao.insert(
            movEquipVisitTercRoomModel
        )
        val roomModelBefore = movEquipVisitTercDao.getById(1)
        assertEquals(
            StatusData.OPEN,
            roomModelBefore.statusMovEquipVisitTerc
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
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            StatusData.CLOSE,
            roomModelAfter.statusMovEquipVisitTerc
        )
    }

    @Test
    fun `Check add movEquipVisitTerc`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        val resultSave = datasource.save(movEquipVisitTercRoomModel)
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
            movEquipVisitTercRoomModel.dthrMovEquipVisitTerc,
            model.dthrMovEquipVisitTerc
        )
        assertEquals(
            movEquipVisitTercRoomModel.placaMovEquipVisitTerc,
            model.placaMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return failure in get if not have mov with id researched`() = runTest {
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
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
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(movEquipVisitTercRoomModel)
        val result = datasource.getById(1)
        assertEquals(
            true,
            result.isSuccess
        )
        val roomModel = result.getOrNull()!!
        assertEquals(
            "OBSERV TESTE",
            roomModel.observMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return true if setDestino execute correctly`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(movEquipVisitTercRoomModel)
        val result = datasource.setDestino("TESTE ALTERAR DESTINO", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            "TESTE ALTERAR DESTINO",
            roomModelAfter.destinoMovEquipVisitTerc
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return true if setIdVisitTerc execute correctly`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(movEquipVisitTercRoomModel)
        val result = datasource.setIdVisitTerc(10, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            10,
            roomModelAfter.idVisitTercMovEquipVisitTerc
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return true if setObserv execute correctly`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(movEquipVisitTercRoomModel)
        val result = datasource.setObserv("OBSERV TESTE ALTERAR", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            "OBSERV TESTE ALTERAR",
            roomModelAfter.observMovEquipVisitTerc
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return true if setObserv execute correctly is null`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(movEquipVisitTercRoomModel)
        val result = datasource.setObserv(null, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            null,
            roomModelAfter.observMovEquipVisitTerc
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return true if setPlaca execute correctly`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(movEquipVisitTercRoomModel)
        val result = datasource.setPlaca("PLACA TESTE ALTERAR", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            "PLACA TESTE ALTERAR",
            roomModelAfter.placaMovEquipVisitTerc
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return true if setVeiculo execute correctly`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(movEquipVisitTercRoomModel)
        val result = datasource.setVeiculo("VEICULO TESTE ALTERAR", 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            "VEICULO TESTE ALTERAR",
            roomModelAfter.veiculoMovEquipVisitTerc
        )
        assertEquals(
            StatusSend.SEND,
            roomModelAfter.statusSendMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return true if setOutside execute correctly`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            idMovEquipVisitTerc = 1,
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(movEquipVisitTercRoomModel)
        val roomModelBefore = movEquipVisitTercDao.getById(1)
        assertEquals(
            StatusForeigner.INSIDE,
            roomModelBefore.statusMovEquipForeigVisitTerc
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
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            StatusForeigner.OUTSIDE,
            roomModelAfter.statusMovEquipForeigVisitTerc
        )
    }

    @Test
    fun `CheckSend - Check return true if have mov send`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
            datasource.save(movEquipVisitTercRoomModel)
            val result = datasource.checkSend()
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
            val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
            val result = datasource.checkSend()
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
        val roomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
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
            roomModel.dthrMovEquipVisitTerc,
            entity.dthrMovEquipVisitTerc
        )
        assertEquals(
            "DESTINO TESTE",
            entity.destinoMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return list empty if not have mov send`() = runTest {
        val roomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SENT,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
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
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        val result = datasource.setSent(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipVisitTercRoomDatasource.setSent",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException: Cannot invoke \"br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercRoomModel.setStatusSendMovEquipVisitTerc(br.com.usinasantafe.pcp.utils.StatusSend)\" because \"roomModel\" is null",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `setSent - Check return true if setSent execute correctly`() = runTest {
        val roomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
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
        val roomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            "OBSERV TESTE",
            roomModelAfter.observMovEquipVisitTerc
        )
        assertEquals(
            StatusSend.SENT,
            roomModelAfter.statusSendMovEquipVisitTerc
        )
    }

    @Test
    fun `setSend - Check return failure in setSend if not have mov`() = runTest {
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        val result = datasource.setSend(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipVisitTercRoomDatasource.setSend",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException: Cannot invoke \"br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercRoomModel.setStatusSendMovEquipVisitTerc(br.com.usinasantafe.pcp.utils.StatusSend)\" because \"roomModel\" is null",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `setSend - Check return true if setSend execute correctly`() = runTest {
        val roomModel = MovEquipVisitTercRoomModel(
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO TESTE",
            placaMovEquipVisitTerc = "PLACA TESTE",
            destinoMovEquipVisitTerc = "DESTINO TESTE",
            observMovEquipVisitTerc = "OBSERV TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SENT,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(roomModel)
        val result = datasource.setSend(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val movEquipProprioRoomModelAfter = movEquipVisitTercDao.getById(1)
        assertEquals(
            "OBSERV TESTE",
            movEquipProprioRoomModelAfter.observMovEquipVisitTerc
        )
        assertEquals(
            StatusSend.SEND,
            movEquipProprioRoomModelAfter.statusSendMovEquipVisitTerc
        )
    }

    @Test
    fun `Check data returned in listSent`() =
        runTest {
            val roomModel1 = MovEquipVisitTercRoomModel(
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SENT,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            val roomModel2 = MovEquipVisitTercRoomModel(
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SENT,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            val roomModel3 = MovEquipVisitTercRoomModel(
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            movEquipVisitTercDao.insert(roomModel1)
            movEquipVisitTercDao.insert(roomModel2)
            movEquipVisitTercDao.insert(roomModel3)
            val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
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
                list[0].idMovEquipVisitTerc
            )
            assertEquals(
                2,
                list[1].idMovEquipVisitTerc
            )
        }

    @Test
    fun `CheckOpen - Check return true if have mov open`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
            datasource.save(movEquipVisitTercRoomModel)
            val result = datasource.checkOpen()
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
            val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
            val result = datasource.checkOpen()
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
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)

        val result = datasource.listFoto(1)

        assertEquals(true, result.isFailure)
    }

    @Test
    fun `ListFoto - returns photos stored for movement`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        val model = MovEquipVisitTercRoomModel(
            idMovEquipVisitTerc = 1,
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO",
            placaMovEquipVisitTerc = "ABC1234",
            destinoMovEquipVisitTerc = "DESTINO",
            observMovEquipVisitTerc = "TESTE OBSERV",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.STARTED,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            fotoList = fotos
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(model)

        val result = datasource.listFoto(1)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `AddFoto - adds photo to movement`() = runTest {
        val model = MovEquipVisitTercRoomModel(
            idMovEquipVisitTerc = 1,
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO",
            placaMovEquipVisitTerc = "ABC1234",
            destinoMovEquipVisitTerc = "DESTINO",
            observMovEquipVisitTerc = "TESTE OBSERV",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.STARTED,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            fotoList = emptyList()
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(model)

        val result = datasource.addFoto("foto-1", 1)

        assertEquals(true, result.isSuccess)
        assertEquals(listOf("foto-1"), datasource.listFoto(1).getOrThrow())
    }

    @Test
    fun `RemoveFoto - removes photo from movement`() = runTest {
        val model = MovEquipVisitTercRoomModel(
            idMovEquipVisitTerc = 1,
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "VEICULO",
            placaMovEquipVisitTerc = "ABC1234",
            destinoMovEquipVisitTerc = "DESTINO",
            observMovEquipVisitTerc = "TESTE OBSERV",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.STARTED,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            fotoList = listOf("foto-1", "foto-2")
        )
        val datasource = IMovEquipVisitTercRoomDatasource(movEquipVisitTercDao)
        datasource.save(model)

        val result = datasource.removeFoto("foto-1", 1)

        assertEquals(true, result.isSuccess)
        assertEquals(listOf("foto-2"), datasource.listFoto(1).getOrThrow())
    }

}