package br.com.usinasantafe.pcp.external.room.datasource.variable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipProprioPassagDao
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioPassagRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipProprioPassagRoomDatasourceTest {

    private lateinit var movEquipProprioPassagDao: MovEquipProprioPassagDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java).allowMainThreadQueries().build()
        movEquipProprioPassagDao = db.movEquipProprioPassagDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check success addAll if have row is correct`() = runTest {
        val datasource = IMovEquipProprioPassagRoomDatasource(movEquipProprioPassagDao)
        val result = datasource.addAll(
            listOf(
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 19759
                ),
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 19035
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
    fun `Check success list if have MovEquipProprioPassagRoomModel list`() = runTest {
        val datasource = IMovEquipProprioPassagRoomDatasource(movEquipProprioPassagDao)
        datasource.addAll(
            listOf(
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 19759
                ),
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 19035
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
        val model = result.getOrNull()!![1]
        assertEquals(
            2,
            model.idMovEquipProprioPassag
        )
        assertEquals(
            19035,
            model.matricColab
        )
    }

    @Test
    fun  `Check success add if have row is correct`() = runTest {
        val datasource = IMovEquipProprioPassagRoomDatasource(movEquipProprioPassagDao)
        val result = datasource.add(19759, 1)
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
            model.idMovEquipProprioPassag
        )
        assertEquals(
            19759,
            model.matricColab
        )
    }

    @Test
    fun `Check success delete if process execute successfully`() = runTest {
        val datasource = IMovEquipProprioPassagRoomDatasource(movEquipProprioPassagDao)
        datasource.addAll(
            listOf(
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 19759
                ),
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 19035
                ),
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 1807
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
        val modelBefore = result.getOrNull()!![1]
        assertEquals(
            2,
            modelBefore.idMovEquipProprioPassag
        )
        assertEquals(
            19035,
            modelBefore.matricColab
        )
        val resultDelete = datasource.delete(19035, 1)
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
            modelAfter.idMovEquipProprioPassag
        )
        assertEquals(
            1807,
            modelAfter.matricColab
        )
    }

    @Test
    fun `Check success delete Mov all if process execute successfully`() = runTest {
        val datasource = IMovEquipProprioPassagRoomDatasource(movEquipProprioPassagDao)
        datasource.addAll(
            listOf(
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 19759
                ),
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 19035
                ),
                MovEquipProprioPassagRoomModel(
                    idMovEquipProprio = 1,
                    matricColab = 1807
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