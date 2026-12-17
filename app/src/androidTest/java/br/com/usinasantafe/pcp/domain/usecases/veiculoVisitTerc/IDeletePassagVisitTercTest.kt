package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercPassagSharedPreferencesDatasource
import br.com.usinasantafe.pcp.lib.FlowApp
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class IDeletePassagVisitTercTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: DeletePassagVisitTerc
    @Inject
    lateinit var movEquipVisitTercPassagSharedPreferencesDatasource: MovEquipVisitTercPassagSharedPreferencesDatasource

    

    @Test
    fun check_delete_passag_if_process_is_success() = runTest {
        movEquipVisitTercPassagSharedPreferencesDatasource.add(10)
        movEquipVisitTercPassagSharedPreferencesDatasource.add(20)
        val resultListBefore = movEquipVisitTercPassagSharedPreferencesDatasource.list()
        val passagListBefore = resultListBefore.getOrNull()!!
        assertEquals(
            2,
            passagListBefore.size
        )
        assertEquals(
            10,
            passagListBefore[0]
        )
        val result = usecase(
            idVisitTerc = 10,
            flowApp = FlowApp.ADD,
            id = 0
        )
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val resultListAfter = movEquipVisitTercPassagSharedPreferencesDatasource.list()
        val passagListAfter = resultListAfter.getOrNull()!!
        assertEquals(
            1,
            passagListAfter.size
        )
        assertEquals(
            20,
            passagListAfter[0]
        )
    }
}



