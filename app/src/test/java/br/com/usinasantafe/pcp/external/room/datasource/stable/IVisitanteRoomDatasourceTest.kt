package br.com.usinasantafe.pcp.external.room.datasource.stable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.stable.VisitanteDao
import br.com.usinasantafe.pcp.infra.models.room.stable.VisitanteRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IVisitanteRoomDatasourceTest {

    private lateinit var visitanteDao: VisitanteDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java).allowMainThreadQueries().build()
        visitanteDao = db.visitanteDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check execution correct deleteAll`() = runTest {
        val datasource = IVisitanteRoomDatasource(visitanteDao)
        val result = datasource.deleteAll()
        assertEquals(
            true,
            result.isSuccess
        )
    }

    @Test
    fun `Check failure addAll if have row repeated`() = runTest {
        val datasource = IVisitanteRoomDatasource(visitanteDao)
        val result = datasource.addAll(
            listOf(
                VisitanteRoomModel(
                    idVisitante = 1,
                    cpfVisitante = "123.456.789-00",
                    nomeVisitante = "Visitante",
                    empresaVisitante = "Empresa Visitante"
                ),
                VisitanteRoomModel(
                    idVisitante = 1,
                    cpfVisitante = "123.456.789-00",
                    nomeVisitante = "Visitante",
                    empresaVisitante = "Empresa Visitante"
                )
            )
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IVisitanteRoomDatasource.addAll",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "android.database.sqlite.SQLiteConstraintException: Cannot execute for last inserted row ID",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check success addAll if have row is correct`() = runTest {
        val datasource = IVisitanteRoomDatasource(visitanteDao)
        val result = datasource.addAll(
            listOf(
                VisitanteRoomModel(
                    idVisitante = 1,
                    cpfVisitante = "123.456.789-00",
                    nomeVisitante = "Visitante",
                    empresaVisitante = "Empresa Visitante"
                ),
                VisitanteRoomModel(
                    idVisitante = 2,
                    cpfVisitante = "123.456.789-99",
                    nomeVisitante = "Visitante 2",
                    empresaVisitante = "Empresa Visitante 2"
                )
            )
        )
        assertEquals(
            true,
            result.isSuccess
        )
    }

    @Test
    fun `Check return false if not exist Cpf researched`() = runTest {
        val datasource = IVisitanteRoomDatasource(visitanteDao)
        val result = datasource.checkCpf("123.456.789-00")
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
    fun `Check return true if exist Cpf researched`() = runTest {
        val datasource = IVisitanteRoomDatasource(visitanteDao)
        datasource.addAll(
            listOf(
                VisitanteRoomModel(
                    idVisitante = 1,
                    cpfVisitante = "123.456.789-00",
                    nomeVisitante = "Visitante",
                    empresaVisitante = "Empresa Visitante"
                ),
                VisitanteRoomModel(
                    idVisitante = 2,
                    cpfVisitante = "123.456.789-99",
                    nomeVisitante = "Visitante 2",
                    empresaVisitante = "Empresa Visitante 2"
                )
            )
        )
        val result = datasource.checkCpf("123.456.789-00")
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
    fun `Check return roomModel if have data researched in get id`() = runTest {
        val datasource = IVisitanteRoomDatasource(visitanteDao)
        datasource.addAll(
            listOf(
                VisitanteRoomModel(
                    idVisitante = 1,
                    cpfVisitante = "123.456.789-00",
                    nomeVisitante = "Visitante",
                    empresaVisitante = "Empresa Visitante"
                ),
                VisitanteRoomModel(
                    idVisitante = 2,
                    cpfVisitante = "123.456.789-99",
                    nomeVisitante = "Visitante 2",
                    empresaVisitante = "Empresa Visitante 2"
                )
            )
        )
        val result = datasource.getByCpf("123.456.789-00")
        assertEquals(
            true,
            result.isSuccess
        )
        val roomModel = result.getOrNull()!!
        assertEquals(
            1,
            roomModel.idVisitante
        )
        assertEquals(
            "Empresa Visitante",
            roomModel.empresaVisitante
        )
    }

    @Test
    fun `Check return roomModel if have data researched in get cpf`() = runTest {
        val datasource = IVisitanteRoomDatasource(visitanteDao)
        datasource.addAll(
            listOf(
                VisitanteRoomModel(
                    idVisitante = 1,
                    cpfVisitante = "123.456.789-00",
                    nomeVisitante = "Visitante",
                    empresaVisitante = "Empresa Visitante"
                ),
                VisitanteRoomModel(
                    idVisitante = 2,
                    cpfVisitante = "123.456.789-99",
                    nomeVisitante = "Visitante 2",
                    empresaVisitante = "Empresa Visitante 2"
                )
            )
        )
        val result = datasource.getByCpf("123.456.789-99")
        assertEquals(
            true,
            result.isSuccess
        )
        val roomModel = result.getOrNull()!!
        assertEquals(
            2,
            roomModel.idVisitante
        )
        assertEquals(
            "Empresa Visitante 2",
            roomModel.empresaVisitante
        )
    }
}