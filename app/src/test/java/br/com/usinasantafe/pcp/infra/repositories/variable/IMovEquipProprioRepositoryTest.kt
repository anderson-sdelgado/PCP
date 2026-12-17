package br.com.usinasantafe.pcp.infra.repositories.variable

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprio
import br.com.usinasantafe.pcp.infra.datasource.room.variable.MovEquipProprioRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipProprioSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.datasource.retrofit.variable.MovEquipProprioRetrofitDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipProprioRetrofitModelInput
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipProprioRetrofitModelOutput
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipProprioRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipProprioSharedPreferencesModel
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class IMovEquipProprioRepositoryTest {

    private val movEquipProprioRoomDatasource = mock<MovEquipProprioRoomDatasource>()
    private val movEquipProprioSharedPreferencesDatasource =
        mock<MovEquipProprioSharedPreferencesDatasource>()
    private val movEquipProprioRetrofitDatasource = mock<MovEquipProprioRetrofitDatasource>()
    private val repository = IMovEquipProprioRepository(
        movEquipProprioSharedPreferencesDatasource,
        movEquipProprioRoomDatasource,
        movEquipProprioRetrofitDatasource
    )

    @Test
    fun `Check failure Datasource in MovEquipProprioRoomDatasource listOpen`() = runTest {
        whenever(
            movEquipProprioRoomDatasource.listOpen()
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.listOpen()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipProprioRepository.listOpen",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check failure success if have success in MovEquipProprioRoomDatasource listOpen`() =
        runTest {
            val movEquipProprioRoomModel = MovEquipProprioRoomModel(
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            val movEquipProprio = MovEquipProprio(
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = Date(1723213270250),
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            whenever(
                movEquipProprioRoomDatasource.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        movEquipProprioRoomModel
                    )
                )
            )
            val result = repository.listOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            val resultList = result.getOrNull()!!
            assertEquals(
                movEquipProprio,
                resultList[0]
            )
        }

    @Test
    fun `Check failure Datasource in MovEquipProprioRoomDatasource setClose`() = runTest {
        whenever(
            movEquipProprioRoomDatasource.setClose(1)
        ).thenReturn(
            Result.failure(
                Exception()
            )
        )
        val result = repository.setClose(1)
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IMovEquipProprioRepository.setClose",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check success if have success in MovEquipProprioRoomDatasource setClose`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setClose(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setClose(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check failure if have failure in MovEquipProprioSharedPreferencesDatasource start`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.start(TypeMovEquip.INPUT)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.start(TypeMovEquip.INPUT)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.start",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check success if MovEquipProprioSharedPreferencesDatasource start execute correctly`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.start(TypeMovEquip.INPUT)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.start(TypeMovEquip.INPUT)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check failure if have failure in MovEquipProprioSharedPreferencesDatasource setMatricColab FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setMatricColab(19759)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setMatricColab(
                matricColab = 19759,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(true, result.isFailure)
            assertEquals(
                "IMovEquipProprioRepository.setMatricColab",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check failure if have failure in MovEquipProprioSharedPreferencesDatasource setMatricColab FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setMatricColab(
                    matricColab = 19759,
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setMatricColab(
                matricColab = 19759,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setMatricColab",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return success if have MovEquipProprioSharedPreferencesDatasource setMatricColab execute correctly FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setMatricColab(19759)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setMatricColab(
                matricColab = 19759,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return success if have MovEquipProprioSharedPreferencesDatasource setMatricColab execute correctly FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setMatricColab(19759, 1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setMatricColab(
                matricColab = 19759,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check failure if have failure in MovEquipProprioSharedPreferencesDatasource setIdEquip FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setIdEquip(10)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setIdEquip(
                idEquip = 10,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setIdEquip",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check failure if have failure in MovEquipProprioSharedPreferencesDatasource setIdEquip FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setIdEquip(
                    idEquip = 10,
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setIdEquip(
                idEquip = 10,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setIdEquip",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return success if have MovEquipProprioSharedPreferencesDatasource setIdEquip execute correctly FlowApp ADD`() =
        runTest {
            whenever(movEquipProprioSharedPreferencesDatasource.setIdEquip(10)).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setIdEquip(
                idEquip = 10,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return success if have MovEquipProprioSharedPreferencesDatasource setIdEquip execute correctly FlowApp CHANGE`() =
        runTest {
            whenever(movEquipProprioRoomDatasource.setIdEquip(10, 1)).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setIdEquip(
                idEquip = 10,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check failure if have failure in MovEquipProprioSharedPreferencesDatasource setDestino FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setDestino("Teste")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setDestino(
                destino = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setDestino",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check failure if have failure in MovEquipProprioSharedPreferencesDatasource setDestino FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setDestino(
                    destino = "Teste",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setDestino(
                destino = "Teste",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setDestino",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return success if have MovEquipProprioSharedPreferencesDatasource setDestino execute correctly FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setDestino("Teste")
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setDestino(
                destino = "Teste",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return success if have MovEquipProprioSharedPreferencesDatasource setDestino execute correctly FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setDestino("Teste", 1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setDestino(
                destino = "Teste",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check failure if have failure in MovEquipProprioSharedPreferencesDatasource getTipoMov`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getTipoMovById()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.getTipoMovById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return tipoMov if have MovEquipProprioSharedPreferencesDatasource getTipoMov execute correctly`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(
                    MovEquipProprioSharedPreferencesModel(
                        tipoMovEquipProprio = TypeMovEquip.INPUT
                    )
                )
            )
            val result = repository.getTipoMovById()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                TypeMovEquip.INPUT,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipProprioSharedPreferencesDatasource setNotaFiscal FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setNotaFiscal(123456)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setNotaFiscal(
                notaFiscal = 123456,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setNotaFiscal",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipProprioSharedPreferencesDatasource setNotaFiscal FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setNotaFiscal(
                    notaFiscal =  123456,
                    id =1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setNotaFiscal(
                notaFiscal = 123456,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setNotaFiscal",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if MovEquipProprioSharedPreferencesDatasource setNotaFiscal execute correctly FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setNotaFiscal(123456)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setNotaFiscal(
                notaFiscal = 123456,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return true if MovEquipProprioSharedPreferencesDatasource setNotaFiscal execute correctly FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setNotaFiscal(123456, 1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setNotaFiscal(
                notaFiscal = 123456,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipProprioSharedPreferencesDatasource setObserv FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setObserv("TESTE OBSERV")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setObserv(
                observ = "TESTE OBSERV",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setObserv",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipProprioSharedPreferencesDatasource setObserv FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setObserv(
                    observ = "TESTE OBSERV",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setObserv(
                observ = "TESTE OBSERV",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setObserv",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if MovEquipProprioSharedPreferencesDatasource setObserv execute correctly FlowApp ADD`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setObserv("TESTE OBSERV")
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = "TESTE OBSERV",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return true if MovEquipProprioSharedPreferencesDatasource setObserv execute correctly FlowApp ADD and value is null`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.setObserv(null)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = null,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return true if MovEquipProprioSharedPreferencesDatasource setObserv execute correctly FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setObserv("TESTE OBSERV", 1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = "TESTE OBSERV",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return true if MovEquipProprioSharedPreferencesDatasource setObserv execute correctly FlowApp CHANGE and value is null`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setObserv(null, 1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = null,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have erros in MovEquipProprioSharedPreferencesDatasource get`() =
        runTest {
            whenever(
                movEquipProprioSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(19759, 1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have erros in MovEquipProprioSharedPreferencesDatasource save`() =
        runTest {
            val movEquipProprioSharedPreferencesModel = MovEquipProprioSharedPreferencesModel(
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = Date(1723213270250),
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
            )
            val movEquipProprioRoomModel = MovEquipProprioRoomModel(
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            whenever(
                movEquipProprioSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(
                    movEquipProprioSharedPreferencesModel
                )
            )
            whenever(
                movEquipProprioRoomDatasource.save(movEquipProprioRoomModel)
            ).thenReturn(
                Result.success(1L)
            )
            whenever(
                movEquipProprioSharedPreferencesDatasource.clean()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(19759, 1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Chech return failure if MovEquipProprioRepository save return zero`() =
        runTest {
            val movEquipProprioRoomModel = MovEquipProprioRoomModel(
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            val movEquipProprioSharedPreferencesModel = MovEquipProprioSharedPreferencesModel(
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = Date(1723213270250),
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
            )
            whenever(
                movEquipProprioSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(
                    movEquipProprioSharedPreferencesModel
                )
            )
            whenever(
                movEquipProprioRoomDatasource.save(movEquipProprioRoomModel)
            ).thenReturn(
                Result.success(0L)
            )
            val result = repository.save(19759, 1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.save -> Id is 0",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception: Id is 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return id if MovEquipProprioRepositoryImpl save execute successfully`() =
        runTest {
            val movEquipProprioRoomModel = MovEquipProprioRoomModel(
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            val movEquipProprioSharedPreferencesModel = MovEquipProprioSharedPreferencesModel(
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = Date(1723213270250),
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
            )
            whenever(
                movEquipProprioSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(
                    movEquipProprioSharedPreferencesModel
                )
            )
            whenever(
                movEquipProprioRoomDatasource.save(movEquipProprioRoomModel)
            ).thenReturn(
                Result.success(1L)
            )
            whenever(
                movEquipProprioSharedPreferencesDatasource.clean()
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.save(19759, 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                1,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipProprioRoomDatasource checkSend`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.hasSend()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.hasSend()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.hasSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `CheckSend - Check return false if not have MovEquipProprio to send`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.hasSend()
            ).thenReturn(
                Result.success(false)
            )
            val result = repository.hasSend()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                false,
                result.getOrNull()!!
            )
        }

    @Test
    fun `CheckSend - Check return true if have MovEquipProprio to send`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.hasSend()
            ).thenReturn(
                Result.success(true)
            )
            val result = repository.hasSend()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipProprioRoomDatasource listSend`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.listSend()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.listSend()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.listSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if MovEquipProprioRepository listSend execute successfully`() =
        runTest {
            val roomModel = MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            whenever(
                movEquipProprioRoomDatasource.listSend()
            ).thenReturn(
                Result.success(
                    listOf(
                        roomModel
                    )
                )
            )
            val result = repository.listSend()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                1,
                result.getOrNull()!![0].idMovEquipProprio
            )
            assertEquals(
                19759,
                result.getOrNull()!![0].matricColabMovEquipProprio
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipProprioRetrofitDatasource send`() =
        runTest {
            val retrofitModel = MovEquipProprioRetrofitModelOutput(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = 1,
                dthrMovEquipProprio = Date(1723213270250).dateToString(),
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                nroAparelhoMovEquipProprio = 16997417840L,
                movEquipProprioEquipSegList = emptyList(),
                movEquipProprioPassagList = emptyList(),
            )

            val entity = MovEquipProprio(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = Date(1723213270250),
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            val retrofitModelList = listOf(retrofitModel)
            val list = listOf(entity)
            val token = "123456"
            val number = 16997417840L
            whenever(
                movEquipProprioRetrofitDatasource.send(
                    retrofitModelList,
                    token
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.send(
                list = list,
                number = number,
                token = token
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.send",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if MovEquipProprioRepository send execute successfully`() =
        runTest {
            val movEquipProprioRetrofitModelOutput = MovEquipProprioRetrofitModelOutput(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = 1,
                dthrMovEquipProprio = Date(1723213270250).dateToString(),
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                nroAparelhoMovEquipProprio = 16997417840L,
                movEquipProprioEquipSegList = emptyList(),
                movEquipProprioPassagList = emptyList(),
            )
            val movEquipProprio = MovEquipProprio(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = Date(1723213270250),
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            val movEquipProprioRetrofitModelInput =
                MovEquipProprioRetrofitModelInput(
                    idMovEquipProprio = 1
                )
            val listRetrofitModelOutput =
                listOf(movEquipProprioRetrofitModelOutput)
            val listRetrofitModelInput =
                listOf(movEquipProprioRetrofitModelInput)
            val list = listOf(movEquipProprio)
            val token = "123456"
            val number = 16997417840L
            whenever(
                movEquipProprioRetrofitDatasource.send(
                    listRetrofitModelOutput,
                    token
                )
            ).thenReturn(
                Result.success(listRetrofitModelInput)
            )
            val result = repository.send(list, number, token)
            assertEquals(
                true,
                result.isSuccess
            )
            val listResult = result.getOrNull()!!
            assertEquals(
                1,
                listResult[0].idMovEquipProprio
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipProprioRoomDatasource setSent`() =
        runTest {
            val movEquipProprio =
                MovEquipProprio(
                    idMovEquipProprio = 1,
                )
            whenever(
                movEquipProprioRoomDatasource.setSent(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setSent(
                listOf(
                    movEquipProprio
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure with 2 elements if have error in MovEquipProprioRoomDatasource setSent`() =
        runTest {
            val movEquipProprio1 =
                MovEquipProprio(
                    idMovEquipProprio = 1,
                )
            val movEquipProprio2 =
                MovEquipProprio(
                    idMovEquipProprio = 2,
                )
            whenever(
                movEquipProprioRoomDatasource.setSent(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipProprioRoomDatasource.setSent(2)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setSent(
                listOf(
                    movEquipProprio1,
                    movEquipProprio2
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true with 2 elements if MovEquipProprioRoomDatasource setSent execute successfully`() =
        runTest {
            val movEquipProprio1 =
                MovEquipProprio(
                    idMovEquipProprio = 1,
                )
            val movEquipProprio2 =
                MovEquipProprio(
                    idMovEquipProprio = 2,
                )
            whenever(
                movEquipProprioRoomDatasource.setSent(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipProprioRoomDatasource.setSent(2)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setSent(
                listOf(
                    movEquipProprio1,
                    movEquipProprio2
                )
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipProprioRoomDatasource get`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.getById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return model if MovEquipProprioRepository get execute successfully`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(
                    MovEquipProprioRoomModel(
                        idMovEquipProprio = 1,
                        matricVigiaMovEquipProprio = 19759,
                        idLocalMovEquipProprio = 1,
                        tipoMovEquipProprio = TypeMovEquip.INPUT,
                        dthrMovEquipProprio = 1723213270250,
                        idEquipMovEquipProprio = 1,
                        matricColabMovEquipProprio = 19759,
                        destinoMovEquipProprio = "TESTE DESTINO",
                        notaFiscalMovEquipProprio = 123456789,
                        observMovEquipProprio = "TESTE OBSERV",
                        statusMovEquipProprio = StatusData.OPEN,
                        statusSendMovEquipProprio = StatusSend.SEND
                    )
                )
            )
            val result = repository.getById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val model = result.getOrNull()!!
            assertEquals(
                1,
                model.idMovEquipProprio
            )
            assertEquals(
                "TESTE DESTINO",
                model.destinoMovEquipProprio
            )
        }

    @Test
    fun `Check failure if have error in MovEquipProprioRoomDatasource GetDestino`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getDestinoById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.getDestinoById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return destino if MovEquipProprioRoomDatasource Get execute successfully`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(
                    MovEquipProprioRoomModel(
                        idMovEquipProprio = 1,
                        matricVigiaMovEquipProprio = 19759,
                        idLocalMovEquipProprio = 1,
                        tipoMovEquipProprio = TypeMovEquip.INPUT,
                        dthrMovEquipProprio = 1723213270250,
                        idEquipMovEquipProprio = 1,
                        matricColabMovEquipProprio = 19759,
                        destinoMovEquipProprio = "TESTE DESTINO",
                        notaFiscalMovEquipProprio = 123456789,
                        observMovEquipProprio = "TESTE OBSERV",
                        statusMovEquipProprio = StatusData.OPEN,
                        statusSendMovEquipProprio = StatusSend.SEND
                    )
                )
            )
            val result = repository.getDestinoById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "TESTE DESTINO",
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check failure if have error in MovEquipProprioRoomDatasource GetNotaFiscal`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getNotaFiscalById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.getNotaFiscalById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return Nota Fiscal if MovEquipProprioRoomDatasource Get execute successfully`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(
                    MovEquipProprioRoomModel(
                        idMovEquipProprio = 1,
                        matricVigiaMovEquipProprio = 19759,
                        idLocalMovEquipProprio = 1,
                        tipoMovEquipProprio = TypeMovEquip.INPUT,
                        dthrMovEquipProprio = 1723213270250,
                        idEquipMovEquipProprio = 1,
                        matricColabMovEquipProprio = 19759,
                        destinoMovEquipProprio = "TESTE DESTINO",
                        notaFiscalMovEquipProprio = 123456789,
                        observMovEquipProprio = "TESTE OBSERV",
                        statusMovEquipProprio = StatusData.OPEN,
                        statusSendMovEquipProprio = StatusSend.SEND
                    )
                )
            )
            val result = repository.getNotaFiscalById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                123456789,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return Nota Fiscal if MovEquipProprioRoomDatasource Get execute successfully and field is null`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(
                    MovEquipProprioRoomModel(
                        idMovEquipProprio = 1,
                        matricVigiaMovEquipProprio = 19759,
                        idLocalMovEquipProprio = 1,
                        tipoMovEquipProprio = TypeMovEquip.INPUT,
                        dthrMovEquipProprio = 1723213270250,
                        idEquipMovEquipProprio = 1,
                        matricColabMovEquipProprio = 19759,
                        destinoMovEquipProprio = "TESTE DESTINO",
                        notaFiscalMovEquipProprio = null,
                        observMovEquipProprio = "TESTE OBSERV",
                        statusMovEquipProprio = StatusData.OPEN,
                        statusSendMovEquipProprio = StatusSend.SEND
                    )
                )
            )
            val result = repository.getNotaFiscalById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                null,
                result.getOrNull()
            )
        }

    @Test
    fun `Check failure if have error in MovEquipProprioRoomDatasource GetObserv`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getObservById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.getObservById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return Observ if MovEquipProprioRoomDatasource Get execute successfully`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(
                    MovEquipProprioRoomModel(
                        idMovEquipProprio = 1,
                        matricVigiaMovEquipProprio = 19759,
                        idLocalMovEquipProprio = 1,
                        tipoMovEquipProprio = TypeMovEquip.INPUT,
                        dthrMovEquipProprio = 1723213270250,
                        idEquipMovEquipProprio = 1,
                        matricColabMovEquipProprio = 19759,
                        destinoMovEquipProprio = "TESTE DESTINO",
                        notaFiscalMovEquipProprio = 123456789,
                        observMovEquipProprio = "TESTE OBSERV",
                        statusMovEquipProprio = StatusData.OPEN,
                        statusSendMovEquipProprio = StatusSend.SEND
                    )
                )
            )
            val result = repository.getObservById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "TESTE OBSERV",
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return Observ if MovEquipProprioRoomDatasource Get execute successfully and field is null`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(
                    MovEquipProprioRoomModel(
                        idMovEquipProprio = 1,
                        matricVigiaMovEquipProprio = 19759,
                        idLocalMovEquipProprio = 1,
                        tipoMovEquipProprio = TypeMovEquip.INPUT,
                        dthrMovEquipProprio = 1723213270250,
                        idEquipMovEquipProprio = 1,
                        matricColabMovEquipProprio = 19759,
                        destinoMovEquipProprio = "TESTE DESTINO",
                        notaFiscalMovEquipProprio = null,
                        observMovEquipProprio = null,
                        statusMovEquipProprio = StatusData.OPEN,
                        statusSendMovEquipProprio = StatusSend.SEND
                    )
                )
            )
            val result = repository.getObservById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                null,
                result.getOrNull()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipProprioSharedPreferencesDatasource setSend`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setSend(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setSend(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.setSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if MovEquipProprioSharedPreferencesDatasource setSend execute successfully`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.setSend(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setSend(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have error in movEquipProprioRoomDatasource deleteById`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.deleteById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.deleteById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.deleteById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in movEquipProprioRoomDatasource delete`() =
        runTest {
            val model = MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = null,
                observMovEquipProprio = null,
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(model)
            )
            whenever(
                movEquipProprioRoomDatasource.deleteById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.deleteById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.deleteById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if MovEquipProprioRepository delete execute successfully`() =
        runTest {
            val model = MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = null,
                observMovEquipProprio = null,
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SEND
            )
            whenever(
                movEquipProprioRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(model)
            )
            whenever(
                movEquipProprioRoomDatasource.deleteById(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.deleteById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipProprioRoomDatasource listSent`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.listSent()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.listSent()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.listSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if MovEquipProprioRepository listSent execute successfully`() =
        runTest {
            val roomModel = MovEquipProprioRoomModel(
                idMovEquipProprio = 1,
                matricVigiaMovEquipProprio = 19759,
                idLocalMovEquipProprio = 1,
                tipoMovEquipProprio = TypeMovEquip.INPUT,
                dthrMovEquipProprio = 1723213270250,
                idEquipMovEquipProprio = 1,
                matricColabMovEquipProprio = 19759,
                destinoMovEquipProprio = "TESTE DESTINO",
                notaFiscalMovEquipProprio = 123456789,
                observMovEquipProprio = "TESTE OBSERV",
                statusMovEquipProprio = StatusData.OPEN,
                statusSendMovEquipProprio = StatusSend.SENT
            )
            whenever(
                movEquipProprioRoomDatasource.listSent()
            ).thenReturn(
                Result.success(
                    listOf(
                        roomModel
                    )
                )
            )
            val result = repository.listSent()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            val model = list[0]
            assertEquals(
                1,
                model.idMovEquipProprio
            )
            assertEquals(
                19759,
                model.matricColabMovEquipProprio
            )
            assertEquals(
                StatusSend.SENT,
                model.statusSendMovEquipProprio
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipProprioRoomDatasource checkOpen`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.hasOpen()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.hasOpen()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipProprioRepository.hasOpen",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `CheckOpen - Check return false if not have MovEquipProprio to open`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.hasOpen()
            ).thenReturn(
                Result.success(false)
            )
            val result = repository.hasOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                false,
                result.getOrNull()!!
            )
        }

    @Test
    fun `CheckSend - Check return true if have MovEquipProprio to open`() =
        runTest {
            whenever(
                movEquipProprioRoomDatasource.hasOpen()
            ).thenReturn(
                Result.success(true)
            )
            val result = repository.hasOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
        }

    @Test
    fun `listFoto ADD - returns failure from SharedPreferences datasource`() = runTest {
        whenever(movEquipProprioSharedPreferencesDatasource.listFoto()).thenReturn(
            resultFailure(
                "IMovEquipProprioSharedPreferencesDatasource.listFoto",
                "-",
                Exception()
            )
        )

        val result = repository.listFoto(FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipProprioRepository.listFoto -> IMovEquipProprioSharedPreferencesDatasource.listFoto",
            result.exceptionOrNull()!!.message
        )
        assertEquals("java.lang.Exception", result.exceptionOrNull()!!.cause.toString())
    }

    @Test
    fun `listFoto ADD - returns photos from SharedPreferences datasource`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipProprioSharedPreferencesDatasource.listFoto())
            .thenReturn(Result.success(fotos))

        val result = repository.listFoto(FlowApp.ADD, 17)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `listFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipProprioRoomDatasource.listFoto(17)).thenReturn(
            resultFailure(
                "IMovEquipProprioRoomDatasource.listFoto",
                "-",
                Exception()
            )
        )

        val result = repository.listFoto(FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipProprioRepository.listFoto -> IMovEquipProprioRoomDatasource.listFoto",
            result.exceptionOrNull()!!.message
        )
        assertEquals("java.lang.Exception", result.exceptionOrNull()!!.cause.toString())
    }

    @Test
    fun `listFoto CHANGE - returns photos from Room datasource for requested movement`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipProprioRoomDatasource.listFoto(17)).thenReturn(Result.success(fotos))

        val result = repository.listFoto(FlowApp.CHANGE, 17)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `addFoto ADD - returns failure from SharedPreferences datasource`() = runTest {
        whenever(movEquipProprioSharedPreferencesDatasource.addFoto("foto-1")).thenReturn(
            resultFailure(
                "IMovEquipProprioSharedPreferencesDatasource.addFoto",
                "-",
                Exception()
            )
        )

        val result = repository.addFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipProprioRepository.addFoto -> IMovEquipProprioSharedPreferencesDatasource.addFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `addFoto ADD - returns success from SharedPreferences datasource`() = runTest {
        whenever(movEquipProprioSharedPreferencesDatasource.addFoto("foto-1"))
            .thenReturn(Result.success(Unit))

        val result = repository.addFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `addFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipProprioRoomDatasource.addFoto("foto-1", 17)).thenReturn(
            resultFailure(
                "IMovEquipProprioRoomDatasource.addFoto",
                "-",
                Exception()
            )
        )

        val result = repository.addFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipProprioRepository.addFoto -> IMovEquipProprioRoomDatasource.addFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `addFoto CHANGE - returns success from Room datasource`() = runTest {
        whenever(movEquipProprioRoomDatasource.addFoto("foto-1", 17)).thenReturn(Result.success(Unit))

        val result = repository.addFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `removeFoto ADD - returns failure from SharedPreferences datasource`() = runTest {
        whenever(movEquipProprioSharedPreferencesDatasource.removeFoto("foto-1")).thenReturn(
            resultFailure(
                "IMovEquipProprioSharedPreferencesDatasource.removeFoto",
                "-",
                Exception()
            )
        )

        val result = repository.removeFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipProprioRepository.removeFoto -> IMovEquipProprioSharedPreferencesDatasource.removeFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `removeFoto ADD - returns success from SharedPreferences datasource`() = runTest {
        whenever(movEquipProprioSharedPreferencesDatasource.removeFoto("foto-1"))
            .thenReturn(Result.success(Unit))

        val result = repository.removeFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `removeFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipProprioRoomDatasource.removeFoto("foto-1", 17)).thenReturn(
            resultFailure(
                "IMovEquipProprioRoomDatasource.removeFoto",
                "-",
                Exception()
            )
        )

        val result = repository.removeFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipProprioRepository.removeFoto -> IMovEquipProprioRoomDatasource.removeFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `removeFoto CHANGE - returns success from Room datasource`() = runTest {
        whenever(movEquipProprioRoomDatasource.removeFoto("foto-1", 17)).thenReturn(Result.success(Unit))

        val result = repository.removeFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isSuccess)
    }

}