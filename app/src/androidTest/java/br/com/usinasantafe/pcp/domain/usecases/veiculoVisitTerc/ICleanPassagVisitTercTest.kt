package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercPassagSharedPreferencesDatasource
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class ICleanPassagVisitTercTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CleanPassagVisitTerc
    @Inject
    lateinit var movEquipVisitTercPassagSharedPreferencesDatasource: MovEquipVisitTercPassagSharedPreferencesDatasource

    

    @Test
    fun check_clear_passag_if_process_is_success() = runTest {
        movEquipVisitTercPassagSharedPreferencesDatasource.add(19759)
        movEquipVisitTercPassagSharedPreferencesDatasource.add(19035)
        val resultListBefore = movEquipVisitTercPassagSharedPreferencesDatasource.list()
        val passagListBefore = resultListBefore.getOrNull()!!
        assertEquals(
            2,
            passagListBefore.size
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        val resultListAfter = movEquipVisitTercPassagSharedPreferencesDatasource.list()
        val passagListAfter = resultListAfter.getOrNull()!!
        assertEquals(
            0,
            passagListAfter.size
        )
    }
}



