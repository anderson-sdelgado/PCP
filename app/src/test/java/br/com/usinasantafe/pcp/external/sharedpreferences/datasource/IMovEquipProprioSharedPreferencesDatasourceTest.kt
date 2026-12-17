package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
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
class IMovEquipProprioSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var datasource : IMovEquipProprioSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        datasource = IMovEquipProprioSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Check return data correct if MovEquipProprioSharedPreferences Start execute correctly`() = runTest {
        datasource.start(TypeMovEquip.INPUT)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipProprio
        )
    }

    @Test
    fun `Check altered in table if MovEquipProprioSharedPreferences setMatricColab execute correctly`() = runTest {
        datasource.start(TypeMovEquip.INPUT)
        datasource.setMatricColab(19759)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipProprio
        )
        assertEquals(
            19759,
            result.getOrNull()!!.matricColabMovEquipProprio
        )
    }

    @Test
    fun `Check return idEquip correct if MovEquipProprioSharedPreferences setIdEquip execute correctly`() = runTest {
        datasource.start(TypeMovEquip.INPUT)
        datasource.setIdEquip(10)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipProprio
        )
        assertEquals(
            10,
            result.getOrNull()!!.idEquipMovEquipProprio
        )
    }

    @Test
    fun `Check return destino correct if MovEquipProprioSharedPreferences setDestino execute correctly`() = runTest {
        datasource.start(TypeMovEquip.INPUT)
        datasource.setDestino("Teste")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipProprio
        )
        assertEquals(
            "Teste",
            result.getOrNull()!!.destinoMovEquipProprio
        )
    }

    @Test
    fun `Check return destino correct if MovEquipProprioSharedPreferences setNotaFiscal execute correctly`() = runTest {
        datasource.start(TypeMovEquip.INPUT)
        datasource.setNotaFiscal(123456)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipProprio
        )
        assertEquals(
            123456,
            result.getOrNull()!!.notaFiscalMovEquipProprio
        )
    }

    @Test
    fun `Check return destino correct if MovEquipProprioSharedPreferences setNotaFiscal execute correctly and value is null`() = runTest {
        datasource.start(TypeMovEquip.INPUT)
        datasource.setNotaFiscal(null)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipProprio
        )
        assertEquals(
            null,
            result.getOrNull()!!.notaFiscalMovEquipProprio
        )
    }

    @Test
    fun `Check return observ correct if MovEquipProprioSharedPreferences setObserv execute correctly`() = runTest {
        datasource.start(TypeMovEquip.INPUT)
        datasource.setObserv("Teste")
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!.tipoMovEquipProprio
        )
        assertEquals(
            "Teste",
            result.getOrNull()!!.observMovEquipProprio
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