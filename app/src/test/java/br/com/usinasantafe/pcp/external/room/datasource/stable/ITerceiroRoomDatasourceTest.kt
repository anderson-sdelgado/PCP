package br.com.usinasantafe.pcp.external.room.datasource.stable

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.external.room.DatabaseRoom
import br.com.usinasantafe.pcp.external.room.dao.stable.TerceiroDao
import br.com.usinasantafe.pcp.infra.models.room.stable.TerceiroRoomModel
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ITerceiroRoomDatasourceTest {

    private lateinit var terceiroDao: TerceiroDao
    private lateinit var db: DatabaseRoom

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context, DatabaseRoom::class.java).allowMainThreadQueries().build()
        terceiroDao = db.terceiroDao()
    }

    @After
    fun after() {
        db.close()
    }

    @Test
    fun `Check execution correct deleteAll`() = runTest {
        val datasource = ITerceiroRoomDatasource(terceiroDao)
        val result = datasource.deleteAll()
        assertEquals(
            true,
            result.isSuccess
        )
    }

    @Test
    fun `Check failure addAll if have row repeated`() = runTest {
        val datasource = ITerceiroRoomDatasource(terceiroDao)
        val result = datasource.addAll(
            listOf(
                TerceiroRoomModel(
                    idTerceiro = 1,
                    idBDTerceiro = 1,
                    cpfTerceiro = "123.456.789-00",
                    nomeTerceiro = "Terceiro",
                    empresaTerceiro = "Empresa Terceiro"
                ),
                TerceiroRoomModel(
                    idTerceiro = 1,
                    idBDTerceiro = 1,
                    cpfTerceiro = "123.456.789-00",
                    nomeTerceiro = "Terceiro",
                    empresaTerceiro = "Empresa Terceiro"
                )
            )
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ITerceiroRoomDatasource.addAll",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "android.database.sqlite.SQLiteConstraintException: Cannot execute for last inserted row ID",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check success addAll if have row is correct`() = runTest {
        val datasource = ITerceiroRoomDatasource(terceiroDao)
        val result = datasource.addAll(
            listOf(
                TerceiroRoomModel(
                    idTerceiro = 1,
                    idBDTerceiro = 1,
                    cpfTerceiro = "123.456.789-00",
                    nomeTerceiro = "Terceiro",
                    empresaTerceiro = "Empresa Terceiro"
                ),
                TerceiroRoomModel(
                    idTerceiro = 2,
                    idBDTerceiro = 2,
                    cpfTerceiro = "123.456.789-99",
                    nomeTerceiro = "Terceiro 2",
                    empresaTerceiro = "Empresa Terceiro 2"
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
    fun `Check return false if not exist Cpf researched`() = runTest {
        val datasource = ITerceiroRoomDatasource(terceiroDao)
        val result = datasource.hasCpf("123.456.789-00")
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
        val datasource = ITerceiroRoomDatasource(terceiroDao)
        datasource.addAll(
            listOf(
                TerceiroRoomModel(
                    idTerceiro = 1,
                    idBDTerceiro = 1,
                    cpfTerceiro = "123.456.789-00",
                    nomeTerceiro = "Terceiro",
                    empresaTerceiro = "Empresa Terceiro"
                ),
                TerceiroRoomModel(
                    idTerceiro = 2,
                    idBDTerceiro = 1,
                    cpfTerceiro = "123.456.789-00",
                    nomeTerceiro = "Terceiro",
                    empresaTerceiro = "Empresa Terceiro 2"
                )
            )
        )
        val result = datasource.hasCpf("123.456.789-00")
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
        val datasource = ITerceiroRoomDatasource(terceiroDao)
        datasource.addAll(
            listOf(
                TerceiroRoomModel(
                    idTerceiro = 1,
                    idBDTerceiro = 1,
                    cpfTerceiro = "123.456.789-00",
                    nomeTerceiro = "Terceiro",
                    empresaTerceiro = "Empresa Terceiro"
                ),
                TerceiroRoomModel(
                    idTerceiro = 2,
                    idBDTerceiro = 1,
                    cpfTerceiro = "123.456.789-00",
                    nomeTerceiro = "Terceiro",
                    empresaTerceiro = "Empresa Terceiro 2"
                )
            )
        )
        val result = datasource.getById(1)
        assertEquals(
            true,
            result.isSuccess
        )
    }

}