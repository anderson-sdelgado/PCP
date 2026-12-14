package br.com.usinasantafe.pcp.domain.usecases.veiculoProprio
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.usecases.common.GetNomeColab
import br.com.usinasantafe.pcp.external.room.dao.stable.ColabDao
import br.com.usinasantafe.pcp.infra.models.room.stable.ColabRoomModel
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class IGetNomeColabTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetNomeColab
    @Inject
    lateinit var colabDao: ColabDao


    @Test
    fun check_return_failure_if_not_have_data_in_config_internal() = runTest {
        val result = usecase("19759")
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetNomeColab",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_success() = runTest {
        colabDao.insertAll(
            listOf(
                ColabRoomModel(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                )
            )
        )
        val result = usecase("19759")
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "ANDERSON DA SILVA DELGADO",
            result.getOrNull()!!
        )
    }
}



