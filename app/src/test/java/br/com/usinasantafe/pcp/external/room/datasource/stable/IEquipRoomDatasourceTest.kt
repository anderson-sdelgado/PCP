package br.com.usinasantafe.pcp.external.room.datasource.stable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.stable.EquipDao
import br.com.usinasantafe.pcp.infra.models.room.stable.EquipRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IEquipRoomDatasourceTest {

    private lateinit var equipDao: EquipDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java).allowMainThreadQueries().build()
        equipDao = db.equipDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check execution correct deleteAll`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        val result = datasource.deleteAll()
        assertEquals(
            true,
            result.isSuccess
        )
    }

    @Test
    fun `Check failure addAll if have row repeated`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        val result = datasource.addAll(
            listOf(
                EquipRoomModel(
                    idEquip = 1,
                    nroEquip = 10,
                    descrEquip = "teste"
                ),
                EquipRoomModel(
                    idEquip = 1,
                    nroEquip = 10,
                    descrEquip = "teste"
                )
            )
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IEquipRoomDatasource.addAll",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "android.database.sqlite.SQLiteConstraintException: Cannot execute for last inserted row ID",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check success addAll if have row is correct`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        val result = datasource.addAll(
            listOf(
                EquipRoomModel(
                    idEquip = 1,
                    nroEquip = 10,
                    descrEquip = "teste"
                ),
                EquipRoomModel(
                    idEquip = 2,
                    nroEquip = 20,
                    descrEquip = "teste"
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
    fun `Check return false if not exist Equip`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        val result = datasource.hasNro(100)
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
    fun `Check return true if exist Equip`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        datasource.addAll(
            listOf(
                EquipRoomModel(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
                ),
            )
        )
        val result = datasource.hasNro(100)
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
    fun `Check return failure getNro if not have data researched`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        val exception = try {
            datasource.getNroById(1)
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
    fun `Check return getNro if have data researched`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        datasource.addAll(
            listOf(
                EquipRoomModel(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
                ),
            )
        )
        val result = datasource.getNroById(10)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            100,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return failure getId if not have data researched`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        val exception = try {
            datasource.getIdByNro(10)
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
    fun `Check return getId if have data researched`() = runTest {
        val datasource = IEquipRoomDatasource(equipDao)
        datasource.addAll(
            listOf(
                EquipRoomModel(
                    idEquip = 10,
                    nroEquip = 100,
                    descrEquip = "teste"
                ),
            )
        )
        val result = datasource.getIdByNro(100)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            10,
            result.getOrNull()!!
        )
    }

}