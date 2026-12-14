package br.com.usinasantafe.pcp.domain.usecases.initial
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.external.room.dao.stable.FluxoDao
import br.com.usinasantafe.pcp.external.room.dao.stable.RLocalFluxoDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.FluxoRoomModel
import br.com.usinasantafe.pcp.infra.models.room.stable.RLocalFluxoRoomModel
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@HiltAndroidTest
class IGetFlowListTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetFlowList
    @Inject
    lateinit var configSharedPreferences: ConfigSharedPreferencesDatasource
    @Inject
    lateinit var rLocalFluxoDao: RLocalFluxoDao
    @Inject
    lateinit var fluxoDao: FluxoDao

    

    @Test
    fun check_return_true_and_data_returned() =
        runTest {
            configSharedPreferences.save(
                Config(
                    matricVigia = 19759,
                    idLocal = 1
                ).entityToSharedPreferencesModel()
            )
            rLocalFluxoDao.insertAll(
                listOf(
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 1,
                        idLocal = 1,
                        idFluxo = 1
                    ),
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 2,
                        idLocal = 1,
                        idFluxo = 2
                    )
                )
            )
            fluxoDao.insertAll(
                listOf(
                    FluxoRoomModel(
                        idFluxo = 1,
                        descrFluxo = "Mov. Equip. Próprio"
                    ),
                    FluxoRoomModel(
                        idFluxo = 2,
                        descrFluxo = "Mov. Equip. Visitante/Terceiro"
                    )
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                2,
                list.size
            )
        }

    @Test
    fun check_return_failure_if_not_have_data() =
        runTest {
            configSharedPreferences.save(
                Config(
                    matricVigia = 19759,
                    idLocal = 1
                ).entityToSharedPreferencesModel()
            )
            rLocalFluxoDao.insertAll(
                listOf(
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 1,
                        idLocal = 1,
                        idFluxo = 1
                    ),
                    RLocalFluxoRoomModel(
                        idRLocalFluxo = 2,
                        idLocal = 1,
                        idFluxo = 2
                    )
                )
            )
            fluxoDao.insertAll(
                listOf(
                    FluxoRoomModel(
                        idFluxo = 1,
                        descrFluxo = "Mov. Equip. Próprio"
                    )
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetFlowList -> IFluxoRepository.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException: Parameter specified as non-null is null: method br.com.usinasantafe.pcp.infra.models.room.stable.FluxoRoomModelKt.roomModelToEntity, parameter <this>",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

}



