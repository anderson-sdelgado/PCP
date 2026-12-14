package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc
import org.junit.Rule
import javax.inject.Inject
import dagger.hilt.android.testing.HiltAndroidTest
import dagger.hilt.android.testing.HiltAndroidRule
import br.com.usinasantafe.pcp.di.TestBaseUrl

import br.com.usinasantafe.pcp.external.room.dao.stable.TerceiroDao
import br.com.usinasantafe.pcp.external.room.dao.stable.VisitanteDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercDao
import br.com.usinasantafe.pcp.external.room.dao.variable.MovEquipVisitTercPassagDao
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercPassagSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.room.stable.TerceiroRoomModel
import br.com.usinasantafe.pcp.infra.models.room.stable.VisitanteRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercPassagRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipVisitTercSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@HiltAndroidTest
class IGetPassagVisitTercListTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Before
    fun setup() {
        hiltRule.inject()
    }
    @Inject
    lateinit var usecase: GetPassagVisitTercList
    @Inject
    lateinit var movEquipVisitTercPassagSharedPreferencesDatasource: MovEquipVisitTercPassagSharedPreferencesDatasource
    @Inject
    lateinit var movEquipVisitTercSharedPreferencesDatasource: MovEquipVisitTercSharedPreferencesDatasource
    @Inject
    lateinit var visitanteDao: VisitanteDao
    @Inject
    lateinit var terceiroDao: TerceiroDao
    @Inject
    lateinit var movEquipVisitTercPassagDao: MovEquipVisitTercPassagDao
    @Inject
    lateinit var movEquipVisitTercDao: MovEquipVisitTercDao

    

    @Test
    fun check_return_list_empty_if_not_have_data() =
        runTest {
            val result = usecase(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                0,
                list.size
            )
        }

    @Test
    fun check_return_failure_if_have_passag_but_not_have_type_visit_terc_and_flow_add() =
        runTest {
            movEquipVisitTercPassagSharedPreferencesDatasource.add(10)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(20)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(30)
            val result = usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> IMovEquipVisitTercRepository.getTypeVisitTerc -> IMovEquipVisitTercSharedPreferencesDatasource.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_passag_and_have_type_visit_but_not_have_visit_and_flow_add() =
        runTest {
            movEquipVisitTercPassagSharedPreferencesDatasource.add(10)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(20)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(30)
            movEquipVisitTercSharedPreferencesDatasource.save(
                MovEquipVisitTercSharedPreferencesModel(
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE
                )
            )
            val result = usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> IVisitanteRepository.getCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_passag_and_have_type_visit_terc_but_not_have_all_visit_and_flow_add() =
        runTest {
            movEquipVisitTercPassagSharedPreferencesDatasource.add(10)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(20)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(30)
            movEquipVisitTercSharedPreferencesDatasource.save(
                MovEquipVisitTercSharedPreferencesModel(
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE
                )
            )
            visitanteDao.insertAll(
                listOf(
                    VisitanteRoomModel(
                        idVisitante = 10,
                        cpfVisitante = "123.456.789-00",
                        nomeVisitante = "Visitante 1",
                        empresaVisitante = "Empresa 1"
                    ),
                    VisitanteRoomModel(
                        idVisitante = 20,
                        cpfVisitante = "123.456.789-00",
                        nomeVisitante = "Visitante 2",
                        empresaVisitante = "Empresa 2"
                    )
                )
            )
            val result = usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> IVisitanteRepository.getCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_list_if_get_passag_execute_successfully_and_flow_add_and_visit() =
        runTest {
            movEquipVisitTercPassagSharedPreferencesDatasource.add(10)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(20)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(30)
            movEquipVisitTercSharedPreferencesDatasource.save(
                MovEquipVisitTercSharedPreferencesModel(
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE
                )
            )
            visitanteDao.insertAll(
                listOf(
                    VisitanteRoomModel(
                        idVisitante = 10,
                        cpfVisitante = "123.456.789-01",
                        nomeVisitante = "Visitante 1",
                        empresaVisitante = "Empresa 1"
                    ),
                    VisitanteRoomModel(
                        idVisitante = 20,
                        cpfVisitante = "123.456.789-02",
                        nomeVisitante = "Visitante 2",
                        empresaVisitante = "Empresa 2"
                    ),
                    VisitanteRoomModel(
                        idVisitante = 30,
                        cpfVisitante = "123.456.789-03",
                        nomeVisitante = "Visitante 3",
                        empresaVisitante = "Empresa 3"
                    )
                )
            )
            val result = usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                3,
                list.size
            )
            assertEquals(
                10,
                list[0].id
            )
            assertEquals(
                20,
                list[1].id
            )
            assertEquals(
                "Visitante 1",
                list[0].nome
            )
            assertEquals(
                "123.456.789-03",
                list[2].cpf
            )
        }

    @Test
    fun check_return_failure_if_have_passag_and_have_type_terc_visit_but_not_have_terc_and_flow_add() =
        runTest {
            movEquipVisitTercPassagSharedPreferencesDatasource.add(10)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(20)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(30)
            movEquipVisitTercSharedPreferencesDatasource.save(
                MovEquipVisitTercSharedPreferencesModel(
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO
                )
            )
            val result = usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> ITerceiroRepository.getCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.IndexOutOfBoundsException: Index: 0, Size: 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_passag_and_have_type_visit_terc_but_not_have_all_terc_and_flow_add() =
        runTest {
            movEquipVisitTercPassagSharedPreferencesDatasource.add(10)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(20)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(30)
            movEquipVisitTercSharedPreferencesDatasource.save(
                MovEquipVisitTercSharedPreferencesModel(
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO
                )
            )
            terceiroDao.insertAll(
                listOf(
                    TerceiroRoomModel(
                        idTerceiro = 10,
                        idBDTerceiro = 10,
                        cpfTerceiro = "123.456.789-00",
                        nomeTerceiro = "Terceiro 1",
                        empresaTerceiro = "Empresa 1"
                    ),
                    TerceiroRoomModel(
                        idTerceiro = 20,
                        idBDTerceiro = 20,
                        cpfTerceiro = "123.456.789-00",
                        nomeTerceiro = "Terceiro 2",
                        empresaTerceiro = "Empresa 2"
                    )
                )
            )
            val result = usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> ITerceiroRepository.getCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.IndexOutOfBoundsException: Index: 0, Size: 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_list_if_get_passag_execute_successfully_and_flow_add_and_terc() =
        runTest {
            movEquipVisitTercPassagSharedPreferencesDatasource.add(10)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(20)
            movEquipVisitTercPassagSharedPreferencesDatasource.add(30)
            movEquipVisitTercSharedPreferencesDatasource.save(
                MovEquipVisitTercSharedPreferencesModel(
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE
                )
            )
            visitanteDao.insertAll(
                listOf(
                    VisitanteRoomModel(
                        idVisitante = 10,
                        cpfVisitante = "123.456.789-01",
                        nomeVisitante = "Visitante 1",
                        empresaVisitante = "Empresa 1"
                    ),
                    VisitanteRoomModel(
                        idVisitante = 20,
                        cpfVisitante = "123.456.789-02",
                        nomeVisitante = "Visitante 2",
                        empresaVisitante = "Empresa 2"
                    ),
                    VisitanteRoomModel(
                        idVisitante = 30,
                        cpfVisitante = "123.456.789-03",
                        nomeVisitante = "Visitante 3",
                        empresaVisitante = "Empresa 3"
                    )
                )
            )
            val result = usecase(
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                3,
                list.size
            )
            assertEquals(
                10,
                list[0].id
            )
            assertEquals(
                20,
                list[1].id
            )
            assertEquals(
                "Visitante 1",
                list[0].nome
            )
            assertEquals(
                "123.456.789-03",
                list[2].cpf
            )
        }

    @Test
    fun check_return_failure_if_have_passag_but_not_have_type_visit_terc_and_flow_change() =
        runTest {
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 2,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 3,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                )
            )
            val result = usecase(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_passag_and_have_type_visit_but_not_have_visit_and_flow_change() =
        runTest {
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 2,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 3,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                )
            )
            movEquipVisitTercDao.insert(
                MovEquipVisitTercRoomModel(
                    idMovEquipVisitTerc = 1,
                    nroMatricVigiaMovEquipVisitTerc = 19759,
                    idLocalMovEquipVisitTerc = 1,
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    idVisitTercMovEquipVisitTerc = 1000,
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                    dthrMovEquipVisitTerc = 1723213270250,
                    veiculoMovEquipVisitTerc = "VEICULO TESTE",
                    placaMovEquipVisitTerc = "PLACA TESTE",
                    destinoMovEquipVisitTerc = "DESTINO TESTE",
                    observMovEquipVisitTerc = "OBSERV TESTE",
                    statusMovEquipVisitTerc = StatusData.OPEN,
                    statusSendMovEquipVisitTerc = StatusSend.SEND,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
            val result = usecase(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> IVisitanteRepository.getCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_passag_and_have_type_visit_terc_but_not_have_all_visit_and_flow_change() =
        runTest {
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 2,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 3,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                )
            )
            movEquipVisitTercDao.insert(
                MovEquipVisitTercRoomModel(
                    idMovEquipVisitTerc = 1,
                    nroMatricVigiaMovEquipVisitTerc = 19759,
                    idLocalMovEquipVisitTerc = 1,
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    idVisitTercMovEquipVisitTerc = 1000,
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                    dthrMovEquipVisitTerc = 1723213270250,
                    veiculoMovEquipVisitTerc = "VEICULO TESTE",
                    placaMovEquipVisitTerc = "PLACA TESTE",
                    destinoMovEquipVisitTerc = "DESTINO TESTE",
                    observMovEquipVisitTerc = "OBSERV TESTE",
                    statusMovEquipVisitTerc = StatusData.OPEN,
                    statusSendMovEquipVisitTerc = StatusSend.SEND,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
            visitanteDao.insertAll(
                listOf(
                    VisitanteRoomModel(
                        idVisitante = 10,
                        cpfVisitante = "123.456.789-00",
                        nomeVisitante = "Visitante 1",
                        empresaVisitante = "Empresa 1"
                    ),
                    VisitanteRoomModel(
                        idVisitante = 20,
                        cpfVisitante = "123.456.789-00",
                        nomeVisitante = "Visitante 2",
                        empresaVisitante = "Empresa 2"
                    )
                )
            )
            val result = usecase(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> IVisitanteRepository.getCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.NullPointerException",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_list_if_get_passag_execute_successfully_and_flow_change_and_visit() =
        runTest {
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 2,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 3,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                )
            )
            movEquipVisitTercDao.insert(
                MovEquipVisitTercRoomModel(
                    idMovEquipVisitTerc = 1,
                    nroMatricVigiaMovEquipVisitTerc = 19759,
                    idLocalMovEquipVisitTerc = 1,
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    idVisitTercMovEquipVisitTerc = 1000,
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                    dthrMovEquipVisitTerc = 1723213270250,
                    veiculoMovEquipVisitTerc = "VEICULO TESTE",
                    placaMovEquipVisitTerc = "PLACA TESTE",
                    destinoMovEquipVisitTerc = "DESTINO TESTE",
                    observMovEquipVisitTerc = "OBSERV TESTE",
                    statusMovEquipVisitTerc = StatusData.OPEN,
                    statusSendMovEquipVisitTerc = StatusSend.SEND,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
            visitanteDao.insertAll(
                listOf(
                    VisitanteRoomModel(
                        idVisitante = 10,
                        cpfVisitante = "123.456.789-01",
                        nomeVisitante = "Visitante 1",
                        empresaVisitante = "Empresa 1"
                    ),
                    VisitanteRoomModel(
                        idVisitante = 20,
                        cpfVisitante = "123.456.789-02",
                        nomeVisitante = "Visitante 2",
                        empresaVisitante = "Empresa 2"
                    ),
                    VisitanteRoomModel(
                        idVisitante = 30,
                        cpfVisitante = "123.456.789-03",
                        nomeVisitante = "Visitante 3",
                        empresaVisitante = "Empresa 3"
                    )
                )
            )
            val result = usecase(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                3,
                list.size
            )
            assertEquals(
                10,
                list[0].id
            )
            assertEquals(
                20,
                list[1].id
            )
            assertEquals(
                "Visitante 1",
                list[0].nome
            )
            assertEquals(
                "123.456.789-03",
                list[2].cpf
            )
        }

    @Test
    fun check_return_failure_if_have_passag_and_have_type_terc_visit_but_not_have_terc_and_flow_change() =
        runTest {
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 2,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 3,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                )
            )
            movEquipVisitTercDao.insert(
                MovEquipVisitTercRoomModel(
                    idMovEquipVisitTerc = 1,
                    nroMatricVigiaMovEquipVisitTerc = 19759,
                    idLocalMovEquipVisitTerc = 1,
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    idVisitTercMovEquipVisitTerc = 1000,
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                    dthrMovEquipVisitTerc = 1723213270250,
                    veiculoMovEquipVisitTerc = "VEICULO TESTE",
                    placaMovEquipVisitTerc = "PLACA TESTE",
                    destinoMovEquipVisitTerc = "DESTINO TESTE",
                    observMovEquipVisitTerc = "OBSERV TESTE",
                    statusMovEquipVisitTerc = StatusData.OPEN,
                    statusSendMovEquipVisitTerc = StatusSend.SEND,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
            val result = usecase(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> ITerceiroRepository.getCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.IndexOutOfBoundsException: Index: 0, Size: 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_failure_if_have_passag_and_have_type_visit_terc_but_not_have_all_terc_and_flow_change() =
        runTest {
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 2,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 3,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                )
            )
            movEquipVisitTercDao.insert(
                MovEquipVisitTercRoomModel(
                    idMovEquipVisitTerc = 1,
                    nroMatricVigiaMovEquipVisitTerc = 19759,
                    idLocalMovEquipVisitTerc = 1,
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    idVisitTercMovEquipVisitTerc = 1000,
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                    dthrMovEquipVisitTerc = 1723213270250,
                    veiculoMovEquipVisitTerc = "VEICULO TESTE",
                    placaMovEquipVisitTerc = "PLACA TESTE",
                    destinoMovEquipVisitTerc = "DESTINO TESTE",
                    observMovEquipVisitTerc = "OBSERV TESTE",
                    statusMovEquipVisitTerc = StatusData.OPEN,
                    statusSendMovEquipVisitTerc = StatusSend.SEND,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
            terceiroDao.insertAll(
                listOf(
                    TerceiroRoomModel(
                        idTerceiro = 10,
                        idBDTerceiro = 10,
                        cpfTerceiro = "123.456.789-00",
                        nomeTerceiro = "Terceiro 1",
                        empresaTerceiro = "Empresa 1"
                    ),
                    TerceiroRoomModel(
                        idTerceiro = 20,
                        idBDTerceiro = 20,
                        cpfTerceiro = "123.456.789-00",
                        nomeTerceiro = "Terceiro 2",
                        empresaTerceiro = "Empresa 2"
                    )
                )
            )
            val result = usecase(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> ITerceiroRepository.getCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.IndexOutOfBoundsException: Index: 0, Size: 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun check_return_list_if_get_passag_execute_successfully_and_flow_change_and_terc() =
        runTest {
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 1,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 10
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 2,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 20
                )
            )
            movEquipVisitTercPassagDao.insert(
                MovEquipVisitTercPassagRoomModel(
                    idMovEquipVisitTercPassag = 3,
                    idMovEquipVisitTerc = 1,
                    idVisitTerc = 30
                )
            )
            movEquipVisitTercDao.insert(
                MovEquipVisitTercRoomModel(
                    idMovEquipVisitTerc = 1,
                    nroMatricVigiaMovEquipVisitTerc = 19759,
                    idLocalMovEquipVisitTerc = 1,
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    idVisitTercMovEquipVisitTerc = 1000,
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                    dthrMovEquipVisitTerc = 1723213270250,
                    veiculoMovEquipVisitTerc = "VEICULO TESTE",
                    placaMovEquipVisitTerc = "PLACA TESTE",
                    destinoMovEquipVisitTerc = "DESTINO TESTE",
                    observMovEquipVisitTerc = "OBSERV TESTE",
                    statusMovEquipVisitTerc = StatusData.OPEN,
                    statusSendMovEquipVisitTerc = StatusSend.SEND,
                    statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                )
            )
            terceiroDao.insertAll(
                listOf(
                    TerceiroRoomModel(
                        idTerceiro = 10,
                        idBDTerceiro = 10,
                        cpfTerceiro = "123.456.789-01",
                        nomeTerceiro = "Terceiro 1",
                        empresaTerceiro = "Empresa 1"
                    ),
                    TerceiroRoomModel(
                        idTerceiro = 20,
                        idBDTerceiro = 20,
                        cpfTerceiro = "123.456.789-02",
                        nomeTerceiro = "Terceiro 2",
                        empresaTerceiro = "Empresa 2"
                    ),
                    TerceiroRoomModel(
                        idTerceiro = 30,
                        idBDTerceiro = 30,
                        cpfTerceiro = "123.456.789-03",
                        nomeTerceiro = "Terceiro 3",
                        empresaTerceiro = "Empresa 3"
                    )
                )
            )
            val result = usecase(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                3,
                list.size
            )
            assertEquals(
                10,
                list[0].id
            )
            assertEquals(
                20,
                list[1].id
            )
            assertEquals(
                "Terceiro 1",
                list[0].nome
            )
            assertEquals(
                "123.456.789-03",
                list[2].cpf
            )
        }

}



