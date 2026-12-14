package br.com.usinasantafe.pcp.infra.repositories.variable

import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.infra.datasource.retrofit.variable.MovChaveEquipRetrofitDatasource
import br.com.usinasantafe.pcp.infra.datasource.room.variable.MovChaveEquipRoomDatasource
import br.com.usinasantafe.pcp.infra.datasource.sharepreferences.MovChaveEquipSharedPreferencesDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovChaveEquipRetrofitModelInput
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.entityToRetrofitModelOutput
import br.com.usinasantafe.pcp.infra.models.room.variable.MovChaveEquipRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.entityToRoomModel
import br.com.usinasantafe.pcp.infra.models.room.variable.roomModelToEntity
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.MovChaveEquipSharedPreferencesModel
import br.com.usinasantafe.pcp.infra.models.sharedpreferences.sharedPreferencesModelToEntity
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovKey
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class IMovChaveEquipRepositoryTest {

    private val movChaveEquipRoomDatasource = mock<MovChaveEquipRoomDatasource>()
    private val movChaveEquipSharedPreferencesDatasource = mock<MovChaveEquipSharedPreferencesDatasource>()
    private val movChaveEquipRetrofitDatasource = mock<MovChaveEquipRetrofitDatasource>()
    private val repository = IMovChaveEquipRepository(
        movChaveEquipRoomDatasource,
        movChaveEquipSharedPreferencesDatasource,
        movChaveEquipRetrofitDatasource
    )

    @Test
    fun `listInside - Check return failure if have error in MovChaveEquipRoomDatasource listInside`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.listInside()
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
                "IMovChaveEquipRepository.listInside",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `listInside - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.listInside()
            ).thenReturn(
                Result.success(
                    listOf(
                        MovChaveEquipRoomModel(
                            idMovChaveEquip = 1,
                            matricVigiaMovChaveEquip = 19035,
                            idLocalMovChaveEquip = 1,
                            dthrMovChaveEquip = Date().time,
                            tipoMovChaveEquip = TypeMovKey.REMOVE,
                            idEquipMovChaveEquip = 1,
                            matricColabMovChaveEquip = 19759,
                            observMovChaveEquip = "OBSERV",
                            statusMovChaveEquip = StatusData.OPEN,
                            statusSendMovChaveEquip = StatusSend.SEND,
                            statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                            uuidMainMovChaveEquip = "UUID"
                        )
                    )
                )
            )
            val result = repository.listInside()
            assertEquals(
                true,
                result.isSuccess
            )
            val entityList = result.getOrNull()!!
            assertEquals(
                1,
                entityList.size
            )
            val entity = entityList[0]
            assertEquals(
                1,
                entity.idMovChaveEquip
            )
            assertEquals(
                19035,
                entity.matricVigiaMovChaveEquip
            )
            assertEquals(
                1,
                entity.idLocalMovChaveEquip
            )
        }

    @Test
    fun `setIdEquip - Check return failure if have error in MovChaveEquipSharePreferenceDatasource setIdEquip - ADD`() =
        runTest {
            whenever(
                movChaveEquipSharedPreferencesDatasource.setIdEquip(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setIdEquip(
                idEquip = 1,
                flowApp = FlowApp.ADD,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.setIdEquip",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setIdEquip - Check return correct if function execute successfully - ADD`() =
        runTest {
            whenever(
                movChaveEquipSharedPreferencesDatasource.setIdEquip(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setIdEquip(
                idEquip = 1,
                flowApp = FlowApp.ADD,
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
    fun `setMatricColab - Check return failure if have error in MovChaveEquipSharePreferenceDatasource setMatricColab - ADD`() =
        runTest {
            whenever(
                movChaveEquipSharedPreferencesDatasource.setMatricColab(19759)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setMatricColab(
                matricColab = 19759,
                flowApp = FlowApp.ADD,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.setMatricColab",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setMatricColab - Check return correct if function execute successfully - ADD`() =
        runTest {
            whenever(
                movChaveEquipSharedPreferencesDatasource.setMatricColab(19759)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setMatricColab(
                matricColab = 19759,
                flowApp = FlowApp.ADD,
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
    fun `setObserv - Check return failure if have error in MovChaveSharePreferenceDatasource setObserv - ADD`() =
        runTest {
            whenever(
                movChaveEquipSharedPreferencesDatasource.setObserv("OBSERV")
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setObserv(
                observ = "OBSERV",
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.setObserv",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setObserv - Check return correct if function execute successfully - ADD`() =
        runTest {
            whenever(
                movChaveEquipSharedPreferencesDatasource.setObserv("OBSERV")
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = "OBSERV",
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
    fun `save - Check return failure if have error in MovChaveEquipSharedPreferencesDatasource get`() =
        runTest {
            whenever(
                movChaveEquipSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19035,
                idLocal = 1,
                uuid = "UUID"
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `save - Check return failure if have error in MovChaveEquipRoomDatasource save`() =
        runTest {
            val sharedPreferencesModel = MovChaveEquipSharedPreferencesModel(
                dthrMovChaveEquip = Date(),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
            )
            whenever(
                movChaveEquipSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(sharedPreferencesModel)
            )
            whenever(
                movChaveEquipRoomDatasource.save(
                    sharedPreferencesModel
                        .sharedPreferencesModelToEntity()
                        .entityToRoomModel(
                            matricVigia = 19035,
                            idLocal = 1,
                            uuid = "UUID"
                        )
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19035,
                idLocal = 1,
                uuid = "UUID"
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `save - Check return failure if MovChaveEquipRoomDatasource save execute successfully but return zero`() =
        runTest {
            val sharedPreferencesModel = MovChaveEquipSharedPreferencesModel(
                dthrMovChaveEquip = Date(),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
            )
            whenever(
                movChaveEquipSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(sharedPreferencesModel)
            )
            whenever(
                movChaveEquipRoomDatasource.save(
                    sharedPreferencesModel
                        .sharedPreferencesModelToEntity()
                        .entityToRoomModel(
                            matricVigia = 19035,
                            idLocal = 1,
                            uuid = "UUID"
                        )
                )
            ).thenReturn(
                Result.success(0)
            )
            val result = repository.save(
                matricVigia = 19035,
                idLocal = 1,
                uuid = "UUID"
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.save -> Id is 0",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "Id is 0",
                result.exceptionOrNull()!!.cause!!.message
            )
        }

    @Test
    fun `save - Check return failure if have error in MovChaveEquipSharedPreferencesDatasource clean`() =
        runTest {
            val sharedPreferencesModel = MovChaveEquipSharedPreferencesModel(
                dthrMovChaveEquip = Date(),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
            )
            whenever(
                movChaveEquipSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(sharedPreferencesModel)
            )
            whenever(
                movChaveEquipRoomDatasource.save(
                    sharedPreferencesModel
                        .sharedPreferencesModelToEntity()
                        .entityToRoomModel(
                            matricVigia = 19035,
                            idLocal = 1,
                            uuid = "UUID"
                        )
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movChaveEquipSharedPreferencesDatasource.clean()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.save(
                matricVigia = 19035,
                idLocal = 1,
                uuid = "UUID"
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.save",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `save - Check return correct if function execute successfully`() =
        runTest {
            val sharedPreferencesModel = MovChaveEquipSharedPreferencesModel(
                dthrMovChaveEquip = Date(),
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
            )
            whenever(
                movChaveEquipSharedPreferencesDatasource.get()
            ).thenReturn(
                Result.success(sharedPreferencesModel)
            )
            whenever(
                movChaveEquipRoomDatasource.save(
                    sharedPreferencesModel
                        .sharedPreferencesModelToEntity()
                        .entityToRoomModel(
                            matricVigia = 19035,
                            idLocal = 1,
                            uuid = "UUID"
                        )
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movChaveEquipSharedPreferencesDatasource.clean()
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.save(
                matricVigia = 19035,
                idLocal = 1,
                uuid = "UUID"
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
    fun `get - Check return failure if have error in MovChaveEquipRoomDatasource get`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.getById(1)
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
                "IMovChaveEquipRepository.getById",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `get - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                matricVigiaMovChaveEquip = 19035,
                idLocalMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            whenever(
                movChaveEquipRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.getById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val entity = result.getOrNull()!!
            assertEquals(
                entity,
                roomModel.roomModelToEntity()
            )
            assertEquals(
                1,
                entity.idMovChaveEquip
            )
            assertEquals(
                19035,
                entity.matricVigiaMovChaveEquip
            )
        }

    @Test
    fun `start - Check return failure if have error in MovChaveEquipSharedPreferencesDatasource start`() =
        runTest {
            val entity = MovChaveEquip(
                idMovChaveEquip = 1,
                matricVigiaMovChaveEquip = 19035,
                idLocalMovChaveEquip = 1,
                dthrMovChaveEquip = Date(),
                tipoMovChaveEquip = TypeMovKey.REMOVE,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE
            )
            whenever(
                movChaveEquipSharedPreferencesDatasource.save(
                    entity.sharedPreferencesModelToEntity()
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.start(entity)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.start",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `start - Check return correct if function execute successfully`() =
        runTest {
            val entity = MovChaveEquip(
                idMovChaveEquip = 1,
                matricVigiaMovChaveEquip = 19035,
                idLocalMovChaveEquip = 1,
                dthrMovChaveEquip = Date(),
                tipoMovChaveEquip = TypeMovKey.REMOVE,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE
            )
            whenever(
                movChaveEquipSharedPreferencesDatasource.save(
                    entity.sharedPreferencesModelToEntity()
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.start(entity)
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
    fun `setOutside - Check return failure if have error in MovChaveEquipRoomDatasource setOutside`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setOutside(1)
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
                "IMovChaveEquipRepository.setOutside",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setOutside - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setOutside(1)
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
    fun `listOpen - Check return failure if have error in MovChaveEquipRoomDatasource listOpen`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.listOpen()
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
                "IMovChaveEquipRepository.listOpen",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `listOpen - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        MovChaveEquipRoomModel(
                            idMovChaveEquip = 1,
                            matricVigiaMovChaveEquip = 19035,
                            idLocalMovChaveEquip = 1,
                            dthrMovChaveEquip = Date().time,
                            tipoMovChaveEquip = TypeMovKey.RECEIPT,
                            idEquipMovChaveEquip = 1,
                            matricColabMovChaveEquip = 19759,
                            observMovChaveEquip = "OBSERV",
                            statusMovChaveEquip = StatusData.OPEN,
                            statusSendMovChaveEquip = StatusSend.SEND,
                            statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                            uuidMainMovChaveEquip = "UUID"
                        )
                    )
                )
            )
            val result = repository.listOpen()
            assertEquals(
                true,
                result.isSuccess
            )
            val entityList = result.getOrNull()!!
            assertEquals(
                1,
                entityList.size
            )
            val entity = entityList[0]
            assertEquals(
                1,
                entity.idMovChaveEquip
            )
            assertEquals(
                19035,
                entity.matricVigiaMovChaveEquip
            )
            assertEquals(
                1,
                entity.idLocalMovChaveEquip
            )
        }

    @Test
    fun `setClose - Check return failure if have error in MovChaveEquipRoomDatasource setClose`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setClose(1)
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
                "IMovChaveEquipRepository.setClose",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setClose - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setClose(1)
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
    fun `setIdEquip - Check return failure if have error in MovChaveEquipRoomDatasource setIdEquip - CHANGE`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setIdEquip(
                    idEquip = 1,
                    id = 1
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setIdEquip(
                idEquip = 1,
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.setIdEquip",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setIdEquip- Check return correct if function execute successfully - CHANGE`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setIdEquip(
                    idEquip = 1,
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setIdEquip(
                idEquip = 1,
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
    fun `getMatricColab - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                matricVigiaMovChaveEquip = 19035,
                idLocalMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            whenever(
                movChaveEquipRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.getMatricColabById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                19759,
                result.getOrNull()!!
            )
        }

    @Test
    fun `setMatricColab - Check return failure if have error in MovChaveEquipRoomDatasource setMatricColab - CHANGE`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setMatricColab(
                    matric = 19759,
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
                "IMovChaveEquipRepository.setMatricColab",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setMatricColab - Check return correct if function execute successfully - CHANGE`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setMatricColab(
                    matric = 19759,
                    id = 1
                )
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
    fun `setObserv - Check return failure if have error in MovChaveEquipRoomDatasource setObserv - CHANGE`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setObserv("OBSERV", 1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setObserv(
                observ = "OBSERV",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.setObserv",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setObserv - Check return correct if function execute successfully - CHANGE`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.setObserv("OBSERV", 1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setObserv(
                observ = "OBSERV",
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
    fun `getObserv - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                matricVigiaMovChaveEquip = 19035,
                idLocalMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            whenever(
                movChaveEquipRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.getObservById(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "OBSERV",
                result.getOrNull()!!
            )
        }

    @Test
    fun `getIdEquip - Check return correct if function execute successfully`() =
        runTest {
            val roomModel = MovChaveEquipRoomModel(
                idMovChaveEquip = 1,
                matricVigiaMovChaveEquip = 19035,
                idLocalMovChaveEquip = 1,
                dthrMovChaveEquip = Date().time,
                tipoMovChaveEquip = TypeMovKey.RECEIPT,
                idEquipMovChaveEquip = 1,
                matricColabMovChaveEquip = 19759,
                observMovChaveEquip = "OBSERV",
                statusMovChaveEquip = StatusData.OPEN,
                statusSendMovChaveEquip = StatusSend.SEND,
                statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                uuidMainMovChaveEquip = "UUID"
            )
            whenever(
                movChaveEquipRoomDatasource.getById(1)
            ).thenReturn(
                Result.success(roomModel)
            )
            val result = repository.getIdEquipById(1)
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
    fun `checkSend - Check return failure if have error in MovChaveEquipRoomDatasource checkSend`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.checkSend()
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
                "IMovChaveEquipRepository.hasSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `checkSend - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.checkSend()
            ).thenReturn(
                Result.success(true)
            )
            val result = repository.hasSend()
            assertEquals(
                true,
                result.getOrNull()!!
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
        }

    @Test
    fun `listSend - Check return failure if have error in MovChaveEquipRoomDatasource listSend`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.listSend()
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
                "IMovChaveEquipRepository.listSend",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `listSend - Check return correct if function execute successfully`() =
        runTest {
            val roomModelList = listOf(
                MovChaveEquipRoomModel(
                    idMovChaveEquip = 1,
                    matricVigiaMovChaveEquip = 19035,
                    idLocalMovChaveEquip = 1,
                    dthrMovChaveEquip = Date().time,
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            whenever(
                movChaveEquipRoomDatasource.listSend()
            ).thenReturn(
                Result.success(
                    roomModelList
                )
            )
            val result = repository.listSend()
            assertEquals(
                true,
                result.isSuccess
            )
            val entityList = result.getOrNull()!!
            assertEquals(
                1,
                entityList.size
            )
            val entity = entityList[0]
            assertEquals(
                1,
                entity.idMovChaveEquip
            )
        }

    @Test
    fun `send - Check return failure if have error in MovChaveRetrofitDatasource send`() =
        runTest {
            val entityList = listOf(
                MovChaveEquip(
                    idMovChaveEquip = 1,
                    matricVigiaMovChaveEquip = 19035,
                    idLocalMovChaveEquip = 1,
                    dthrMovChaveEquip = Date(),
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val retrofitModelOutputList = entityList.map {
                it.entityToRetrofitModelOutput(16997417840)
            }
            whenever(
                movChaveEquipRetrofitDatasource.send(
                    list = retrofitModelOutputList,
                    token = "TOKEN"
                )
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.send(
                list = entityList,
                number = 16997417840,
                token = "TOKEN"
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.send",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `send - Check return correct if function execute successfully`() =
        runTest {
            val entityOutputList = listOf(
                MovChaveEquip(
                    idMovChaveEquip = 1,
                    matricVigiaMovChaveEquip = 19035,
                    idLocalMovChaveEquip = 1,
                    dthrMovChaveEquip = Date(),
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    observMovChaveEquip = "OBSERV",
                    statusMovChaveEquip = StatusData.OPEN,
                    statusSendMovChaveEquip = StatusSend.SEND,
                    statusForeignerMovChaveEquip = StatusForeigner.INSIDE,
                    uuidMainMovChaveEquip = "UUID"
                )
            )
            val retrofitModelInputList = listOf(
                MovChaveEquipRetrofitModelInput(
                    idMovChaveEquip = 1,
                )
            )
            val retrofitModelOutputList = entityOutputList.map {
                it.entityToRetrofitModelOutput(16997417840)
            }
            whenever(
                movChaveEquipRetrofitDatasource.send(
                    list = retrofitModelOutputList,
                    token = "TOKEN"
                )
            ).thenReturn(
                Result.success(
                    retrofitModelInputList
                )
            )
            val result = repository.send(
                list = entityOutputList,
                number = 16997417840,
                token = "TOKEN"
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val entityList = result.getOrNull()!!
            assertEquals(
                1,
                entityList.size
            )
            val entity = entityList[0]
            assertEquals(
                1,
                entity.idMovChaveEquip
            )
        }

    @Test
    fun `setSent - Check return failure if have error in MovChaveEquipRepository setSent`() =
        runTest {
            val entityInputList = listOf(
                MovChaveEquip(
                    idMovChaveEquip = 1,
                )
            )
            whenever(
                movChaveEquipRoomDatasource.setSent(1)
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )
            val result = repository.setSent(entityInputList)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IMovChaveEquipRepository.setSent",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `setSent - Check return correct if function execute successfully`() =
        runTest {

            val entityInputList = listOf(
                MovChaveEquip(
                    idMovChaveEquip = 1,
                )
            )
            whenever(
                movChaveEquipRoomDatasource.setSent(1)
            ).thenReturn(
                Result.success(Unit)
            )
            val result = repository.setSent(entityInputList)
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
    fun `checkOpen - Check return failure if have error in MovChaveEquipRoomDatasource checkOpen`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.checkOpen()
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
                "IMovChaveEquipRepository.hasOpen",
                result.exceptionOrNull()!!.message
            )
        }

    @Test
    fun `checkOpen - Check return correct if function execute successfully`() =
        runTest {
            whenever(
                movChaveEquipRoomDatasource.checkOpen()
            ).thenReturn(
                Result.success(true)
            )
            val result = repository.hasOpen()
            assertEquals(
                true,
                result.getOrNull()!!
            )
            assertEquals(
                true,
                result.getOrNull()!!
            )
        }

}