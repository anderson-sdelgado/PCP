package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTerc
import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTercPassag
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date

class StartOutputMovEquipVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val movEquipVisitTercPassagRepository = mock<MovEquipVisitTercPassagRepository>()

    private val usecase = IStartOutputMovEquipVisitTerc(
        movEquipVisitTercRepository,
        movEquipVisitTercPassagRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository get`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.getById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartOutputMovEquipVisitTerc -> IMovEquipVisitTercRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository start`() =
        runTest {
            val movEquipVisitTerc = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                dthrMovEquipVisitTerc = Date(),
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                veiculoMovEquipVisitTerc = "GOL",
                placaMovEquipVisitTerc = "AAA-0000",
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTercMovEquipVisitTerc = 1,
                destinoMovEquipVisitTerc = "Teste Destino",
                observMovEquipVisitTerc = "Teste Observ"
            )
            whenever(
                movEquipVisitTercRepository.getById(1)
            ).thenReturn(
                Result.success(
                    movEquipVisitTerc
                )
            )
            movEquipVisitTerc.tipoMovEquipVisitTerc = TypeMovEquip.OUTPUT
            movEquipVisitTerc.dthrMovEquipVisitTerc = Date()
            movEquipVisitTerc.destinoMovEquipVisitTerc = null
            movEquipVisitTerc.statusMovEquipForeignerVisitTerc = StatusForeigner.OUTSIDE
            whenever(
                movEquipVisitTercRepository.start(movEquipVisitTerc)
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.start",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartOutputMovEquipVisitTerc -> IMovEquipVisitTercRepository.start",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in movEquipVisitTercPassagRepository list`() =
        runTest {
            val movEquipVisitTerc = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                dthrMovEquipVisitTerc = Date(),
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                veiculoMovEquipVisitTerc = "GOL",
                placaMovEquipVisitTerc = "AAA-0000",
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTercMovEquipVisitTerc = 1,
                destinoMovEquipVisitTerc = "Teste Destino",
                observMovEquipVisitTerc = "Teste Observ"
            )
            whenever(
                movEquipVisitTercRepository.getById(1)
            ).thenReturn(
                Result.success(
                    movEquipVisitTerc
                )
            )
            movEquipVisitTerc.tipoMovEquipVisitTerc = TypeMovEquip.OUTPUT
            movEquipVisitTerc.dthrMovEquipVisitTerc = Date()
            movEquipVisitTerc.destinoMovEquipVisitTerc = null
            movEquipVisitTerc.statusMovEquipForeignerVisitTerc = StatusForeigner.OUTSIDE
            whenever(
                movEquipVisitTercRepository.start(movEquipVisitTerc)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipVisitTercPassagRepository.list(
                    FlowApp.CHANGE,
                    1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercPassagRepository.list",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartOutputMovEquipVisitTerc -> IMovEquipVisitTercPassagRepository.list",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if StartOutputMovEquipVisitTerc execute successfully and list empty`() =
        runTest {
            val movEquipVisitTerc = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                dthrMovEquipVisitTerc = Date(),
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                veiculoMovEquipVisitTerc = "GOL",
                placaMovEquipVisitTerc = "AAA-0000",
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTercMovEquipVisitTerc = 1,
                destinoMovEquipVisitTerc = "Teste Destino",
                observMovEquipVisitTerc = "Teste Observ"
            )
            whenever(
                movEquipVisitTercRepository.getById(1)
            ).thenReturn(
                Result.success(
                    movEquipVisitTerc
                )
            )
            movEquipVisitTerc.tipoMovEquipVisitTerc = TypeMovEquip.OUTPUT
            movEquipVisitTerc.dthrMovEquipVisitTerc = Date()
            movEquipVisitTerc.destinoMovEquipVisitTerc = null
            movEquipVisitTerc.statusMovEquipForeignerVisitTerc = StatusForeigner.OUTSIDE
            whenever(
                movEquipVisitTercRepository.start(movEquipVisitTerc)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipVisitTercPassagRepository.list(
                    FlowApp.CHANGE,
                    1
                )
            ).thenReturn(
                Result.success(
                    emptyList()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

    @Test
    fun `Check return failure if have error in movEquipVisitTercPassagRepository add`() =
        runTest {
            val movEquipVisitTerc = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                dthrMovEquipVisitTerc = Date(),
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                veiculoMovEquipVisitTerc = "GOL",
                placaMovEquipVisitTerc = "AAA-0000",
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTercMovEquipVisitTerc = 1,
                destinoMovEquipVisitTerc = "Teste Destino",
                observMovEquipVisitTerc = "Teste Observ"
            )
            whenever(
                movEquipVisitTercRepository.getById(1)
            ).thenReturn(
                Result.success(
                    movEquipVisitTerc
                )
            )
            movEquipVisitTerc.tipoMovEquipVisitTerc = TypeMovEquip.OUTPUT
            movEquipVisitTerc.dthrMovEquipVisitTerc = Date()
            movEquipVisitTerc.destinoMovEquipVisitTerc = null
            movEquipVisitTerc.statusMovEquipForeignerVisitTerc = StatusForeigner.OUTSIDE
            whenever(
                movEquipVisitTercRepository.start(movEquipVisitTerc)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipVisitTercPassagRepository.list(
                    FlowApp.CHANGE,
                    1
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idMovEquipVisitTercPassag = 1,
                            idVisitTerc = 10,
                            idMovEquipVisitTerc = 1
                        )
                    )
                )
            )
            whenever(
                movEquipVisitTercPassagRepository.add(
                    idVisitTerc = 10,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercPassagRepository.add",
                    "-",
                    Exception()
                )
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IStartOutputMovEquipVisitTerc -> IMovEquipVisitTercPassagRepository.add",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if StartOutputMovEquipVisitTerc execute successfully`() =
        runTest {
            val movEquipVisitTerc = MovEquipVisitTerc(
                idMovEquipVisitTerc = 1,
                dthrMovEquipVisitTerc = Date(),
                tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                veiculoMovEquipVisitTerc = "GOL",
                placaMovEquipVisitTerc = "AAA-0000",
                tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTercMovEquipVisitTerc = 1,
                destinoMovEquipVisitTerc = "Teste Destino",
                observMovEquipVisitTerc = "Teste Observ"
            )
            whenever(
                movEquipVisitTercRepository.getById(1)
            ).thenReturn(
                Result.success(
                    movEquipVisitTerc
                )
            )
            movEquipVisitTerc.tipoMovEquipVisitTerc = TypeMovEquip.OUTPUT
            movEquipVisitTerc.dthrMovEquipVisitTerc = Date()
            movEquipVisitTerc.destinoMovEquipVisitTerc = null
            movEquipVisitTerc.statusMovEquipForeignerVisitTerc = StatusForeigner.OUTSIDE
            whenever(
                movEquipVisitTercRepository.start(movEquipVisitTerc)
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipVisitTercPassagRepository.list(
                    FlowApp.CHANGE,
                    1
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idMovEquipVisitTercPassag = 1,
                            idVisitTerc = 10,
                            idMovEquipVisitTerc = 1
                        )
                    )
                )
            )
            whenever(
                movEquipVisitTercPassagRepository.add(
                    idVisitTerc = 10,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }
}