package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.lib.TypeMovKey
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
class IMovChaveEquipSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var datasource : IMovChaveEquipSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        sharedPreferences.edit().clear().apply()
        datasource = IMovChaveEquipSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `get - Check return default data if not have data`() =
        runTest {
            val result = datasource.get()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(TypeMovKey.RECEIPT, result.getOrNull()!!.tipoMovChaveEquip)
        }

    @Test
    fun `setIdEquip - Check return correct if function execute successfully`() =
        runTest {
            val resultSetIdChave = datasource.setIdEquip(1)
            assertEquals(
                true,
                resultSetIdChave.isSuccess
            )
            val resultGet = datasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val model = resultGet.getOrNull()!!
            assertEquals(
                1,
                model.idEquipMovChaveEquip
            )
        }

    @Test
    fun `setMatriColab - Check return correct if function execute successfully`() =
        runTest {
            val resultSetIdChave = datasource.setMatricColab(19759)
            assertEquals(
                true,
                resultSetIdChave.isSuccess
            )
            val resultGet = datasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val model = resultGet.getOrNull()!!
            assertEquals(
                19759,
                model.matricColabMovChaveEquip
            )
        }

    @Test
    fun `setObserv - Check return correct if function execute successfully`() =
        runTest {
            val resultSetIdChave = datasource.setObserv("TESTE")
            assertEquals(
                true,
                resultSetIdChave.isSuccess
            )
            val resultGet = datasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val model = resultGet.getOrNull()!!
            assertEquals(
                "TESTE",
                model.observMovChaveEquip
            )
        }

    @Test
    fun `clear - Check return correct if function execute successfully`() =
        runTest {
            val resultSetIdChave = datasource.setObserv("TESTE")
            assertEquals(
                true,
                resultSetIdChave.isSuccess
            )
            val resultGet = datasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val model = resultGet.getOrNull()!!
            assertEquals(
                "TESTE",
                model.observMovChaveEquip
            )
            val resultClear = datasource.clean()
            assertEquals(
                true,
                resultClear.isSuccess
            )
            val resultGetAfterClear = datasource.get()
            assertEquals(
                true,
                resultGetAfterClear.isSuccess
            )
            assertEquals(
                TypeMovKey.RECEIPT,
                resultGetAfterClear.getOrNull()!!.tipoMovChaveEquip
            )
        }

}