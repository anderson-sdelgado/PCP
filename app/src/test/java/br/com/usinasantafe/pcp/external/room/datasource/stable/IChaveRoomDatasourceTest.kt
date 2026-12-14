package br.com.usinasantafe.pcp.external.room.datasource.stable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.stable.ChaveDao
import br.com.usinasantafe.pcp.infra.models.room.stable.ChaveRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
class IChaveRoomDatasourceTest {

    private lateinit var chaveDao: ChaveDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java
        ).allowMainThreadQueries().build()
        chaveDao = db.chaveDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check failure addAll if have row repeated`() =
        runTest {
            val qtdBefore = chaveDao.listAll().size
            assertEquals(
                0,
                qtdBefore
            )
            val datasource = IChaveRoomDatasource(chaveDao)
            val result = datasource.addAll(
                listOf(
                    ChaveRoomModel(
                        idChave = 1,
                        descrChave = "01 - TI",
                        idLocalTrab = 1
                    ),
                    ChaveRoomModel(
                        idChave = 1,
                        descrChave = "01 - TI",
                        idLocalTrab = 1
                    )
                )
            )
            Assert.assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IChaveRoomDatasource.addAll",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "android.database.sqlite.SQLiteConstraintException: Cannot execute for last inserted row ID",
                result.exceptionOrNull()!!.cause.toString()
            )
            val qtdAfter = chaveDao.listAll().size
            assertEquals(
                0,
                qtdAfter
            )
        }

    @Test
    fun `Check success addAll if have row is correct`() =
        runTest {
            val qtdBefore = chaveDao.listAll().size
            assertEquals(
                0,
                qtdBefore
            )
            val datasource = IChaveRoomDatasource(chaveDao)
            val result = datasource.addAll(
                listOf(
                    ChaveRoomModel(
                        idChave = 1,
                        descrChave = "01 - TI",
                        idLocalTrab = 1
                    ),
                    ChaveRoomModel(
                        idChave = 2,
                        descrChave = "02 - SERVIDOR",
                        idLocalTrab = 1
                    ),
                )
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val qtdAfter = chaveDao.listAll().size
            assertEquals(
                2,
                qtdAfter
            )
        }

    @Test
    fun `Check execution correct deleteAll`() =
        runTest {
            chaveDao.insertAll(
                listOf(
                    ChaveRoomModel(
                        idChave = 1,
                        descrChave = "01 - TI",
                        idLocalTrab = 1
                    )
                )
            )
            val qtdBefore = chaveDao.listAll().size
            assertEquals(
                1,
                qtdBefore
            )
            val datasource = IChaveRoomDatasource(chaveDao)
            val result = datasource.deleteAll()
            assertEquals(
                true,
                result.isSuccess
            )
            val qtdAfter = chaveDao.listAll().size
            assertEquals(
                0,
                qtdAfter
            )
        }

    @Test
    fun `Check execution correct get`() =
        runTest {
            chaveDao.insertAll(
                listOf(
                    ChaveRoomModel(
                        idChave = 1,
                        descrChave = "01 - TI",
                        idLocalTrab = 1
                    ),
                    ChaveRoomModel(
                        idChave = 2,
                        descrChave = "02 - SERVIDOR",
                        idLocalTrab = 1
                    )
                )
            )
            val datasource = IChaveRoomDatasource(chaveDao)
            val result = datasource.get(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val entity = result.getOrNull()!!
            assertEquals(
                1,
                entity.idChave
            )
            assertEquals(
                "01 - TI",
                entity.descrChave
            )
        }

    @Test
    fun `Check execution correct listAll`() =
        runTest {
            chaveDao.insertAll(
                listOf(
                    ChaveRoomModel(
                        idChave = 1,
                        descrChave = "01 - TI",
                        idLocalTrab = 1
                    ),
                    ChaveRoomModel(
                        idChave = 2,
                        descrChave = "02 - SERVIDOR",
                        idLocalTrab = 1
                    )
                )
            )
            val datasource = IChaveRoomDatasource(chaveDao)
            val result = datasource.listAll()
            assertEquals(
                true,
                result.isSuccess
            )
            val entityList = result.getOrNull()!!
            assertEquals(
                2,
                entityList.size
            )
            val entity = entityList[0]
            assertEquals(
                1,
                entity.idChave
            )
            assertEquals(
                "01 - TI",
                entity.descrChave
            )
        }
}