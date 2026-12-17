package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.lib.BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_PROPRIO_EQUIP_SEG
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
class IMovEquipProprioEquipSegSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var datasource : IMovEquipProprioEquipSegSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        datasource = IMovEquipProprioEquipSegSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Check return list empty if not have data`() = runTest {
        val result = datasource.list()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!.isEmpty()
        )
    }

    @Test
    fun `Check return true if save data execute successfully`() = runTest {
        val result = datasource.add(1)
        assertEquals(
            true,
            result.isSuccess
        )
    }

    @Test
    fun `Check return list if have data in table internal`() = runTest {
        datasource.add(1)
        val result = sharedPreferences.getString(BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_PROPRIO_EQUIP_SEG, null)
        assertEquals(
            "[1]",
            result
        )
        val resultList = datasource.list()
        assertEquals(
            true,
            resultList.isSuccess
        )
        val list = resultList.getOrNull()!!
        assertEquals(
            1,
            list.size
        )
    }

    @Test
    fun `Check return true if MovEquipProprioSegSharedPreferencesDatasource clear execute successfully`() = runTest {
        datasource.add(1)
        val result = sharedPreferences.getString(BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_PROPRIO_EQUIP_SEG, null)
        assertEquals(
            "[1]",
            result
        )
        val resultList = datasource.list()
        assertEquals(
            true,
            resultList.isSuccess
        )
        val list = resultList.getOrNull()!!
        assertEquals(
            1,
            list.size
        )
        val resultClean = datasource.clean()
        assertEquals(
            true,
            resultClean.isSuccess
        )
        val resultListClean = datasource.list()
        assertEquals(
            true,
            resultListClean.isSuccess
        )
        val listClean = resultListClean.getOrNull()!!
        assertEquals(
            0,
            listClean.size
        )
    }

    @Test
    fun `Check return true if MovEquipProprioPassagSharedPreferencesDatasource delete execute successfully`() = runTest {
        datasource.add(10)
        datasource.add(20)
        val result = sharedPreferences.getString(
            BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_PROPRIO_EQUIP_SEG, null)
        assertEquals(
            "[10,20]",
            result
        )
        val resultList = datasource.list()
        assertEquals(
            true,
            resultList.isSuccess
        )
        val list = resultList.getOrNull()!!
        assertEquals(
            2,
            list.size
        )
        val resultClean = datasource.delete(10)
        assertEquals(
            true,
            resultClean.isSuccess
        )
        val resultListClean = datasource.list()
        assertEquals(
            true,
            resultListClean.isSuccess
        )
        val listClean = resultListClean.getOrNull()!!
        assertEquals(
            1,
            listClean.size
        )
        assertEquals(
            20,
            listClean[0]
        )
    }

}
