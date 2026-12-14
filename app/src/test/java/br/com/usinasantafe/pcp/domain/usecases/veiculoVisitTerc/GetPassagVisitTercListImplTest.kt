package br.com.usinasantafe.pcp.domain.usecases.veiculoVisitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTercPassag
import br.com.usinasantafe.pcp.domain.repositories.stable.TerceiroRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.VisitanteRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class GetPassagVisitTercListImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val movEquipVisitTercPassagRepository = mock<MovEquipVisitTercPassagRepository>()
    private val terceiroRepository = mock<TerceiroRepository>()
    private val visitanteRepository = mock<VisitanteRepository>()
    private val usecase = IGetPassagVisitTercList(
        movEquipVisitTercRepository = movEquipVisitTercRepository,
        movEquipVisitTercPassagRepository = movEquipVisitTercPassagRepository,
        terceiroRepository = terceiroRepository,
        visitanteRepository = visitanteRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercPassagRepository list Visitante`() =
        runTest {
            whenever(
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercPassagRepository.list",
                    "-",
                    Exception()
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
                "IGetPassagVisitTercList -> IMovEquipVisitTercPassagRepository.list",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository GetTypeVisitTerc`() =
        runTest {
            whenever(
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idVisitTerc = 1
                        )
                    )
                )
            )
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
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> IMovEquipVisitTercRepository.getTypeVisitTercByFlowAndId",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in VisitanteRepository getCpf`() =
        runTest {
            whenever(
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idVisitTerc = 1
                        )
                    )
                )
            )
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
                visitanteRepository.getCpfById(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IVisitanteRepository.getCpfById",
                    "-",
                    Exception()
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
                "IGetPassagVisitTercList -> IVisitanteRepository.getCpfById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in VisitanteRepository getNome`() =
        runTest {
            whenever(
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idVisitTerc = 1
                        )
                    )
                )
            )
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
                visitanteRepository.getCpfById(
                    id = 1
                )
            ).thenReturn(
                Result.success("123.456.789-00")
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
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> IVisitanteRepository.getNomeByCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return list if GetPassagVisitTercListImpl execute successfully Visitante`() =
        runTest {
            whenever(
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idVisitTerc = 1
                        )
                    )
                )
            )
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
                visitanteRepository.getCpfById(
                    id = 1
                )
            ).thenReturn(
                Result.success("123.456.789-00")
            )
            whenever(
                visitanteRepository.getNomeByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success(
                    "ANDERSON DA SILVA DELGADO"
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
            val ret = result.getOrNull()!!
            assertEquals(
                1,
                ret.size
            )
            assertEquals(
                1,
                ret[0].id
            )
            assertEquals(
                "123.456.789-00",
                ret[0].cpf
            )
            assertEquals(
                "ANDERSON DA SILVA DELGADO",
                ret[0].nome
            )
        }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercPassagRepository list Terceiro`() =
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
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercPassagRepository.list",
                    "-",
                    Exception()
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
                "IGetPassagVisitTercList -> IMovEquipVisitTercPassagRepository.list",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in TerceiroRepository getCpf`() =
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
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idVisitTerc = 1
                        )
                    )
                )
            )
            whenever(
                terceiroRepository.getCpfById(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "ITerceiroRepository.getCpfById",
                    "-",
                    Exception()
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
                "IGetPassagVisitTercList -> ITerceiroRepository.getCpfById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in TerceiroRepository getNome`() =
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
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idVisitTerc = 1
                        )
                    )
                )
            )
            whenever(
                terceiroRepository.getCpfById(
                    id = 1
                )
            ).thenReturn(
                Result.success("123.456.789-00")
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
                flowApp = FlowApp.ADD,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetPassagVisitTercList -> ITerceiroRepository.getNomeByCpf",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return list if GetPassagVisitTercListImpl execute successfully Terceiro`() =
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
                movEquipVisitTercPassagRepository.list(
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(
                    listOf(
                        MovEquipVisitTercPassag(
                            idVisitTerc = 1
                        )
                    )
                )
            )
            whenever(
                terceiroRepository.getCpfById(
                    id = 1
                )
            ).thenReturn(
                Result.success("123.456.789-00")
            )
            whenever(
                terceiroRepository.getNomeByCpf(
                    cpf = "123.456.789-00"
                )
            ).thenReturn(
                Result.success(
                    "ANDERSON DA SILVA DELGADO"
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
            val ret = result.getOrNull()!!
            assertEquals(
                1,
                ret.size
            )
            assertEquals(
                1,
                ret[0].id
            )
            assertEquals(
                "123.456.789-00",
                ret[0].cpf
            )
            assertEquals(
                "ANDERSON DA SILVA DELGADO",
                ret[0].nome
            )
        }
}