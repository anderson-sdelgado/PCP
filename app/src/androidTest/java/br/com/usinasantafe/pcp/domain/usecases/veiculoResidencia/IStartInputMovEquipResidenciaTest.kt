package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipResidenciaSharedPreferencesDatasource
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class IStartInputMovEquipResidenciaTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: StartInputMovEquipResidencia
    @Inject
    lateinit var movEquipResidenciaSharedPreferencesDatasource: MovEquipResidenciaSharedPreferencesDatasource

    

    @Test
    fun check_return_true_if_start_input_execute_success() =
        runTest {
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
            val resultGet = movEquipResidenciaSharedPreferencesDatasource.get()
            assertEquals(
                true,
                resultGet.isSuccess
            )
            val entity = resultGet.getOrNull()!!
            assertEquals(
                TypeMovEquip.INPUT,
                entity.tipoMovEquipResidencia
            )
        }

}



