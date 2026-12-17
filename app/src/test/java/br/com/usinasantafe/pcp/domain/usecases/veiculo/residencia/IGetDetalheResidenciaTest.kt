package br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusForeigner
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date

class IGetDetalheResidenciaTest {

    private val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
    private val usecase = IGetDetalheResidencia(
        movEquipResidenciaRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipResidenciaRepository Get`() =
        runTest {
            whenever(
                movEquipResidenciaRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipResidenciaRepository.getById",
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
                "IGetDetalheResidencia -> IMovEquipResidenciaRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return model if GetDetalheResidenciaImpl execute successfully Observ null`() =
        runTest {
            val model = MovEquipResidencia(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 1000,
                idLocalMovEquipResidencia = 1000,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            whenever(
                movEquipResidenciaRepository.getById(1)
            ).thenReturn(
                Result.success(model)
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val detalhe = result.getOrNull()!!
            assertEquals(
                "09/08/2024 11:21",
                detalhe.dthr
            )
            assertEquals(
                "ENTRADA",
                detalhe.tipoMov
            )
            assertEquals(
                "VEICULO TESTE",
                detalhe.veiculo
            )
            assertEquals(
                "PLACA TESTE",
                detalhe.placa
            )
            assertEquals(
                "MOTORISTA TESTE",
                detalhe.motorista
            )
            assertEquals(
                null,
                detalhe.observ
            )
        }

    @Test
    fun `Check return model if GetDetalheResidenciaImpl execute successfully`() =
        runTest {
            val model = MovEquipResidencia(
                idMovEquipResidencia = 1,
                matricVigiaMovEquipResidencia = 1000,
                idLocalMovEquipResidencia = 1000,
                tipoMovEquipResidencia = TypeMovEquip.INPUT,
                dthrMovEquipResidencia = Date(1723213270250),
                motoristaMovEquipResidencia = "MOTORISTA TESTE",
                veiculoMovEquipResidencia = "VEICULO TESTE",
                placaMovEquipResidencia = "PLACA TESTE",
                observMovEquipResidencia = "OBSERVACAO TESTE",
                statusMovEquipResidencia = StatusData.OPEN,
                statusSendMovEquipResidencia = StatusSend.SEND,
                statusMovEquipForeignerResidencia = StatusForeigner.INSIDE,
            )
            val movEquipResidenciaRepository = mock<MovEquipResidenciaRepository>()
            whenever(
                movEquipResidenciaRepository.getById(1)
            ).thenReturn(
                Result.success(model)
            )
            val usecase = IGetDetalheResidencia(
                movEquipResidenciaRepository
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val detalhe = result.getOrNull()!!
            assertEquals(
                "09/08/2024 11:21",
                detalhe.dthr
            )
            assertEquals(
                "ENTRADA",
                detalhe.tipoMov
            )
            assertEquals(
                "VEICULO TESTE",
                detalhe.veiculo
            )
            assertEquals(
                "PLACA TESTE",
                detalhe.placa
            )
            assertEquals(
                "MOTORISTA TESTE",
                detalhe.motorista
            )
            assertEquals(
                "OBSERVACAO TESTE",
                detalhe.observ
            )
        }
}