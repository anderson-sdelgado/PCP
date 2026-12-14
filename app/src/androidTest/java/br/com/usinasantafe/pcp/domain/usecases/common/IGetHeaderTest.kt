package br.com.usinasantafe.pcp.domain.usecases.common
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.infra.datasource.room.stable.ColabRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.room.stable.LocalRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.ColabRoomModel
import br.com.usinasantafe.pcp.infra.models.room.stable.LocalRoomModel
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before

import org.junit.Test

@HiltAndroidTest
class IGetHeaderTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetHeader
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource
    @Inject
    lateinit var colabRoomDatasource: ColabRoomDatasource
    @Inject
    lateinit var localRoomDatasource: LocalRoomDatasource

    

    @Test
    fun check_return_failure_if_not_have_data_in_config_internal() = runTest {
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetHeader",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NullPointerException",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun check_return_success() = runTest {
        configSharedPreferences.save(
            Config(
                matricVigia = 19759,
                idLocal = 1
            ).entityToSharedPreferencesModel()
        )
        colabRoomDatasource.addAll(
            listOf(
                ColabRoomModel(
                    matricColab = 19759,
                    nomeColab = "ANDERSON DA SILVA DELGADO"
                )
            )
        )
        localRoomDatasource.addAll(
            listOf(
                LocalRoomModel(
                    idLocal = 1,
                    descrLocal = "1 - USINA"
                )
            )
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        val header = result.getOrNull()!!
        assertEquals(
            "19759 - ANDERSON DA SILVA DELGADO",
            header.descrVigia
        )
        assertEquals(
            "1 - USINA",
            header.descrLocal
        )
    }
}



