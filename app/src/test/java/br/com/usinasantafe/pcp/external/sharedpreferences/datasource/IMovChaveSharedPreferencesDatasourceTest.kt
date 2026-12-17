package br.com.usinasantafe.pcp.external.sharedpreferences.datasource

import android.content.Context
import android.content.SharedPreferences
import androidx.test.core.app.ApplicationProvider
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovChaveSharedPreferencesModel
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
class IMovChaveSharedPreferencesDatasourceTest {

    private lateinit var context : Context
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var datasource : IMovChaveSharedPreferencesDatasource

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        sharedPreferences = context.getSharedPreferences("teste", Context.MODE_PRIVATE)
        sharedPreferences.edit().clear().apply()
        datasource = IMovChaveSharedPreferencesDatasource(sharedPreferences)
    }

    @Test
    fun `get - Check return default data if not have data`() =
        runTest {
            val result = datasource.get()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(TypeMovKey.REMOVE, result.getOrNull()!!.tipoMovChave)
        }

    @Test
    fun `save and get - Check return correct if function execute successfully`() =
        runTest {
            val resultStart = datasource.save(MovChaveSharedPreferencesModel())
            assertEquals(
                true,
                resultStart.isSuccess
            )
            val resultGet = datasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val model = resultGet.getOrNull()!!
            assertEquals(
                TypeMovKey.REMOVE,
                model.tipoMovChave
            )
        }

    @Test
    fun `setIdChave - Check return correct if function execute successfully`() =
        runTest {
            val resultSetIdChave = datasource.setIdChave(1)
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
                model.idChaveMovChave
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
                model.matricColabMovChave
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
                model.observMovChave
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
                model.observMovChave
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
            assertEquals(TypeMovKey.REMOVE, resultGetAfterClear.getOrNull()!!.tipoMovChave)
        }

    @Test
    fun `save and get - Check return correct if function execute successfully - RECEIPT`() =
        runTest {
            val resultStart = datasource.save(
                MovChaveSharedPreferencesModel(
                    tipoMovChave = TypeMovKey.RECEIPT
                )
            )
            assertEquals(
                true,
                resultStart.isSuccess
            )
            val resultGet = datasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val model = resultGet.getOrNull()!!
            assertEquals(
                TypeMovKey.RECEIPT,
                model.tipoMovChave
            )
        }

}