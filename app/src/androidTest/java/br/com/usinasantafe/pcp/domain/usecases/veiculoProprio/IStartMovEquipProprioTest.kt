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
class IStartMovEquipProprioTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: StartMovEquipProprio
    @Inject
    lateinit var movEquipProprioSharedPreferencesDatasource: MovEquipProprioSharedPreferencesDatasource

    

    @Test
    fun check_return_success_if_data_is_correct() = runTest {
        val result = usecase(TypeMovEquip.INPUT)
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
        val resultMov = movEquipProprioSharedPreferencesDatasource.get()
        assertEquals(
            true,
            resultMov.isSuccess
        )
        assertEquals(
            TypeMovEquip.INPUT,
            resultMov.getOrNull()!!.tipoMovEquipProprio
        )
    }

}



