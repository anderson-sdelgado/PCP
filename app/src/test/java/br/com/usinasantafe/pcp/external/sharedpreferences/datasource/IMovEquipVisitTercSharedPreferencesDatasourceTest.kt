package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipVisitTercSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.intArrayOf
import kotlin.test.assertEquals

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class IMovEquipVisitTercSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var datasource : IMovEquipVisitTercSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        datasource = IMovEquipVisitTercSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Check return data correct if Start execute correctly`() = runTest {
        datasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipVisitTerc
        )
    }

    @Test
    fun `Check altered in table if setDestino execute correctly`() = runTest {
        datasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        datasource.setDestino("DESTINO")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipVisitTerc
        )
        assertEquals(
            "DESTINO",
            result.getOrNull()!!.destinoMovEquipVisitTerc
        )
    }

    @Test
    fun `Check altered in table if setIdVisitTerc execute correctly`() = runTest {
        datasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        datasource.setIdVisitTerc(10)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipVisitTerc
        )
        assertEquals(
            10,
            result.getOrNull()!!.idVisitTercMovEquipVisitTerc
        )
    }

    @Test
    fun `Check altered in table if setObserv execute correctly and value is null`() = runTest {
        datasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        datasource.setObserv(null)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipVisitTerc
        )
        assertEquals(
            null,
            result.getOrNull()!!.observMovEquipVisitTerc
        )
    }

    @Test
    fun `Check altered in table if setObserv execute correctly`() = runTest {
        datasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        datasource.setObserv("OBSERV")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipVisitTerc
        )
        assertEquals(
            "OBSERV",
            result.getOrNull()!!.observMovEquipVisitTerc
        )
    }

    @Test
    fun `Check altered in table if setPlaca execute correctly`() = runTest {
        datasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        datasource.setPlaca("PLACA")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipVisitTerc
        )
        assertEquals(
            "PLACA",
            result.getOrNull()!!.placaMovEquipVisitTerc
        )
    }

    @Test
    fun `Check altered in table if setTipoVisitTerc execute correctly`() = runTest {
        datasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        datasource.setTipoVisitTerc(TypeVisitTerc.TERCEIRO)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipVisitTerc
        )
        assertEquals(
            TypeVisitTerc.TERCEIRO,
            result.getOrNull()!!.tipoVisitTercMovEquipVisitTerc
        )
        assertEquals(
            null,
            result.getOrNull()!!.observMovEquipVisitTerc
        )
    }

    @Test
    fun `Check altered in table if setVeiculo execute correctly`() = runTest {
        datasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        datasource.setVeiculo("VEICULO")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipVisitTerc
        )
        assertEquals(
            "VEICULO",
            result.getOrNull()!!.veiculoMovEquipVisitTerc
        )
        assertEquals(
            null,
            result.getOrNull()!!.placaMovEquipVisitTerc
        )
    }

    @Test
    fun `Check return emptyList if sharedPreferences is empty`() =
        runTest {
            val result = datasource.listFoto()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                emptyList(),
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return list if sharedPreferences have data`() =
        runTest {
            datasource.addFoto("Test")
            val result = datasource.listFoto()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                listOf("Test"),
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check removeFoto removes photo from list`() =
        runTest {
            datasource.addFoto("Test1")
            datasource.addFoto("Test2")
            datasource.removeFoto("Test1")
            val result = datasource.listFoto()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                listOf("Test2"),
                result.getOrNull()!!
            )
        }

}