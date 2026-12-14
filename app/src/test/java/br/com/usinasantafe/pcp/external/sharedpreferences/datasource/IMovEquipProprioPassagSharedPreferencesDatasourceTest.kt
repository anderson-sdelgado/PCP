package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.lib.BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_PROPRIO_PASSAG
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipProprioPassagSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var IMovEquipProprioPassagSharedPreferencesDatasource : IMovEquipProprioPassagSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        IMovEquipProprioPassagSharedPreferencesDatasource = IMovEquipProprioPassagSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Check return list empty if not have data`() = runTest {
        val result = IMovEquipProprioPassagSharedPreferencesDatasource.list()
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
        val result = IMovEquipProprioPassagSharedPreferencesDatasource.add(1)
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
    fun `Check return list if have data in table internal`() = runTest {
        IMovEquipProprioPassagSharedPreferencesDatasource.add(1)
        val result = sharedPreferences.getString(
            BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_PROPRIO_PASSAG,
            null
        )
        assertEquals(
            "[1]",
            result
        )
        val resultList = IMovEquipProprioPassagSharedPreferencesDatasource.list()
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
    fun `Check return true if clear execute successfully`() = runTest {
        IMovEquipProprioPassagSharedPreferencesDatasource.add(1)
        val result = sharedPreferences.getString(
            BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_PROPRIO_PASSAG,
            null
        )
        assertEquals(
            "[1]",
            result
        )
        val resultList = IMovEquipProprioPassagSharedPreferencesDatasource.list()
        assertEquals(
            true,
            resultList.isSuccess
        )
        val list = resultList.getOrNull()!!
        assertEquals(
            1,
            list.size
        )
        val resultClean = IMovEquipProprioPassagSharedPreferencesDatasource.clean()
        assertEquals(
            true,
            resultClean.isSuccess
        )
        assertEquals(
            true,
            resultClean.getOrNull()!!
        )
        val resultListClean = IMovEquipProprioPassagSharedPreferencesDatasource.list()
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
    fun `Check return true if delete execute successfully`() = runTest {
        IMovEquipProprioPassagSharedPreferencesDatasource.add(19759)
        IMovEquipProprioPassagSharedPreferencesDatasource.add(19035)
        val result = sharedPreferences.getString(
            BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_PROPRIO_PASSAG,
            null
        )
        assertEquals(
            "[19759,19035]",
            result
        )
        val resultList = IMovEquipProprioPassagSharedPreferencesDatasource.list()
        assertEquals(
            true,
            resultList.isSuccess
        )
        val list = resultList.getOrNull()!!
        assertEquals(
            2,
            list.size
        )
        val resultClean = IMovEquipProprioPassagSharedPreferencesDatasource.delete(19759)
        assertEquals(
            true,
            resultClean.isSuccess
        )
        assertEquals(
            true,
            resultClean.getOrNull()!!
        )
        val resultListClean = IMovEquipProprioPassagSharedPreferencesDatasource.list()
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
            19035,
            listClean[0]
        )
    }

}