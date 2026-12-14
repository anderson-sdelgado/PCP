package br.com.usinasantafe.pcp.external.room.datasource.variable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercPassagDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercPassagRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipVisitTercPassagRoomDatasourceTest {

    private lateinit var movEquipVisitTercPassagDao: MovEquipVisitTercPassagDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java).allowMainThreadQueries().build()
        movEquipVisitTercPassagDao = db.movEquipVisitTercPassagDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check success addAll if have row is correct`() = runTest {
        val datasource = IMovEquipVisitTercPassagRoomDatasource(movEquipVisitTercPassagDao)
        val result = datasource.addAll(
            listOf(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                ),
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                ),
            )
        )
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
    fun `Check success list if have MovEquipVisitTercPassagRoomModel list`() = runTest {
        val datasource = IMovEquipVisitTercPassagRoomDatasource(movEquipVisitTercPassagDao)
        datasource.addAll(
            listOf(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                ),
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                ),
            )
        )
        val result = datasource.list(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            2,
            result.getOrNull()!!.size
        )
        val model = result.getOrNull()!![1]
        assertEquals(
            2,
            model.idMovEquipVisitTercPassag
        )
        assertEquals(
            20,
            model.idVisitTerc
        )
    }

    @Test
    fun  `Check success add if have row is correct`() = runTest {
        val datasource = IMovEquipVisitTercPassagRoomDatasource(movEquipVisitTercPassagDao)
        val result = datasource.add(10, 1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val resultList = datasource.list(1)
        assertEquals(
            true,
            resultList.isSuccess
        )
        assertEquals(
            1,
            resultList.getOrNull()!!.size
        )
        val model = resultList.getOrNull()!![0]
        assertEquals(
            1,
            model.idMovEquipVisitTercPassag
        )
        assertEquals(
            10,
            model.idVisitTerc
        )
    }

    @Test
    fun `Check success delete if process execute successfully`() = runTest {
        val datasource = IMovEquipVisitTercPassagRoomDatasource(movEquipVisitTercPassagDao)
        datasource.addAll(
            listOf(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                ),
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                ),
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                ),
            )
        )
        val result = datasource.list(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            3,
            result.getOrNull()!!.size
        )
        val modelBefore = result.getOrNull()!![1]
        assertEquals(
            2,
            modelBefore.idMovEquipVisitTercPassag
        )
        assertEquals(
            20,
            modelBefore.idVisitTerc
        )
        val resultDelete = datasource.delete(20, 1)
        assertEquals(
            true,
            resultDelete.isSuccess
        )
        assertEquals(
            true,
            resultDelete.getOrNull()!!
        )
        val resultList = datasource.list(1)
        assertEquals(
            2,
            resultList.getOrNull()!!.size
        )
        val modelAfter = resultList.getOrNull()!![1]
        assertEquals(
            3,
            modelAfter.idMovEquipVisitTercPassag
        )
        assertEquals(
            30,
            modelAfter.idVisitTerc
        )
    }

    @Test
    fun `Check success delete Mov All if process execute successfully`() = runTest {
        val datasource = IMovEquipVisitTercPassagRoomDatasource(movEquipVisitTercPassagDao)
        datasource.addAll(
            listOf(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                ),
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                ),
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                ),
            )
        )
        val result = datasource.list(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            3,
            result.getOrNull()!!.size
        )
        val resultDelete = datasource.delete(1)
        assertEquals(
            true,
            resultDelete.isSuccess
        )
        assertEquals(
            true,
            resultDelete.getOrNull()!!
        )
        val resultList = datasource.list(1)
        assertEquals(
            0,
            resultList.getOrNull()!!.size
        )
    }
}