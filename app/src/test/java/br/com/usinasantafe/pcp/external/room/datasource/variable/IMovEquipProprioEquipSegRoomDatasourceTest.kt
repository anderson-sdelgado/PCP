package br.com.usinasantafe.pcp.external.room.datasource.variable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioEquipSegDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioEquipSegRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipProprioEquipSegRoomDatasourceTest {

    private lateinit var movEquipProprioEquipSegDao: MovEquipProprioEquipSegDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java
        ).allowMainThreadQueries().build()
        movEquipProprioEquipSegDao = db.movEquipProprioEquipSegDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check success addAll if have row is correct`() = runTest {
        val datasource = IMovEquipProprioEquipSegRoomDatasource(movEquipProprioEquipSegDao)
        val result = datasource.addAll(
            listOf(
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 1
                ),
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 2
                )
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
    fun `Check success list if have MovEquipProprioEquipSegRoomModel list`() = runTest {
        val datasource = IMovEquipProprioEquipSegRoomDatasource(movEquipProprioEquipSegDao)
        datasource.addAll(
            listOf(
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 1
                ),
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 2
                )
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
        assertEquals(
            2,
            result.getOrNull()!![1].idMovEquipProprioEquipSeg
        )
        assertEquals(
            2,
            result.getOrNull()!![1].idEquip
        )
    }

    @Test
    fun `Check success add if have row is correct`() = runTest {
        val datasource = IMovEquipProprioEquipSegRoomDatasource(movEquipProprioEquipSegDao)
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
        assertEquals(
            1,
            resultList.getOrNull()!![0].idMovEquipProprioEquipSeg
        )
        assertEquals(
            10,
            resultList.getOrNull()!![0].idEquip
        )
    }

    @Test
    fun `Check success delete if process execute successfully`() = runTest {
        val datasource = IMovEquipProprioEquipSegRoomDatasource(movEquipProprioEquipSegDao)
        datasource.addAll(
            listOf(
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 1
                ),
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 2
                ),
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 3
                )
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
        assertEquals(
            2,
            result.getOrNull()!![1].idMovEquipProprioEquipSeg
        )
        assertEquals(
            2,
            result.getOrNull()!![1].idEquip
        )
        val resultDelete = datasource.delete(2, 1)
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
        assertEquals(
            3,
            resultList.getOrNull()!![1].idMovEquipProprioEquipSeg
        )
        assertEquals(
            3,
            resultList.getOrNull()!![1].idEquip
        )
    }


    @Test
    fun `Check success delete MovAll if process execute successfully`() = runTest {
        val datasource = IMovEquipProprioEquipSegRoomDatasource(movEquipProprioEquipSegDao)
        datasource.addAll(
            listOf(
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 1
                ),
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 2
                ),
                MovEquipProprioEquipSegRoomModel(
                    idMovEquipProprio = 1,
                    idEquip = 3
                )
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