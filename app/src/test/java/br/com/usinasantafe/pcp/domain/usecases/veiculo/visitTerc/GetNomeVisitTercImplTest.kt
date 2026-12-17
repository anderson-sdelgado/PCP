package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class GetNomeVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val terceiroRepository = mock<TerceiroRepository>()
    private val visitanteRepository = mock<VisitanteRepository>()
    private val usecase = IGetNomeVisitTerc(
        movEquipVisitTercRepository = movEquipVisitTercRepository,
        terceiroRepository = terceiroRepository,
        visitanteRepository = visitanteRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository GetTypeVisitTerc`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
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
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetNomeVisitTerc -> IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in VisitanteRepository GetNome`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(TypeVisitTerc.VISITANTE)
            )
            whenever(
                visitanteRepository.getNomeByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                resultFailure(
                    "IVisitanteRepository.getNomeByCpf",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetNomeVisitTerc -> IVisitanteRepository.getNomeByCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in TerceiroRepository GetNome`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(TypeVisitTerc.TERCEIRO)
            )
            whenever(
                terceiroRepository.getNomeByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                resultFailure(
                    "ITerceiroRepository.getNomeByCpf",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetNomeVisitTerc -> ITerceiroRepository.getNomeByCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in VisitanteRepository GetEmpresas`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(TypeVisitTerc.VISITANTE)
            )
            whenever(
                visitanteRepository.getNomeByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success("Visitante")
            )
            whenever(
                visitanteRepository.getEmpresasByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                resultFailure(
                    "IVisitanteRepository.getEmpresasByCpf",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetNomeVisitTerc -> IVisitanteRepository.getEmpresasByCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in TerceiroRepository GetEmpresas`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(TypeVisitTerc.TERCEIRO)
            )
            whenever(
                terceiroRepository.getNomeByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success("Terceiro")
            )
            whenever(
                terceiroRepository.getEmpresasByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                resultFailure(
                    "ITerceiroRepository.getEmpresasByCpf",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetNomeVisitTerc -> ITerceiroRepository.getEmpresasByCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if GetNomeVisitTercImpl execute successfully Visitante`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(TypeVisitTerc.VISITANTE)
            )
            whenever(
                visitanteRepository.getNomeByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success("Visitante")
            )
            whenever(
                visitanteRepository.getEmpresasByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success("Empresas")
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
            val model = result.getOrNull()!!
            assertEquals(
                "VISITANTE",
                model.tipo
            )
            assertEquals(
                "Visitante",
                model.nome
            )
            assertEquals(
                "Empresas",
                model.empresa
            )
        }

    @Test
    fun `Check return failure if GetNomeVisitTercImpl execute successfully Terceiro`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getTypeVisitTercByFlowAndId(
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(TypeVisitTerc.TERCEIRO)
            )
            whenever(
                terceiroRepository.getNomeByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success("Terceiro")
            )
            whenever(
                terceiroRepository.getEmpresasByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success("Empresas")
            )
            val result = usecase(
                cpf = "123.456.789-00",
                flowApp = FlowApp.CHANGE,
                id = 1
            )
            assertTrue(result.isSuccess)
            val model = result.getOrNull()!!
            assertEquals(
                "TERCEIRO",
                model.tipo
            )
            assertEquals(
                "Terceiro",
                model.nome
            )
            assertEquals(
                "Empresas",
                model.empresa
            )
        }

}