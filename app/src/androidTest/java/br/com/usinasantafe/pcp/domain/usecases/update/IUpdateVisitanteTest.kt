package br.com.usinasantafe.pcp.domain.usecases.update
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Before
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.ResultUpdate
import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.room.dao.stable.VisitanteDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.utils.updatePercentage
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Test

@HiltAndroidTest
class IUpdateVisitanteTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource
    @Inject
    lateinit var usecase: UpdateTableVisitante
    @Inject
    lateinit var visitanteDao: VisitanteDao
    

    @Test
    fun verify_return_data_if_success_usecase() =
        runTest {
            var pos = 0f
            val server = MockWebServer()
            server.start()
            server.enqueue(
                MockResponse().setBody(resultVisitanteUpdate)
            )
            TestBaseUrl.url = server.url("").toString()
            configSharedPreferences.save(
                Config(
                    number = 16997417840,
                    password = "12345",
                    version = "6.00",
                    idServ = 1
                ).entityToSharedPreferencesModel()
            )
            val result = usecase(
                sizeAll = 16f,
                count = 1f
            )
            val list = result.toList()
            assertEquals(
                3,
                list.count()
            )
            assertEquals(
                ResultUpdate(
                    flagProgress = true,
                    msgProgress = "Recuperando dados da tabela tb_visitante do Web Service",
                    currentProgress = updatePercentage(++pos, 1f, 16f)
                ),
                list[0]
            )
            assertEquals(
                ResultUpdate(
                    flagProgress = true,
                    msgProgress = "Limpando a tabela tb_visitante",
                    currentProgress = updatePercentage(++pos, 1f, 16f)
                ),
                list[1]
            )
            assertEquals(
                ResultUpdate(
                    flagProgress = true,
                    msgProgress = "Salvando dados na tabela tb_visitante",
                    currentProgress = updatePercentage(++pos, 1f, 16f)
                ),
                list[2]
            )
            val listData = visitanteDao.listAll()
            assertEquals(
                1,
                listData.size
            )
        }
}

val resultVisitanteUpdate = """
    [{"idVisitante":1,"nomeVisitante":"Visitante","cpfVisitante":"123.456.789-00","empresaVisitante":"Empresa Visitante"}]
""".trimIndent()




