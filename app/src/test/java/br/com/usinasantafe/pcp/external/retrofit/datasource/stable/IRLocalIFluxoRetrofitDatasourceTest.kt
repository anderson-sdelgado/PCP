package br.com.usinasantafe.pcp.external.retrofit.datasource.stable

import br.com.usinasantafe.pcp.external.retrofit.api.stable.RLocalFluxoApi
import br.com.usinasantafe.pcp.external.retrofit.provideRetrofitTest
import br.com.usinasantafe.pcp.infra.models.retrofit.stable.RLocalFluxoRetrofitModel
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Test

class RLocalIFluxoRetrofitDatasourceTest {

    @Test
    fun `Check return failure if token is invalid`() =
        runTest {
            val server = MockWebServer()
            server.start()
            server.enqueue(
                MockResponse().setBody(
                    "{ error : Authorization header is missing }"
                )
            )
            val retrofit = provideRetrofitTest(server.url("").toString())
            val service = retrofit.create(RLocalFluxoApi::class.java)
            val datasource = IRLocalFluxoRetrofitDatasource(service)
            val result = datasource.listAll("12345")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IRLocalFluxoRetrofitDatasource.recoverAll",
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
            val retrofit = provideRetrofitTest(server.url("").toString())
            val service = retrofit.create(RLocalFluxoApi::class.java)
            val datasource = IRLocalFluxoRetrofitDatasource(service)
            val result = datasource.listAll("12345")
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IRLocalFluxoRetrofitDatasource.recoverAll",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct`() =
        runTest {
            val server = MockWebServer()
            server.start()
            server.enqueue(
                MockResponse().setBody(
                    resultRLocalFluxoRetrofit
                )
            )
            val retrofit = provideRetrofitTest(server.url("").toString())
            val service = retrofit.create(RLocalFluxoApi::class.java)
            val datasource = IRLocalFluxoRetrofitDatasource(service)
            val result = datasource.listAll("12345")
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Result.success(
                    listOf(
                        RLocalFluxoRetrofitModel(
                            idRLocalFluxo = 1,
                            idFluxo = 1,
                            idLocal = 1
                        )
                    )
                ),
                result
            )
        }
}

val resultRLocalFluxoRetrofit = """
    [{"idRLocalFluxo":1,"idFluxo":1,"idLocal":1}]
""".trimIndent()