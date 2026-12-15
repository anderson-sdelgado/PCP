package br.com.usinasantafe.pcp.presenter.proprio.notafiscal

import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.ConfigSharedPreferencesDatasource
import br.com.usinasantafe.pcp.external.room.dao.stable.*
import org.junit.Before
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import androidx.compose.ui.test.junit4.v2.createComposeRule
import org.junit.Rule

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





