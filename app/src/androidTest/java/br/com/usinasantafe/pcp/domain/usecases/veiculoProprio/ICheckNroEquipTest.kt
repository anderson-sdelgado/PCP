package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.usecases.common.CheckNroEquip
import br.com.usinasantafe.pcp.external.room.dao.stable.EquipDao
import br.com.usinasantafe.pcp.infra.models.room.stable.EquipRoomModel
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class ICheckNroEquipTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CheckNroEquip
    @Inject
    lateinit var equipDao: EquipDao

    

    @Test
    fun check_return_false_if_nro_equip_is_invalid() = runTest {
        val result = usecase("100")
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            false,
            result.getOrNull()!!
        )
    }

    @Test
    fun check_return_true_if_nro_equip_is_valid() = runTest {
        val equipList = listOf(
            EquipRoomModel(
                idEquip = 10,
                nroEquip = 100,
                descrEquip = "teste"
            )
        )
        equipDao.insertAll(equipList)
        val result = usecase("100")
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            true,
            result.getOrNull()!!
        )
    }
}



