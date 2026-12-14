package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipProprioEquipSegSharedPreferencesDatasource
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class ICleanEquipSegTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CleanEquipSeg
    @Inject
    lateinit var movEquipProprioEquipSegSharedPreferencesDatasource: MovEquipProprioEquipSegSharedPreferencesDatasource

    

    @Test
    fun check_clear_equip_seg_if_process_is_success() = runTest {
        movEquipProprioEquipSegSharedPreferencesDatasource.add(10)
        movEquipProprioEquipSegSharedPreferencesDatasource.add(20)
        val resultListBefore = movEquipProprioEquipSegSharedPreferencesDatasource.list()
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
        val resultListAfter = movEquipProprioEquipSegSharedPreferencesDatasource.list()
        val passagListAfter = resultListAfter.getOrNull()!!
        assertEquals(
            0,
            passagListAfter.size
        )
    }
}



