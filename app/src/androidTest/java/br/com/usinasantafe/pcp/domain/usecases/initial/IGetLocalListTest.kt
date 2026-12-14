package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.di.TestBaseUrl
import br.com.usinasantafe.pcp.domain.entities.stable.Local
import br.com.usinasantafe.pcp.external.room.dao.stable.LocalDao
import br.com.usinasantafe.pcp.infra.models.room.stable.LocalRoomModel
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject

@HiltAndroidTest
class IGetLocalListTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Inject
    lateinit var usecase: GetLocalList

    @Inject
    lateinit var localDao: LocalDao

    

    @Test
    fun check_return_success() = runTest {
        val locals = listOf(
            Local(
                idLocal = 1,
                descrLocal = "USINA"
            ),
        )
        localDao.insertAll(locals.map { LocalRoomModel(idLocal = it.idLocal!!, descrLocal = it.descrLocal!!) })
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            locals,
            result.getOrNull()!!
        )
    }

    @Test
    fun check_return_error() = runTest {
        val exception = try {
            usecase()
            null
        } catch (exception: Exception) {
            exception
        }
        assertEquals(
            null,
            exception
        )
    }
}



