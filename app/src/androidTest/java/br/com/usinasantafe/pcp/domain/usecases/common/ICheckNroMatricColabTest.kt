package br.com.usinasantafe.pcp.domain.usecases.common
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.stable.ColabDao
import br.com.usinasantafe.pcp.infra.models.room.stable.ColabRoomModel
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class ICheckNroMatricColabTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: CheckMatricColab
    @Inject
    lateinit var colabDao: ColabDao

    

    @Test
    fun check_return_false_if_matric_is_invalid() = runTest {
        val result = usecase("19759")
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
    fun check_return_true_if_matric_is_valid() = runTest {
        val colabList = listOf(
            ColabRoomModel(
                matricColab = 19759,
                nomeColab = "ANDERSON DA SILVA DELGADO"
            )
        )
        colabDao.insertAll(colabList)
        val result = usecase("19759")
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



