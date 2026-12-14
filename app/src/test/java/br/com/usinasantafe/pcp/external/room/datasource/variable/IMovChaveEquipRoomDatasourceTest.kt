package br.com.usinasantafe.pcp.external.room.datasource.variable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveEquipDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveEquipRoomModel
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.util.Date

@RunWith(RobolectricTestRunner::class)
class IMovChaveEquipRoomDatasourceTest{

    private lateinit var movChaveEquipDao: MovChaveEquipDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java
        ).allowMainThreadQueries().build()
        movChaveEquipDao = db.movChaveEquipDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `listInside - Check return failure if have error in MovChaveEquipDao listInside`() =
        runTest {
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val exception = try {
                datasource.listInside()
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
    fun `listRemove - Check return correct if function execute successfully`() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 2,
                    idEquipMovChaveEquip = 2,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.OUTSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.listInside()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            val modelRoom = list[0]
            assertEquals(
                1,
                modelRoom.idLocalMovChaveEquip
            )
        }

    @Test
    fun `save - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            val modelList = movChaveEquipDao.listByStatusForeigner(StatusForeigner.INSIDE)
            assertEquals(
                0,
                modelList.size
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.save(roomModel)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                1L,
                result.getOrNull()!!
            )
            val modelListAfter = movChaveEquipDao.listByStatusForeigner(StatusForeigner.INSIDE)
            assertEquals(
                1,
                modelListAfter.size
            )
        }

    @Test
    fun `get - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            movChaveEquipDao.insert(roomModel)
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.getById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val model = result.getOrNull()!!
            assertEquals(
                roomModel,
                model
            )
            assertEquals(
                1,
                model.idMovChaveEquip
            )
            assertEquals(
                1,
                model.idLocalMovChaveEquip
            )
        }

    @Test
    fun `setOutside - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            movChaveEquipDao.insert(roomModel)
            val listOpenBefore = movChaveEquipDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                1,
                listOpenBefore.size
            )
            assertEquals(
                1,
                listOpenBefore[0].idMovChaveEquip
            )
            assertEquals(
                StatusForeigner.INSIDE,
                listOpenBefore[0].statusForeignerMovChaveEquip
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.setOutside(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val model = movChaveEquipDao.getById(1)
            assertEquals(
                1,
                model.idMovChaveEquip
            )
            assertEquals(
                StatusForeigner.OUTSIDE,
                model.statusForeignerMovChaveEquip
            )
            val listOpenAfter = movChaveEquipDao.listByStatusData(StatusData.OPEN)
            assertEquals(
                1,
                listOpenAfter.size
            )
            assertEquals(
                1,
                listOpenAfter[0].idMovChaveEquip
            )
            assertEquals(
                StatusForeigner.OUTSIDE,
                listOpenAfter[0].statusForeignerMovChaveEquip
            )
        }

    @Test
    fun `listOpen - Check return correct if function execute successfully`() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.CLOSE,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.listOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            val modelRoom = list[0]
            assertEquals(
                1,
                modelRoom.idLocalMovChaveEquip
            )
        }

    @Test
    fun `setClose - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            movChaveEquipDao.insert(roomModel)
            val modelBefore = movChaveEquipDao.getById(1)
            assertEquals(
                1,
                modelBefore.idMovChaveEquip
            )
            assertEquals(
                StatusForeigner.INSIDE,
                modelBefore.statusForeignerMovChaveEquip
            )
            assertEquals(
                StatusData.OPEN,
                modelBefore.statusMovChaveEquip
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.setClose(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val modelAfter = movChaveEquipDao.getById(1)
            assertEquals(
                1,
                modelAfter.idMovChaveEquip
            )
            assertEquals(
                StatusForeigner.INSIDE,
                modelAfter.statusForeignerMovChaveEquip
            )
            assertEquals(
                StatusData.CLOSE,
                modelAfter.statusMovChaveEquip
            )
        }

    @Test
    fun `setIdEquip - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            movChaveEquipDao.insert(roomModel)
            val modelBefore = movChaveEquipDao.getById(1)
            assertEquals(
                1,
                modelBefore.idEquipMovChaveEquip
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.setIdEquip(2, 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val modelAfter = movChaveEquipDao.getById(1)
            assertEquals(
                2,
                modelAfter.idEquipMovChaveEquip
            )
        }

    @Test
    fun `setMatricColab - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            movChaveEquipDao.insert(roomModel)
            val modelBefore = movChaveEquipDao.getById(1)
            assertEquals(
                19035,
                modelBefore.matricColabMovChaveEquip
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.setMatricColab(18017, 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val modelAfter = movChaveEquipDao.getById(1)
            assertEquals(
                18017,
                modelAfter.matricColabMovChaveEquip
            )
        }

    @Test
    fun `setObserv - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            movChaveEquipDao.insert(roomModel)
            val modelBefore = movChaveEquipDao.getById(1)
            assertEquals(
                "OBSERV",
                modelBefore.observMovChaveEquip
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.setObserv("OBSERV ALTERADO", 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val modelAfter = movChaveEquipDao.getById(1)
            assertEquals(
                "OBSERV ALTERADO",
                modelAfter.observMovChaveEquip
            )
        }

    @Test
    fun `checkSend - Check return false if not have mov to send`() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SENT,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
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
    fun `checkSend - Check return true if have mov to send`() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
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
    fun `listSend - Check return empty list if not have mov to send`() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SENT,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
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
    fun `listSend - Check return list if have mov to send`() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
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
            val modelRoom = list[0]
            assertEquals(
                1,
                modelRoom.idMovChaveEquip
            )
        }

    @Test
    fun `setSent - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                matricVigiaMovChaveEquip = 19759,
                idLocalMovChaveEquip = 1,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19035,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            movChaveEquipDao.insert(roomModel)
            val modelBefore = movChaveEquipDao.getById(1)
            assertEquals(
                StatusSend.SEND,
                modelBefore.statusSendMovChaveEquip
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
            val result = datasource.setSent(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val modelAfter = movChaveEquipDao.getById(1)
            assertEquals(
                StatusSend.SENT,
                modelAfter.statusSendMovChaveEquip
            )
        }

    @Test
    fun `checkOpen - Check return false if not have mov`() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                            statusMovChaveEquip = StatusData.CLOSE,
                    statusSendMovChaveEquip = StatusSend.SENT,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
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
    fun `checkOpen - Check return true if have mov`() =
        runTest {
            movChaveEquipDao.insert(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    matricVigiaMovChaveEquip = 19759,
                    idLocalMovChaveEquip = 1,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19035,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val datasource = IMovChaveEquipRoomDatasource(movChaveEquipDao)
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

}