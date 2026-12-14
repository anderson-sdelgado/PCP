package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipResidenciaSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipResidenciaSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var iMovEquipResidenciaSharedPreferencesDatasource : IMovEquipResidenciaSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        iMovEquipResidenciaSharedPreferencesDatasource = IMovEquipResidenciaSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Check return data correct if Start execute correctly`() = runTest {
        iMovEquipResidenciaSharedPreferencesDatasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        val result = iMovEquipResidenciaSharedPreferencesDatasource.get()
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
        iMovEquipResidenciaSharedPreferencesDatasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        iMovEquipResidenciaSharedPreferencesDatasource.setMotorista("MOTORISTA")
        val result = iMovEquipResidenciaSharedPreferencesDatasource.get()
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
        iMovEquipResidenciaSharedPreferencesDatasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        iMovEquipResidenciaSharedPreferencesDatasource.setObserv("OBSERV")
        val result = iMovEquipResidenciaSharedPreferencesDatasource.get()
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
        iMovEquipResidenciaSharedPreferencesDatasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        iMovEquipResidenciaSharedPreferencesDatasource.setObserv(null)
        val result = iMovEquipResidenciaSharedPreferencesDatasource.get()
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
        iMovEquipResidenciaSharedPreferencesDatasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        iMovEquipResidenciaSharedPreferencesDatasource.setPlaca("PLACA")
        val result = iMovEquipResidenciaSharedPreferencesDatasource.get()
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
        iMovEquipResidenciaSharedPreferencesDatasource.save(
            MovEquipResidenciaSharedPreferencesModel()
        )
        iMovEquipResidenciaSharedPreferencesDatasource.setVeiculo("VEICULO")
        val result = iMovEquipResidenciaSharedPreferencesDatasource.get()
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

}