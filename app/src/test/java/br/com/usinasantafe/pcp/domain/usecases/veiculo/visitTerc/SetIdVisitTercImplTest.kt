package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeOcupante
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class SetIdVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val movEquipVisitTercPassagRepository = mock<MovEquipVisitTercPassagRepository>()
    private val terceiroRepository = mock<TerceiroRepository>()
    private val visitanteRepository = mock<VisitanteRepository>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val usecase = ISetIdVisitTerc(
        movEquipVisitTercRepository,
        movEquipVisitTercPassagRepository,
        terceiroRepository,
        visitanteRepository,
        startProcessSendData
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository GetTypeVisitTerc`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdVisitTerc -> IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in VisitanteRepository GetId`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    TypeVisitTerc.VISITANTE
                )
            )
            whenever(
                visitanteRepository.getIdByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                resultFailure(
                    "IVisitanteRepository.getIdByCpf",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdVisitTerc -> IVisitanteRepository.getIdByCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in TerceiroRepository GetId`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    TypeVisitTerc.TERCEIRO
                )
            )
            whenever(
                terceiroRepository.getIdByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                resultFailure(
                    "ITerceiroRepository.getIdByCpf",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdVisitTerc -> ITerceiroRepository.getIdByCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository SetIdVisitTerc`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    TypeVisitTerc.TERCEIRO
                )
            )
            whenever(
                terceiroRepository.getIdByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercRepository.setIdVisitTerc(
                    idVisitTerc = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.setIdVisitTerc",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdVisitTerc -> IMovEquipVisitTercRepository.setIdVisitTerc",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercPassagRepository Add`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    TypeVisitTerc.VISITANTE
                )
            )
            whenever(
                visitanteRepository.getIdByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercPassagRepository.add(
                    idVisitTerc = 1,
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
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdVisitTerc -> IMovEquipVisitTercPassagRepository.add",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository setSend`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(
                    TypeVisitTerc.VISITANTE
                )
            )
            whenever(
                visitanteRepository.getIdByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercPassagRepository.add(
                    idVisitTerc = 1,
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipVisitTercRepository.setSend(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.setSend",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.CHANGE,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetIdVisitTerc -> IMovEquipVisitTercRepository.setSend",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if SetIdVisitTercImpl execute successfully MOTORISTA`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    TypeVisitTerc.TERCEIRO
                )
            )
            whenever(
                terceiroRepository.getIdByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercRepository.setIdVisitTerc(
                    idVisitTerc = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

    @Test
    fun `Check return true if SetIdVisitTercImpl execute successfully PASSAGEIRO`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    TypeVisitTerc.VISITANTE
                )
            )
            whenever(
                visitanteRepository.getIdByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercPassagRepository.add(
                    idVisitTerc = 1,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 0
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

    @Test
    fun `Check return true if SetIdVisitTercImpl execute successfully PASSAGEIRO and FlowApp CHANGE`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(
                    TypeVisitTerc.VISITANTE
                )
            )
            whenever(
                visitanteRepository.getIdByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success(1)
            )
            whenever(
                movEquipVisitTercPassagRepository.add(
                    idVisitTerc = 1,
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipVisitTercRepository.setSend(
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.CHANGE,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }
}