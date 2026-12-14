package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipVisitTercSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipVisitTercSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var iMovEquipVisitTercSharedPreferencesDatasource : IMovEquipVisitTercSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        iMovEquipVisitTercSharedPreferencesDatasource = IMovEquipVisitTercSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Check return data correct if Start execute correctly`() = runTest {
        iMovEquipVisitTercSharedPreferencesDatasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        val result = iMovEquipVisitTercSharedPreferencesDatasource.get()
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
        iMovEquipVisitTercSharedPreferencesDatasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        iMovEquipVisitTercSharedPreferencesDatasource.setDestino("DESTINO")
        val result = iMovEquipVisitTercSharedPreferencesDatasource.get()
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
        iMovEquipVisitTercSharedPreferencesDatasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        iMovEquipVisitTercSharedPreferencesDatasource.setIdVisitTerc(10)
        val result = iMovEquipVisitTercSharedPreferencesDatasource.get()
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
        iMovEquipVisitTercSharedPreferencesDatasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        iMovEquipVisitTercSharedPreferencesDatasource.setObserv(null)
        val result = iMovEquipVisitTercSharedPreferencesDatasource.get()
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
        iMovEquipVisitTercSharedPreferencesDatasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        iMovEquipVisitTercSharedPreferencesDatasource.setObserv("OBSERV")
        val result = iMovEquipVisitTercSharedPreferencesDatasource.get()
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
        iMovEquipVisitTercSharedPreferencesDatasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        iMovEquipVisitTercSharedPreferencesDatasource.setPlaca("PLACA")
        val result = iMovEquipVisitTercSharedPreferencesDatasource.get()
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
        iMovEquipVisitTercSharedPreferencesDatasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        iMovEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(TypeVisitTerc.TERCEIRO)
        val result = iMovEquipVisitTercSharedPreferencesDatasource.get()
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
        iMovEquipVisitTercSharedPreferencesDatasource.save(
            MovEquipVisitTercSharedPreferencesModel()
        )
        iMovEquipVisitTercSharedPreferencesDatasource.setVeiculo("VEICULO")
        val result = iMovEquipVisitTercSharedPreferencesDatasource.get()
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
}