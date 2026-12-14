package br.com.usinasantafe.pcp.domain.usecases.config

import br.com.usinasantafe.pcp.di.TestBaseUrl
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject

@HiltAndroidTest
class UpdateConfigTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Inject
    lateinit var usecase: UpdateConfig

    

    @Test
    fun verify_update_config_success() = runTest {
        val server = MockWebServer()
        server.start()
        server.enqueue(
            MockResponse().setBody("""{"idBD":1}""")
        )
        TestBaseUrl.url = server.url("").toString()
        val result = usecase(
            number = "16997417840",
            password = "12345",
            version = "6.00",
            sizeAll = 10f,
            count = 1f
        )
        val list = result.toList()
        assertEquals(3, list.size)
    }
}



