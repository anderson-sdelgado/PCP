package br.com.usinasantafe.pcp.external.room.datasource.stable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.stable.LocalTrabDao
import br.com.usinasantafe.pcp.infra.models.room.stable.LocalTrabRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
class ILocalTrabRoomDatasourceTest {

    private lateinit var localTrabDao: LocalTrabDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java
        ).allowMainThreadQueries().build()
        localTrabDao = db.localTrabDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check failure addAll if have row repeated`() =
        runTest {
            val qtdBefore = localTrabDao.listAll().size
            assertEquals(
                0,
                qtdBefore
            )
            val datasource = ILocalTrabRoomDatasource(localTrabDao)
            val result = datasource.addAll(
                listOf(
                    LocalTrabRoomModel(
                        idLocalTrab = 1,
                        descrLocalTrab = "TI"
                    ),
                    LocalTrabRoomModel(
                        idLocalTrab = 1,
                        descrLocalTrab = "TI"
                    )
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ILocalTrabRoomDatasource.addAll",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "android.database.sqlite.SQLiteConstraintException: Cannot execute for last inserted row ID",
                result.exceptionOrNull()!!.cause.toString()
            )
            val qtdAfter = localTrabDao.listAll().size
            assertEquals(
                0,
                qtdAfter
            )
        }

    @Test
    fun `Check success addAll if have row is correct`() =
        runTest {
            val qtdBefore = localTrabDao.listAll().size
            assertEquals(
                0,
                qtdBefore
            )
            val datasource = ILocalTrabRoomDatasource(localTrabDao)
            val result = datasource.addAll(
                listOf(
                    LocalTrabRoomModel(
                        idLocalTrab = 1,
                        descrLocalTrab = "TI"
                    ),
                    LocalTrabRoomModel(
                        idLocalTrab = 2,
                        descrLocalTrab = "CONTABILIDADE"
                    )
                )
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val qtdAfter = localTrabDao.listAll().size
            assertEquals(
                2,
                qtdAfter
            )
        }

    @Test
    fun `Check execution correct deleteAll`() =
        runTest {
            localTrabDao.insertAll(
                listOf(
                    LocalTrabRoomModel(
                        idLocalTrab = 1,
                        descrLocalTrab = "TI"
                    )
                )
            )
            val qtdBefore = localTrabDao.listAll().size
            assertEquals(
                1,
                qtdBefore
            )
            val datasource = ILocalTrabRoomDatasource(localTrabDao)
            val result = datasource.deleteAll()
            assertEquals(
                true,
                result.isSuccess
            )
            val qtdAfter = localTrabDao.listAll().size
            assertEquals(
                0,
                qtdAfter
            )
        }

    @Test
    fun `Check execution correct getDescr`() =
        runTest {
            localTrabDao.insertAll(
                listOf(
                    LocalTrabRoomModel(
                        idLocalTrab = 1,
                        descrLocalTrab = "TI"
                    )
                )
            )
            val datasource = ILocalTrabRoomDatasource(localTrabDao)
            val result = datasource.getDescrById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "TI",
                result.getOrNull()!!
            )
        }

}