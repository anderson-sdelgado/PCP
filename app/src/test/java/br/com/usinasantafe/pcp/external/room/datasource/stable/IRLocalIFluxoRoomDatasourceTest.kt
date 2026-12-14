package br.com.usinasantafe.pcp.external.room.datasource.stable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.stable.RLocalFluxoDao
import br.com.usinasantafe.pcp.infra.models.room.stable.RLocalFluxoRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IRLocalIFluxoRoomDatasourceTest {

    private lateinit var rLocalFluxoDao: RLocalFluxoDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java).allowMainThreadQueries().build()
        rLocalFluxoDao = db.rLocalFluxoDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `addAll - Check return failure if have row repeated`() =
        runTest {
            val datasource = IRLocalFluxoRoomDatasource(rLocalFluxoDao)
            val result = datasource.addAll(
                listOf(
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 1,
                        idFluxo = 1,
                        idLocal = 1
                    ),
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 1,
                        idFluxo = 1,
                        idLocal = 1
                    )
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IRLocalFluxoRoomDatasource.addAll",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "android.database.sqlite.SQLiteConstraintException: Cannot execute for last inserted row ID",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `addAll - Check return true and check data inserted`() =
        runTest {
            val datasource = IRLocalFluxoRoomDatasource(rLocalFluxoDao)
            val result = datasource.addAll(
                listOf(
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 1,
                        idFluxo = 1,
                        idLocal = 1
                    ),
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 2,
                        idFluxo = 2,
                        idLocal = 1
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
            val list = rLocalFluxoDao.listAll()
            assertEquals(
                2,
                list.size
            )
            val roomModel = list[1]
            assertEquals(
                2,
                roomModel.idFluxo
            )
            assertEquals(
                2,
                roomModel.idFluxo
            )
        }

    @Test
    fun `deleteAll - Check return true and check data inserted`() =
        runTest {
            val datasource = IRLocalFluxoRoomDatasource(rLocalFluxoDao)
            val resultAdd = datasource.addAll(
                listOf(
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 1,
                        idFluxo = 1,
                        idLocal = 1
                    ),
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 2,
                        idFluxo = 2,
                        idLocal = 1
                    )
                )
            )
            assertEquals(
                true,
                resultAdd.isSuccess
            )
            val listBefore = rLocalFluxoDao.listAll()
            assertEquals(
                2,
                listBefore.size
            )
            val resultDelete = datasource.deleteAll()
            assertEquals(
                true,
                resultDelete.isSuccess
            )
            val listAfter = rLocalFluxoDao.listAll()
            assertEquals(
                0,
                listAfter.size
            )
        }

    @Test
    fun `list - Check return true and check data inserted`() =
        runTest {
            val datasource = IRLocalFluxoRoomDatasource(rLocalFluxoDao)
            val resultAdd = datasource.addAll(
                listOf(
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 1,
                        idFluxo = 1,
                        idLocal = 1
                    ),
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 2,
                        idFluxo = 2,
                        idLocal = 1
                    )
                )
            )
            assertEquals(
                true,
                resultAdd.isSuccess
            )
            val result = datasource.list(1)
            val list = result.getOrNull()!!
            assertEquals(
                2,
                list.size
            )
            val roomModel = list[1]
            assertEquals(
                2,
                roomModel.idFluxo
            )
            assertEquals(
                1,
                roomModel.idLocal
            )
        }
}