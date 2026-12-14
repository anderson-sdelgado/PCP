package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipProprioSharedPreferencesDatasource
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class IGetTypeMovEquipTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetTypeMov
    @Inject
    lateinit var movEquipProprioSharedPreferencesDatasource: MovEquipProprioSharedPreferencesDatasource

    

    @Test
    fun check_return_failure_if_not_have_data_in_mov_equip_proprio_internal() = runTest {
        val exception = try {
            usecase()
            null
        } catch (exception: Exception){
            exception
        }
        assertEquals(
            null,

            exception)
    }

    @Test
    fun check_return_success_if_have_data_in_mov_equip_proprio_internal() = runTest {
        movEquipProprioSharedPreferencesDatasource.start(TypeMovEquip.INPUT)
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            result.getOrNull()!!
        )
    }
}



