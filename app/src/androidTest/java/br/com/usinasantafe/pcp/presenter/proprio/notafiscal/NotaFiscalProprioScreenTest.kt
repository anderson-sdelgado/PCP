package br.com.usinasantafe.pcp.presenter.proprio.notafiscal
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.entityToSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.ConfigSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.entityToRoomModel
import br.com.usinasantafe.pcp.external.room.dao.stable.*
import br.com.usinasantafe.pcp.presenter.view.veiculoProprio.notafiscal.*
import org.junit.Before
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class NotaFiscalProprioScreenTest {
    @Inject
    lateinit var configSharedPreferencesDatasource: ConfigSharedPreferencesDatasource
    @Inject
    lateinit var chaveDao: ChaveDao
    @Inject
    lateinit var colabDao: ColabDao
    @Inject
    lateinit var equipDao: EquipDao
    @Inject
    lateinit var fluxoDao: FluxoDao
    @Inject
    lateinit var localDao: LocalDao
    @Inject
    lateinit var localTrabDao: LocalTrabDao
    @Inject
    lateinit var rLocalFluxoDao: RLocalFluxoDao
    @Inject
    lateinit var terceiroDao: TerceiroDao
    @Inject
    lateinit var visitanteDao: VisitanteDao
    @get:Rule(order = 0)
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @get:Rule(order = 1)
    val composeTestRule = createComposeRule()

}





