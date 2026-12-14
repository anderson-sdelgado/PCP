package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.lib.BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_VISIT_TERC_PASSAG
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class IMovEquipVisitTercPassagSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var IMovEquipVisitTercPassagSharedPreferencesDatasource : IMovEquipVisitTercPassagSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        IMovEquipVisitTercPassagSharedPreferencesDatasource = IMovEquipVisitTercPassagSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Check return list empty if not have data`() = runTest {
        val result = IMovEquipVisitTercPassagSharedPreferencesDatasource.list()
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
        val result = IMovEquipVisitTercPassagSharedPreferencesDatasource.add(1)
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
        IMovEquipVisitTercPassagSharedPreferencesDatasource.add(1)
        val result = sharedPreferences.getString(
            BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_VISIT_TERC_PASSAG,
            null
        )
        assertEquals(
            "[1]",
            result
        )
        val resultList = IMovEquipVisitTercPassagSharedPreferencesDatasource.list()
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
        IMovEquipVisitTercPassagSharedPreferencesDatasource.add(1)
        val result = sharedPreferences.getString(
            BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_VISIT_TERC_PASSAG,
            null
        )
        assertEquals(
            "[1]",
            result
        )
        val resultList = IMovEquipVisitTercPassagSharedPreferencesDatasource.list()
        assertEquals(
            true,
            resultList.isSuccess
        )
        val list = resultList.getOrNull()!!
        assertEquals(
            1,
            list.size
        )
        val resultClean = IMovEquipVisitTercPassagSharedPreferencesDatasource.clean()
        assertEquals(
            true,
            resultClean.isSuccess
        )
        assertEquals(
            true,
            resultClean.getOrNull()!!
        )
        val resultListClean = IMovEquipVisitTercPassagSharedPreferencesDatasource.list()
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
        IMovEquipVisitTercPassagSharedPreferencesDatasource.add(10)
        IMovEquipVisitTercPassagSharedPreferencesDatasource.add(20)
        val result = sharedPreferences.getString(
            BASE_SHARED_PREFERENCES_TABLE_MOV_EQUIP_VISIT_TERC_PASSAG,
            null
        )
        assertEquals(
            "[10,20]",
            result
        )
        val resultList = IMovEquipVisitTercPassagSharedPreferencesDatasource.list()
        assertEquals(
            true,
            resultList.isSuccess
        )
        val list = resultList.getOrNull()!!
        assertEquals(
            2,
            list.size
        )
        val resultClean = IMovEquipVisitTercPassagSharedPreferencesDatasource.delete(10)
        assertEquals(
            true,
            resultClean.isSuccess
        )
        assertEquals(
            true,
            resultClean.getOrNull()!!
        )
        val resultListClean = IMovEquipVisitTercPassagSharedPreferencesDatasource.list()
        assertEquals(
            true,
            resultListClean.isSuccess
        )
        val listClear = resultListClean.getOrNull()!!
        assertEquals(
            1,
            listClear.size
        )
        assertEquals(
            20,
            listClear[0]
        )
    }

}