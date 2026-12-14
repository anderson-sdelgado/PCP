package br.com.usinasantafe.pcp.domain.usecases.chaveEquip
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.room.dao.variable.MovChaveEquipDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovChaveEquipSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovChaveEquipSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Test
import java.util.Date
import kotlin.test.assertEquals

@HiltAndroidTest
class ISaveMovChaveEquipTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: SaveMovChaveEquip
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    @Inject
    lateinit var movChaveEquipDao: MovChaveEquipDao
    @Inject
    lateinit var movChaveEquipSharedPreferencesDatasource: MovChaveEquipSharedPreferencesDatasource

    

    @Test
    fun check_return_failure_if_not_have_data_in_config_receipt() =
        runTest {
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChaveEquip",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_failure_if_not_have_data_in_mov_chave_shared_preferences_receipt() =
        runTest {
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19035,
                    idLocal = 1
                ).entityToSharedPreferencesModel()
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISaveMovChaveEquip -> IMovChaveEquipRepository.save -> IMovChaveEquipSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause!!.toString()
            )
        }

    @Test
    fun check_return_true_and_data_returned_receipt() =
        runTest {
            configSharedPreferencesDatasource.save(
                Config(
                    matricVigia = 19035,
                    idLocal = 1
                ).entityToSharedPreferencesModel()
            )
            movChaveEquipSharedPreferencesDatasource.save(
                MovChaveEquipSharedPreferencesModel(
                    dthrMovChaveEquip = Date(),
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    observMovChaveEquip = "TESTE"
                )
            )
            val listBefore = movChaveEquipDao.listByStatusForeigner(StatusForeigner.INSIDE)
            assertEquals(
                0,
                listBefore.size
            )
            val result = usecase(
                typeMov = TypeMovKey.RECEIPT,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val listAfter = movChaveEquipDao.listByStatusForeigner(StatusForeigner.INSIDE)
            assertEquals(
                1,
                listAfter.size
            )
            val movChaveEquip = listAfter[0]
            assertEquals(
                1,
                movChaveEquip.idEquipMovChaveEquip
            )
            assertEquals(
                19759,
                movChaveEquip.matricColabMovChaveEquip
            )
        }
}



