package br.com.usinasantafe.pcp.external.retrofit.datasource.stable

import br.com.usinasantafe.pcp.external.retrofit.api.stable.LocalTrabApi
import br.com.usinasantafe.pcp.external.retrofit.provideRetrofitTest
import br.com.usinasantafe.pcp.infra.models.retrofit.stable.LocalTrabRetrofitModel
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Test

class ILocalTrabRetrofitDatasourceTest {

    @Test
    fun `Check return failure if token is invalid`() =
        runTest {
            val server = MockWebServer()
            server.start()
            server.enqueue(
                MockResponse().setBody("{ error : Authorization header is missing }")
            )
            val retrofit = provideRetrofitTest(
                server.url("").toString()
            )
            val service = retrofit.create(LocalTrabApi::class.java)
            val datasource = ILocalTrabRetrofitDatasource(service)
            val result = datasource.listAll("12345")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ILocalTrabRetrofitDatasource.recoverAll",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.IllegalStateException: Expected BEGIN_ARRAY but was BEGIN_OBJECT at line 1 column 2 path \$",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have Error 404`() =
        runTest {
            val server = MockWebServer()
            server.start()
            server.enqueue(
                MockResponse().setResponseCode(404)
            )
            val retrofit = provideRetrofitTest(
                server.url("").toString()
            )
            val service = retrofit.create(LocalTrabApi::class.java)
            val datasource = ILocalTrabRetrofitDatasource(service)
            val result = datasource.listAll("12345")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ILocalTrabRetrofitDatasource.recoverAll",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                NullPointerException().toString(),
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct`() =
        runTest {
            val server = MockWebServer()
            server.start()
            server.enqueue(
                MockResponse().setBody(resultLocalTrabRetrofit)
            )
            val retrofit = provideRetrofitTest(
                server.url("").toString()
            )
            val service = retrofit.create(LocalTrabApi::class.java)
            val datasource = ILocalTrabRetrofitDatasource(service)
            val result = datasource.listAll("12345")
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Result.success(
                    listOf(
                        LocalTrabRetrofitModel(
                            idLocalTrab = 1,
                            descrLocalTrab = "TI"
                        )
                    )
                ),
                result
            )
        }
}

val resultLocalTrabRetrofit = """
    [{"idLocalTrab":1,"descrLocalTrab":"TI"}]
""".trimIndent()