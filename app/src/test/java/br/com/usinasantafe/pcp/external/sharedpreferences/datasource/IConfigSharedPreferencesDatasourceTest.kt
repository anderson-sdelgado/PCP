package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.ConfigSharedPreferencesModel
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
class IConfigSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var datasource : IConfigSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        sharedPreferences.edit().clear().apply()
        datasource = IConfigSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `Return false if don't have data in Config SharedPreferences internal`() = runTest {
        val result = datasource.has()
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Return true if have data in Config SharedPreferences internal`() = runTest {
        datasource.save(
            ConfigSharedPreferencesModel(password = "12345")
        )
        val result = datasource.has()
        assertEquals(
            true,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return data correct the Config SharedPreferences internal`() = runTest {
        val data = ConfigSharedPreferencesModel(password = "12345")
        datasource.save(data)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            data,
            result.getOrNull()!!
        )
    }

    @Test
    fun `Check return password correct the Config SharedPreferences internal`() = runTest {
        val data = ConfigSharedPreferencesModel(password = "12345")
        datasource.save(data)
        val result = datasource.get()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "12345",
            result.getOrNull()!!.password
        )
    }

    @Test
    fun `Check return true and data returned if clear execute successfully`() = runTest {
        val data = ConfigSharedPreferencesModel(password = "12345")
        datasource.save(data)
        val resultGetBefore = datasource.get()
        assertEquals(
            true,
            resultGetBefore.isSuccess
        )
        assertEquals(
            "12345",
            resultGetBefore.getOrNull()!!.password
        )

        val resultClear = datasource.clean()
        assertEquals(
            true,
            resultClear.isSuccess
        )
        val result = datasource.has()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

}
