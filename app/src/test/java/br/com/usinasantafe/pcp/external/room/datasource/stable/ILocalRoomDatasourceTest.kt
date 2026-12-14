package br.com.usinasantafe.pcp.external.room.datasource.stable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.stable.LocalDao
import br.com.usinasantafe.pcp.infra.models.room.stable.LocalRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ILocalRoomDatasourceTest {

    private lateinit var localDao: LocalDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java
        ).allowMainThreadQueries().build()
        localDao = db.localDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check execution correct deleteAll`() = runTest {
        val datasource = ILocalRoomDatasource(localDao)
        val result = datasource.deleteAll()
        assertEquals(
            true,
            result.isSuccess
        )
    }

    @Test
    fun `Check failure addAll if have row repeated`() = runTest {
        val datasource = ILocalRoomDatasource(localDao)
        val result = datasource.addAll(
            listOf(
                LocalRoomModel(
                    idLocal = 1,
                    descrLocal = "USINA"
                ),
                LocalRoomModel(
                    idLocal = 1,
                    descrLocal = "USINA"
                )
            )
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ILocalRoomDatasource.addAll",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "android.database.sqlite.SQLiteConstraintException: Cannot execute for last inserted row ID",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check success addAll if have row is correct`() = runTest {
        val datasource = ILocalRoomDatasource(localDao)
        val result = datasource.addAll(
            listOf(
                LocalRoomModel(
                    idLocal = 1,
                    descrLocal = "USINA"
                ),
                LocalRoomModel(
                    idLocal = 2,
                    descrLocal = "MOTO"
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
    fun `Check success getAll if have table is empty`() = runTest {
        val localRooms = listOf(
            LocalRoomModel(
                idLocal = 1,
                descrLocal = "USINA"
            ),
            LocalRoomModel(
                idLocal = 2,
                descrLocal = "MOTO"
            ),
        )
        val datasource = ILocalRoomDatasource(localDao)
        datasource.addAll(
            localRooms
        )
        val result = datasource.listAll()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            localRooms,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return nomeColab if getNome is success`() = runTest {
        val datasource = ILocalRoomDatasource(localDao)
        datasource.addAll(
            listOf(
                LocalRoomModel(
                    idLocal = 1,
                    descrLocal = "USINA"
                ),
            )
        )
        val result = datasource.getDescrById(1)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "USINA",
            result.getOrNull()!!
        )
    }
}