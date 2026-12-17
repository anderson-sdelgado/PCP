package br.com.usinasantafe.pcp.infra.repositories.variable

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTerc
import br.com.usinasantafe.pcp.infra.datasource.retrofit.variable.MovEquipVisitTercRetrofitDatasource
import br.com.usinasantafe.pcp.infra.datasource.room.variable.MovEquipVisitTercRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovEquipVisitTercSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipVisitTercRetrofitModelInput
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipVisitTercRetrofitModelOutput
import br.com.usinasantafe.pcp.infra.models.room.variable.MovEquipVisitTercRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.entityToRoomModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovEquipVisitTercSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.sharedPreferencesModelToEntity
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.dateToString
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class IMovEquipVisitTercRepositoryTest {

    private val movEquipVisitTercSharedPreferencesDatasource = mock<MovEquipVisitTercSharedPreferencesDatasource>()
    private val movEquipVisitTercRoomDatasource = mock<MovEquipVisitTercRoomDatasource>()
    private val movEquipVisitTercRetrofitDatasource = mock<MovEquipVisitTercRetrofitDatasource>()
    private val repository = IMovEquipVisitTercRepository(
        movEquipVisitTercSharedPreferencesDatasource,
        movEquipVisitTercRoomDatasource,
        movEquipVisitTercRetrofitDatasource
    )

    @Test
    fun `Check return failure Datasource in MovEquipVisitTercRoomDatasource listOpen`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.listOpen()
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
                "IMovEquipVisitTercRepository.listOpen",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if have success in MovEquipVisitTercRoomDatasource listOpen`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE",
                placaMovEquipVisitTerc = "TESTE",
                destinoMovEquipVisitTerc = "TESTE",
                observMovEquipVisitTerc = "TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            val movEquipVisitTerc = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "TESTE",
                placaMovEquipVisitTerc = "TESTE",
                destinoMovEquipVisitTerc = "TESTE",
                observMovEquipVisitTerc = "TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeignerVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        movEquipVisitTercRoomModel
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
                movEquipVisitTerc,
                resultList[0]
            )
        }

    @Test
    fun `Check return failure Datasource in MovEquipVisitTercRoomDatasource setClose`() = runTest {
        whenever(
            movEquipVisitTercRoomDatasource.setClose(1)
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
            "IMovEquipVisitTercRepository.setClose",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `Check return true if have success in MovEquipVisitTercRoomDatasource setClose`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setClose(1)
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
    fun `Get - Check return failure if have error in MovEquipVisitTercRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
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
                "IMovEquipVisitTercRepository.getById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Get - Check return entity if Get execute successfully`() = runTest {
        val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
            idMovEquipVisitTerc = 1,
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = 1723213270250,
            veiculoMovEquipVisitTerc = "TESTE",
            placaMovEquipVisitTerc = "TESTE",
            destinoMovEquipVisitTerc = "TESTE",
            observMovEquipVisitTerc = "TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
        )
        val movEquipVisitTerc = MovEquipVisitTerc(
            idMovEquipVisitTerc = 1,
            nroMatricVigiaMovEquipVisitTerc = 19759,
            idLocalMovEquipVisitTerc = 1,
            tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
            idVisitTercMovEquipVisitTerc = 1000,
            tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
            dthrMovEquipVisitTerc = Date(1723213270250),
            veiculoMovEquipVisitTerc = "TESTE",
            placaMovEquipVisitTerc = "TESTE",
            destinoMovEquipVisitTerc = "TESTE",
            observMovEquipVisitTerc = "TESTE",
            statusMovEquipVisitTerc = StatusData.OPEN,
            statusSendMovEquipVisitTerc = StatusSend.SEND,
            statusMovEquipForeignerVisitTerc = StatusForeigner.INSIDE,
        )
        whenever(
            movEquipVisitTercRoomDatasource.getById(1)
        ).thenReturn(
            Result.success(
                movEquipVisitTercRoomModel
            )
        )
        val result = repository.getById(1)
        assertEquals(
            true,
            result.isSuccess
        )
        val resultEntity = result.getOrNull()!!
        assertEquals(
            movEquipVisitTerc,
            resultEntity
        )
    }

    @Test
    fun `GetDestino - Check return failure if have error in MovEquipVisitTercRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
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
                "IMovEquipVisitTercRepository.getDestinoById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `GetDestino - Check return true if MovEquipVisitTercRoomDatasource Get execute successfully`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE VEICULO",
                placaMovEquipVisitTerc = "TESTE PLACA",
                destinoMovEquipVisitTerc = "TESTE DESTINO",
                observMovEquipVisitTerc = "TESTE OBSERV",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipVisitTercRoomModel)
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
    fun `GetIdVisitTerc - Check return failure if have error in MovEquipVisitTercRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getIdVisitTercById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.getIdVisitTercById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `GetIdVisitTerc - Check return true if MovEquipVisitTercRoomDatasource Get execute successfully`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE VEICULO",
                placaMovEquipVisitTerc = "TESTE PLACA",
                destinoMovEquipVisitTerc = "TESTE DESTINO",
                observMovEquipVisitTerc = "TESTE OBSERV",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipVisitTercRoomModel)
            )
            val result = repository.getIdVisitTercById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                1000,
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetObserv - Check return failure if have error in MovEquipVisitTercRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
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
                "IMovEquipVisitTercRepository.getObservById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `GetObserv - Check return true if MovEquipVisitTercRoomDatasource Get execute successfully`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE VEICULO",
                placaMovEquipVisitTerc = "TESTE PLACA",
                destinoMovEquipVisitTerc = "TESTE DESTINO",
                observMovEquipVisitTerc = "TESTE OBSERV",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipVisitTercRoomModel)
            )
            val result = repository.getObservById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "TESTE OBSERV",
                result.getOrNull()
            )
        }

    @Test
    fun `GetPlaca - Check return failure if have error in MovEquipVisitTercRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getPlacaById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.getPlacaById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `GetPlaca - Check return true if MovEquipVisitTercRoomDatasource Get execute successfully`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE VEICULO",
                placaMovEquipVisitTerc = "TESTE PLACA",
                destinoMovEquipVisitTerc = "TESTE DESTINO",
                observMovEquipVisitTerc = "TESTE OBSERV",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipVisitTercRoomModel)
            )
            val result = repository.getPlacaById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "TESTE PLACA",
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetTypeVisitTerc - ADD - Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource Get`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getTypeVisitTercByFlowAndId(
                FlowApp.ADD,
                1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `GetTypeVisitTerc - ADD - Check return type if MovEquipVisitTercSharedPreferencesDatasource Get execute successfully`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(
                    MovEquipVisitTercSharedPreferencesModel(
                        tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO
                    )
                )
            )
            val result = repository.getTypeVisitTercByFlowAndId(
                FlowApp.ADD,
                1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                TypeVisitTerc.TERCEIRO,
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetTypeVisitTerc - CHANGE - Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource Get`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getTypeVisitTercByFlowAndId(
                FlowApp.CHANGE,
                1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `GetTypeVisitTerc - CHANGE - Check return true if MovEquipVisitTercSharedPreferencesDatasource Get execute successfully`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(
                    MovEquipVisitTercRoomModel(
                        idMovEquipVisitTerc = 1,
                        nroMatricVigiaMovEquipVisitTerc = 19759,
                        idLocalMovEquipVisitTerc = 1,
                        tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                        idVisitTercMovEquipVisitTerc = 1000,
                        tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                        dthrMovEquipVisitTerc = 1723213270250,
                        veiculoMovEquipVisitTerc = "TESTE",
                        placaMovEquipVisitTerc = "TESTE",
                        destinoMovEquipVisitTerc = "TESTE",
                        observMovEquipVisitTerc = "TESTE",
                        statusMovEquipVisitTerc = StatusData.OPEN,
                        statusSendMovEquipVisitTerc = StatusSend.SEND,
                        statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
                    )
                )
            )
            val result = repository.getTypeVisitTercByFlowAndId(
                FlowApp.CHANGE,
                1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                TypeVisitTerc.VISITANTE,
                result.getOrNull()!!
            )
        }

    @Test
    fun `GetVeiculo - Check return failure if have error in MovEquipVisitTercRoomDatasource Get`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.getVeiculoById(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.getVeiculoById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `GetVeiculo - Check return true if MovEquipVisitTercRoomDatasource Get execute successfully`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE VEICULO",
                placaMovEquipVisitTerc = "TESTE PLACA",
                destinoMovEquipVisitTerc = "TESTE DESTINO",
                observMovEquipVisitTerc = "TESTE OBSERV",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(movEquipVisitTercRoomModel)
            )
            val result = repository.getVeiculoById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "TESTE VEICULO",
                result.getOrNull()!!
            )
        }

    @Test
    fun `Check failure failure if have error in MovEquipVisitTercRoomDatasource listInputOpen`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.listInside()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.listInside()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.listInside",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list empty if listOpenInput execute successfully and list is empty`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.listInside()
            ).thenReturn(
                Result.success(listOf())
            )
            val result = repository.listInside()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!.isEmpty()
            )
        }

    @Test
    fun `Check return list if listOpenInput execute successfully`() =
        runTest {
            val movEquipVisitTercRoomModel = MovEquipVisitTercRoomModel(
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
            whenever(
                movEquipVisitTercRoomDatasource.listInside()
            ).thenReturn(
                Result.success(
                    listOf(movEquipVisitTercRoomModel)
                )
            )
            val result = repository.listInside()
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.getOrNull()!!.isNotEmpty()
            )
            assertEquals(
                1,
                result.getOrNull()!!.size
            )
            val model = result.getOrNull()!![0]
            assertEquals(
                1,
                model.idMovEquipVisitTerc
            )
            assertEquals(
                "VEICULO TESTE",
                model.veiculoMovEquipVisitTerc
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource save`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRoomDatasource Save`() =
        runTest {
            val modelSharedPreferences = MovEquipVisitTercSharedPreferencesModel(
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(modelSharedPreferences)
            )
            val modelRoom =
                modelSharedPreferences.sharedPreferencesModelToEntity()
                    .entityToRoomModel(
                        matricVigia = 19759,
                        idLocal = 1
                    )
            whenever(
                movEquipVisitTercRoomDatasource.save(modelRoom)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource Clear`() =
        runTest {
            val modelSharedPreferences = MovEquipVisitTercSharedPreferencesModel(
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(modelSharedPreferences)
            )
            val modelRoom =
                modelSharedPreferences.sharedPreferencesModelToEntity()
                    .entityToRoomModel(
                        matricVigia = 19759,
                        idLocal = 1
                    )
            whenever(
                movEquipVisitTercRoomDatasource.save(modelRoom)
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.clear()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in id is 0`() =
        runTest {
            val modelSharedPreferences = MovEquipVisitTercSharedPreferencesModel(
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(modelSharedPreferences)
            )
            val modelRoom =
                modelSharedPreferences.sharedPreferencesModelToEntity()
                    .entityToRoomModel(
                        matricVigia = 19759,
                        idLocal = 1
                    )
            whenever(
                movEquipVisitTercRoomDatasource.save(modelRoom)
            ).thenReturn(
                Result.success(0)
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.clear()
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.save -> Id is 0",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception: Id is 0",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if Save execute successfully`() =
        runTest {
            val modelSharedPreferences = MovEquipVisitTercSharedPreferencesModel(
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(modelSharedPreferences)
            )
            val modelRoom =
                modelSharedPreferences.sharedPreferencesModelToEntity()
                    .entityToRoomModel(
                        matricVigia = 19759,
                        idLocal = 1
                    )
            whenever(
                movEquipVisitTercRoomDatasource.save(modelRoom)
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.clear()
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.save(
                matricVigia = 19759,
                idLocal = 1
            )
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
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource setDestino - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setDestino("DESTINO TESTE")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setDestino(
                destino = "DESTINO TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setDestino",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRoomDatasource setDestino - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setDestino(
                    destino = "DESTINO TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setDestino(
                destino = "DESTINO TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setDestino",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetDestino execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setDestino("DESTINO TESTE")
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setDestino(
                destino = "DESTINO TESTE",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()
            )
        }

    @Test
    fun `Check return true if SetDestino execute successfully - FlowApp CHANCE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setDestino(
                    destino = "DESTINO TESTE",
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setDestino(
                destino = "DESTINO TESTE",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                Unit,
                result.getOrNull()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource setIdVisitTerc - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setIdVisitTerc(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setIdVisitTerc(
                idVisitTerc = 1,
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setIdVisitTerc",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRoomDatasource setIdVisitTerc - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setIdVisitTerc(
                    idVisitTerc = 1,
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setIdVisitTerc(
                idVisitTerc = 1,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setIdVisitTerc",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetIdVisitTerc execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setIdVisitTerc(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setIdVisitTerc(
                idVisitTerc = 1,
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
    fun `Check return true if SetIdVisitTerc execute successfully - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setIdVisitTerc(
                    idVisitTerc = 1,
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setIdVisitTerc(
                idVisitTerc = 1,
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
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource setObserv - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setObserv("Teste Observ")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setObserv(
                observ = "Teste Observ",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setObserv",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRoomDatasource setObserv - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setObserv(
                    observ = "Teste Observ",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setObserv(
                observ = "Teste Observ",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setObserv",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetObserv execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setObserv("Teste Observ")
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = "Teste Observ",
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
    fun `Check return true if SetObserv execute successfully - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setObserv(
                    observ = "Teste Observ",
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = "Teste Observ",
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
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource setPlaca - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setPlaca("Teste Placa")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setPlaca(
                placa = "Teste Placa",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setPlaca",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRoomDatasource setPlaca - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setPlaca(
                    placa = "Teste Placa",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setPlaca(
                placa = "Teste Placa",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setPlaca",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetPlaca execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setPlaca("Teste Placa")
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setPlaca(
                placa = "Teste Placa",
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
    fun `Check return true if SetPlaca execute successfully - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setPlaca(
                    placa = "Teste Placa",
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setPlaca(
                placa = "Teste Placa",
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
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource SetTipo`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(
                    typeVisitTerc = TypeVisitTerc.TERCEIRO
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setTipoVisitTerc(TypeVisitTerc.TERCEIRO)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setTipoVisitTerc",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetTipo execute successfully`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setTipoVisitTerc(
                    typeVisitTerc = TypeVisitTerc.TERCEIRO
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setTipoVisitTerc(TypeVisitTerc.TERCEIRO)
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
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource setVeiculo - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setVeiculo("Teste Veiculo")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setVeiculo(
                veiculo = "Teste Veiculo",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setVeiculo",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRoomDatasource setVeiculo - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setVeiculo(
                    veiculo = "Teste Veiculo",
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setVeiculo(
                veiculo = "Teste Veiculo",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setVeiculo",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if SetVeiculo execute successfully - FlowApp ADD`() =
        runTest {
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.setVeiculo("Teste Veiculo")
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setVeiculo(
                veiculo = "Teste Veiculo",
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
    fun `Check return true if SetVeiculo execute successfully - FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setVeiculo(
                    veiculo = "Teste Veiculo",
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setVeiculo(
                veiculo = "Teste Veiculo",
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
    fun `Check return failure if have error in MovEquipVisitTercSharedPreferencesDatasource start`() =
        runTest {
            val movEquipVisitTerc = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.OUTPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "TESTE",
                placaMovEquipVisitTerc = "TESTE",
                destinoMovEquipVisitTerc = "TESTE",
                observMovEquipVisitTerc = "TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeignerVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.save(
                    movEquipVisitTerc.sharedPreferencesModelToEntity()
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.start(movEquipVisitTerc)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.start",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if Start execute successfully`() =
        runTest {
            val movEquipVisitTerc = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.OUTPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "TESTE",
                placaMovEquipVisitTerc = "TESTE",
                destinoMovEquipVisitTerc = "TESTE",
                observMovEquipVisitTerc = "TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeignerVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercSharedPreferencesDatasource.save(
                    movEquipVisitTerc.sharedPreferencesModelToEntity()
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.start(movEquipVisitTerc)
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
    fun `Check return failure Datasource in MovEquipVisitTercRoomDatasource setOutside`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setOutside(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setOutside(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setOutside",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if have success in MovEquipVisitTercRoomDatasource setOutside`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.setOutside(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setOutside(1)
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
    fun `Check return failure if have errors in MovEquipVisitTercRoomDatasource checkSend`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.checkSend()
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
                "IMovEquipVisitTercRepository.hasSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `CheckSend - Check return false if not have MovEquipVisitTerc to send`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.checkSend()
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
    fun `CheckSend - Check return true if have MovEquipVisitTerc to send`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.checkSend()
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
    fun `Check return failure if have errors in MovEquipVisitTercRoomDatasource listSend`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.listSend()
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
                "IMovEquipVisitTercRepository.listSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if MovEquipVisitTercRepository listSend execute successfully`() =
        runTest {
            val roomModel = MovEquipVisitTercRoomModel(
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
            whenever(
                movEquipVisitTercRoomDatasource.listSend()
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
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            val entity = list[0]
            assertEquals(
                1,
                entity.idMovEquipVisitTerc
            )
            assertEquals(
                "PLACA TESTE",
                entity.placaMovEquipVisitTerc
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipProprioRetrofitDatasource send`() =
        runTest {
            val retrofitModel = MovEquipVisitTercRetrofitModelOutput(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT.ordinal + 1,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO.ordinal + 1,
                dthrMovEquipVisitTerc = Date(1723213270250).dateToString(),
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                nroAparelhoMovEquipVisitTerc = 16997417840L,
                movEquipVisitTercPassagList = emptyList(),
            )
            val entity = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeignerVisitTerc = StatusForeigner.INSIDE,
            )
            val retrofitModelList = listOf(retrofitModel)
            val list = listOf(entity)
            val token = "123456"
            val number = 16997417840L
            whenever(
                movEquipVisitTercRetrofitDatasource.send(
                    token = token,
                    list = retrofitModelList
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
                "IMovEquipVisitTercRepository.send",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if Send execute successfully`() =
        runTest {
            val retrofitModelOutput = MovEquipVisitTercRetrofitModelOutput(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT.ordinal + 1,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO.ordinal + 1,
                dthrMovEquipVisitTerc = Date(1723213270250).dateToString(),
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                nroAparelhoMovEquipVisitTerc = 16997417840L,
                movEquipVisitTercPassagList = emptyList(),
            )
            val entity = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = Date(1723213270250),
                veiculoMovEquipVisitTerc = "VEICULO TESTE",
                placaMovEquipVisitTerc = "PLACA TESTE",
                destinoMovEquipVisitTerc = "DESTINO TESTE",
                observMovEquipVisitTerc = "OBSERV TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeignerVisitTerc = StatusForeigner.INSIDE,
            )
            val retrofitModelInput = MovEquipVisitTercRetrofitModelInput(
                idMovEquipVisitTerc = 1,
            )
            val retrofitModelList = listOf(retrofitModelOutput)
            val entityList = listOf(entity)
            val token = "123456"
            val number = 16997417840L
            whenever(
                movEquipVisitTercRetrofitDatasource.send(
                    token = token,
                    list = retrofitModelList
                )
            ).thenReturn(
                Result.success(
                    listOf(retrofitModelInput)
                )
            )
            val result = repository.send(
                list = entityList,
                number = number,
                token = token
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.size
            )
            val entityRet = list[0]
            assertEquals(
                1,
                entityRet.idMovEquipVisitTerc
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRoomDatasource setSent`() =
        runTest {
            val movEquipVisitTerc =
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 1,
                )
            whenever(
                movEquipVisitTercRoomDatasource.setSent(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setSent(
                listOf(
                    movEquipVisitTerc
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure with 2 elements if have error in MovEquipVisitTercRoomDatasource setSent`() =
        runTest {
            val movEquipVisitTerc1 =
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 1,
                )
            val movEquipVisitTerc2 =
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 2,
                )
            whenever(
                movEquipVisitTercRoomDatasource.setSent(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipVisitTercRoomDatasource.setSent(2)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setSent(
                listOf(
                    movEquipVisitTerc1,
                    movEquipVisitTerc2
                )
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovEquipVisitTercRepository.setSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true with 2 elements if MovEquipVisitTercRoomDatasource setSent execute successfully`() =
        runTest {
            val movEquipVisitTerc1 =
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 1,
                )
            val movEquipVisitTerc2 =
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 2,
                )
            whenever(
                movEquipVisitTercRoomDatasource.setSent(1)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipVisitTercRoomDatasource.setSent(2)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setSent(
                listOf(
                    movEquipVisitTerc1,
                    movEquipVisitTerc2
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
    fun `Check return failure if have error in movEquipVisitTercRoomDatasource deleteById`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.deleteById(1)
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
                "IMovEquipVisitTercRepository.deleteById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return failure if have error in movEquipProprioRoomDatasource delete`() =
        runTest {
            val model = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE",
                placaMovEquipVisitTerc = "TESTE",
                destinoMovEquipVisitTerc = "TESTE",
                observMovEquipVisitTerc = "TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(model)
            )
            whenever(
                movEquipVisitTercRoomDatasource.deleteById(1)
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
                "IMovEquipVisitTercRepository.deleteById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return true if MovEquipVisitTercRepository delete execute successfully`() =
        runTest {
            val model = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE",
                placaMovEquipVisitTerc = "TESTE",
                destinoMovEquipVisitTerc = "TESTE",
                observMovEquipVisitTerc = "TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SEND,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(model)
            )
            whenever(
                movEquipVisitTercRoomDatasource.deleteById(1)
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
    fun `Check return failure if have errors in MovEquipVisitTercRoomDatasource listSent`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.listSent()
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
                "IMovEquipVisitTercRepository.listSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `Check return list if MovEquipVisitTercRepository listSent execute successfully`() =
        runTest {
            val roomModel = MovEquipVisitTercRoomModel(
                idMovEquipVisitTerc = 1,
                nroMatricVigiaMovEquipVisitTerc = 19759,
                idLocalMovEquipVisitTerc = 1,
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                idVisitTercMovEquipVisitTerc = 1000,
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                dthrMovEquipVisitTerc = 1723213270250,
                veiculoMovEquipVisitTerc = "TESTE",
                placaMovEquipVisitTerc = "TESTE",
                destinoMovEquipVisitTerc = "TESTE",
                observMovEquipVisitTerc = "TESTE",
                statusMovEquipVisitTerc = StatusData.OPEN,
                statusSendMovEquipVisitTerc = StatusSend.SENT,
                statusMovEquipForeigVisitTerc = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipVisitTercRoomDatasource.listSent()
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
                model.idMovEquipVisitTerc
            )
            assertEquals(
                1000,
                model.idVisitTercMovEquipVisitTerc
            )
            assertEquals(
                StatusSend.SENT,
                model.statusSendMovEquipVisitTerc
            )
        }

    @Test
    fun `Check return failure if have errors in MovEquipVisitTercRoomDatasource checkOpen`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.checkOpen()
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
                "IMovEquipVisitTercRepository.hasOpen",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `CheckOpen - Check return false if not have MovEquipVisitTerc to open`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.checkOpen()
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
    fun `CheckSend - Check return true if have MovEquipVisitTerc to open`() =
        runTest {
            whenever(
                movEquipVisitTercRoomDatasource.checkOpen()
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
        whenever(movEquipVisitTercSharedPreferencesDatasource.listFoto()).thenReturn(
            resultFailure(
                "IMovEquipVisitTercSharedPreferencesDatasource.listFoto",
                "-",
                Exception()
            )
        )

        val result = repository.listFoto(FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipVisitTercRepository.listFoto -> IMovEquipVisitTercSharedPreferencesDatasource.listFoto",
            result.exceptionOrNull()!!.message
        )
        assertEquals("java.lang.Exception", result.exceptionOrNull()!!.cause.toString())
    }

    @Test
    fun `listFoto ADD - returns photos from SharedPreferences datasource`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipVisitTercSharedPreferencesDatasource.listFoto())
            .thenReturn(Result.success(fotos))

        val result = repository.listFoto(FlowApp.ADD, 17)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `listFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipVisitTercRoomDatasource.listFoto(17)).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRoomDatasource.listFoto",
                "-",
                Exception()
            )
        )

        val result = repository.listFoto(FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipVisitTercRepository.listFoto -> IMovEquipVisitTercRoomDatasource.listFoto",
            result.exceptionOrNull()!!.message
        )
        assertEquals("java.lang.Exception", result.exceptionOrNull()!!.cause.toString())
    }

    @Test
    fun `listFoto CHANGE - returns photos from Room datasource for requested movement`() = runTest {
        val fotos = listOf("foto-1", "foto-2")
        whenever(movEquipVisitTercRoomDatasource.listFoto(17)).thenReturn(Result.success(fotos))

        val result = repository.listFoto(FlowApp.CHANGE, 17)

        assertEquals(fotos, result.getOrThrow())
    }

    @Test
    fun `addFoto ADD - returns failure from SharedPreferences datasource`() = runTest {
        whenever(movEquipVisitTercSharedPreferencesDatasource.addFoto("foto-1")).thenReturn(
            resultFailure(
                "IMovEquipVisitTercSharedPreferencesDatasource.addFoto",
                "-",
                Exception()
            )
        )

        val result = repository.addFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipVisitTercRepository.addFoto -> IMovEquipVisitTercSharedPreferencesDatasource.addFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `addFoto ADD - returns success from SharedPreferences datasource`() = runTest {
        whenever(movEquipVisitTercSharedPreferencesDatasource.addFoto("foto-1"))
            .thenReturn(Result.success(Unit))

        val result = repository.addFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `addFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipVisitTercRoomDatasource.addFoto("foto-1", 17)).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRoomDatasource.addFoto",
                "-",
                Exception()
            )
        )

        val result = repository.addFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipVisitTercRepository.addFoto -> IMovEquipVisitTercRoomDatasource.addFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `addFoto CHANGE - returns success from Room datasource`() = runTest {
        whenever(movEquipVisitTercRoomDatasource.addFoto("foto-1", 17)).thenReturn(Result.success(Unit))

        val result = repository.addFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `removeFoto ADD - returns failure from SharedPreferences datasource`() = runTest {
        whenever(movEquipVisitTercSharedPreferencesDatasource.removeFoto("foto-1")).thenReturn(
            resultFailure(
                "IMovEquipVisitTercSharedPreferencesDatasource.removeFoto",
                "-",
                Exception()
            )
        )

        val result = repository.removeFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipVisitTercRepository.removeFoto -> IMovEquipVisitTercSharedPreferencesDatasource.removeFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `removeFoto ADD - returns success from SharedPreferences datasource`() = runTest {
        whenever(movEquipVisitTercSharedPreferencesDatasource.removeFoto("foto-1"))
            .thenReturn(Result.success(Unit))

        val result = repository.removeFoto("foto-1", FlowApp.ADD, 17)

        assertEquals(true, result.isSuccess)
    }

    @Test
    fun `removeFoto CHANGE - returns failure from Room datasource`() = runTest {
        whenever(movEquipVisitTercRoomDatasource.removeFoto("foto-1", 17)).thenReturn(
            resultFailure(
                "IMovEquipVisitTercRoomDatasource.removeFoto",
                "-",
                Exception()
            )
        )

        val result = repository.removeFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isFailure)
        assertEquals(
            "IMovEquipVisitTercRepository.removeFoto -> IMovEquipVisitTercRoomDatasource.removeFoto",
            result.exceptionOrNull()!!.message
        )
    }

    @Test
    fun `removeFoto CHANGE - returns success from Room datasource`() = runTest {
        whenever(movEquipVisitTercRoomDatasource.removeFoto("foto-1", 17)).thenReturn(Result.success(Unit))

        val result = repository.removeFoto("foto-1", FlowApp.CHANGE, 17)

        assertEquals(true, result.isSuccess)
    }

}