package br.com.usinasantafe.pcp.external.room.datasource.stable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.stable.FluxoDao
import br.com.usinasantafe.pcp.infra.models.room.stable.FluxoRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IFluxoRoomDatasourceTest {

    private lateinit var fluxoDao: FluxoDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java).allowMainThreadQueries().build()
        fluxoDao = db.fluxoDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `AddAll - Check return failure if have row repeated`() =
        runTest {
            val datasource = IFluxoRoomDatasource(fluxoDao)
            val result = datasource.addAll(
                listOf(
                    FluxoRoomModel(
                        idFluxo = 1,
                        descrFluxo = "Mov. Equip. Próprio"
                    ),

                    FluxoRoomModel(
                        idFluxo = 1,
                        descrFluxo = "Mov. Equip. Próprio"
                    ),
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IFluxoRoomDatasource.addAll",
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
            val datasource = IFluxoRoomDatasource(fluxoDao)
            val result = datasource.addAll(
                listOf(
                    FluxoRoomModel(
                        idFluxo = 1,
                        descrFluxo = "Mov. Equip. Próprio"
                    ),

                    FluxoRoomModel(
                        idFluxo = 2,
                        descrFluxo = "Mov. Equip. Visitante/Terceiro"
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
            val list = fluxoDao.listAll()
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
                "Mov. Equip. Visitante/Terceiro",
                roomModel.descrFluxo
            )
        }

    @Test
    fun `deleteAll - Check return true and check data deleted`() =
        runTest {
            val datasource = IFluxoRoomDatasource(fluxoDao)
            val resultAdd = datasource.addAll(
                listOf(
                    FluxoRoomModel(
                        idFluxo = 1,
                        descrFluxo = "Mov. Equip. Próprio"
                    ),

                    FluxoRoomModel(
                        idFluxo = 2,
                        descrFluxo = "Mov. Equip. Visitante/Terceiro"
                    ),
                )
            )
            assertEquals(
                true,
                resultAdd.isSuccess
            )
            val listBefore = fluxoDao.listAll()
            assertEquals(
                2,
                listBefore.size
            )
            val resultDelete = datasource.deleteAll()
            assertEquals(
                true,
                resultDelete.isSuccess
            )
            val listAfter = fluxoDao.listAll()
            assertEquals(
                0,
                listAfter.size
            )
        }

    @Test
    fun `get - Check return entity if FluxoRoomDatasourceImpl get execute successfully`() =
        runTest {
            val datasource = IFluxoRoomDatasource(fluxoDao)
            val resultAdd = datasource.addAll(
                listOf(
                    FluxoRoomModel(
                        idFluxo = 1,
                        descrFluxo = "Mov. Equip. Próprio"
                    ),

                    FluxoRoomModel(
                        idFluxo = 2,
                        descrFluxo = "Mov. Equip. Visitante/Terceiro"
                    ),
                )
            )
            assertEquals(
                true,
                resultAdd.isSuccess
            )
            val result = datasource.getById(1)
            val roomModel = result.getOrNull()!!
            assertEquals(
                1,
                roomModel.idFluxo
            )
            assertEquals(
                "Mov. Equip. Próprio",
                roomModel.descrFluxo
            )
        }

}