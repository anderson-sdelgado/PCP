package br.com.usinasantafe.pcp.domain.usecases.chave
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovChaveSharedPreferencesDatasource
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@HiltAndroidTest
class IStartRemoveChaveTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: StartRemoveMovChave

    @Inject
    lateinit var movChaveSharedPreferencesDatasource: MovChaveSharedPreferencesDatasource

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            val resultGetBefore = movChaveSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetBefore.isFailure
            )
            assertEquals(
                "Failure Datasource -> IMovChaveSharedPreferencesDatasource.get",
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
            val resultGetAfter = movChaveSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGetAfter.isSuccess
            )
            val entityAfter = resultGetAfter.getOrNull()!!
            assertEquals(
                TypeMovKey.REMOVE,
                entityAfter.tipoMovChave
            )
        }

}



