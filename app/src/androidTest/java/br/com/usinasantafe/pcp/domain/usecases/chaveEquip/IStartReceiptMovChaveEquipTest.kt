package br.com.usinasantafe.pcp.domain.usecases.chaveEquip
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovChaveEquipSharedPreferencesDatasource
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@HiltAndroidTest
class IStartReceiptMovChaveEquipTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: StartReceiptMovChaveEquip
    @Inject
    lateinit var movChaveEquipSharedPreferencesDatasource: MovChaveEquipSharedPreferencesDatasource

    

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            val resultGetBefore = movChaveEquipSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetBefore.isFailure
            )
            assertEquals(
                "IMovChaveEquipSharedPreferencesDatasource.get",
                resultGetBefore.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                resultGetBefore.exceptionOrNull()!!.cause.toString()
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()
            )
            val resultGetAfter = movChaveEquipSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetAfter.isSuccess
            )
            val entityAfter = resultGetAfter.getOrNull()!!
            assertEquals(
                TypeMovKey.RECEIPT,
                entityAfter.tipoMovChaveEquip
            )
        }

}



