package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipResidenciaSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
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
class IMovEquipResidenciaSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var datasource : IMovEquipResidenciaSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        datasource = IMovEquipResidenciaSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Check return data correct if Start execute correctly`() = runTest {
        datasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipResidencia
        )
    }

    @Test
    fun `Check altered in table if setMotorista execute correctly`() = runTest {
        datasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        datasource.setMotorista("MOTORISTA")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipResidencia
        )
        assertEquals(
            "MOTORISTA",
            result.getOrNull()!!.motoristaMovEquipResidencia
        )
    }

    @Test
    fun `Check altered in table if setObserv execute correctly`() = runTest {
        datasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        datasource.setObserv("OBSERV")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipResidencia
        )
        assertEquals(
            "OBSERV",
            result.getOrNull()!!.observMovEquipResidencia
        )
    }

    @Test
    fun `Check altered in table if setObserv execute correctly and value is null`() = runTest {
        datasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        datasource.setObserv(null)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipResidencia
        )
        assertEquals(
            null,
            result.getOrNull()!!.observMovEquipResidencia
        )
    }

    @Test
    fun `Check altered in table if setPlaca execute correctly`() = runTest {
        datasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        datasource.setPlaca("PLACA")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipResidencia
        )
        assertEquals(
            "PLACA",
            result.getOrNull()!!.placaMovEquipResidencia
        )
        assertEquals(
            null,
            result.getOrNull()!!.observMovEquipResidencia
        )
    }

    @Test
    fun `Check altered in table if setVeiculo execute correctly`() = runTest {
        datasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        datasource.setVeiculo("VEICULO")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipResidencia
        )
        assertEquals(
            "VEICULO",
            result.getOrNull()!!.veiculoMovEquipResidencia
        )
        assertEquals(
            null,
            result.getOrNull()!!.placaMovEquipResidencia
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