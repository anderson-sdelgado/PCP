package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.usecases.background.StartProcessSendData
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeOcupante
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class ISetMatricColabTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val movEquipProprioPassagRepository = mock<MovEquipProprioPassagRepository>()
    private val startProcessSendData = mock<StartProcessSendData>()
    private val usecase = ISetMatricColab(
        movEquipProprioRepository,
        movEquipProprioPassagRepository,
        startProcessSendData
    )

    @Test
    fun `Check return failure Usecase if matric is numeric invalid`() = runTest {
        val result = usecase(
            matricColab = "19759a",
            flowApp = FlowApp.ADD,
            typeOcupante = TypeOcupante.MOTORISTA,
            id = 0
        )
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "ISetMatricColab -> For input string: \"19759a\"",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.NumberFormatException: For input string: \"19759a\"",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure Datasource if have error in MovEquipProprioRepository setMatricMotorista in FlowApp ADD and TypeOcupante MOTORISTA`() =
        runTest {
            whenever(
                movEquipProprioRepository.setMatricColab(
                    matricColab = 19759,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.setMatricColab",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                matricColab = "19759",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricColab -> IMovEquipProprioRepository.setMatricColab",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                Exception().toString(),
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure Datasource if have error in MovEquipProprioRepository setMatricMotorista in FlowApp CHANGE and TypeOcupante MOTORISTA`() =
        runTest {
            whenever(
                movEquipProprioRepository.setMatricColab(
                    matricColab = 19759,
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.setMatricColab",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                matricColab = "19759",
                flowApp = FlowApp.CHANGE,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricColab -> IMovEquipProprioRepository.setMatricColab",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                Exception().toString(),
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipProprioRepository setMatricMotorista execute success in FlowApp ADD and TypeOcupante MOTORISTA`() =
        runTest {
            whenever(
                movEquipProprioRepository.setMatricColab(
                    matricColab = 19759,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                matricColab = "19759",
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
    fun `Check return true if MovEquipProprioRepository setMatricMotorista execute success in FlowApp CHANGE and TypeOcupante MOTORISTA`() =
        runTest {
            whenever(
                movEquipProprioRepository.setMatricColab(
                    matricColab = 19759,
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val usecase = ISetMatricColab(
                movEquipProprioRepository,
                movEquipProprioPassagRepository,
                startProcessSendData
            )
            val result = usecase(
                matricColab = "19759",
                flowApp = FlowApp.CHANGE,
                typeOcupante = TypeOcupante.MOTORISTA,
                id = 1
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

    @Test
    fun `Check return failure Datasource if have error in MovEquipProprioPassagRepository add in FlowApp ADD and TypeOcupante PASSAGEIRO`() =
        runTest {
            whenever(
                movEquipProprioPassagRepository.add(
                    matricColab = 19759,
                    flowApp = FlowApp.ADD,
                    id = 0
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioPassagRepository.add",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                matricColab = "19759",
                flowApp = FlowApp.ADD,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 0
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricColab -> IMovEquipProprioPassagRepository.add",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                Exception().toString(),
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure Datasource if have error in MovEquipProprioPassagRepository add in FlowApp CHANGE and TypeOcupante PASSAGEIRO`() =
        runTest {
            whenever(
                movEquipProprioPassagRepository.add(
                    matricColab = 19759,
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioPassagRepository.add",
                    "-",
                    Exception()
                )
            )
            val usecase = ISetMatricColab(
                movEquipProprioRepository,
                movEquipProprioPassagRepository,
                startProcessSendData
            )
            val result = usecase(
                matricColab = "19759",
                flowApp = FlowApp.CHANGE,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricColab -> IMovEquipProprioPassagRepository.add",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                Exception().toString(),
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in setSend in MovEquipProprioModelRoom in in FlowApp CHANGE and TypeOcupante PASSAGEIRO`() =
        runTest {
            whenever(
                movEquipProprioPassagRepository.add(
                    matricColab = 19759,
                    flowApp = FlowApp.CHANGE,
                    id = 1
                )
            ).thenReturn(
                Result.success(Unit)
            )
            whenever(
                movEquipProprioRepository.setSend(1)
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.setSend",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                matricColab = "19759",
                flowApp = FlowApp.CHANGE,
                typeOcupante = TypeOcupante.PASSAGEIRO,
                id = 1
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetMatricColab -> IMovEquipProprioRepository.setSend",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                Exception().toString(),
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if MovEquipProprioPassagRepository add execute success in FlowApp ADD and TypeOcupante PASSAGEIRO`() = runTest {
        whenever(
            movEquipProprioPassagRepository.add(
                matricColab = 19759,
                flowApp = FlowApp.ADD,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        val usecase = ISetMatricColab(
            movEquipProprioRepository,
            movEquipProprioPassagRepository,
            startProcessSendData
        )
        val result = usecase(
            matricColab = "19759",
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
    fun `Check return true if MovEquipProprioPassagRepository add execute success in FlowApp CHANGE and TypeOcupante PASSAGEIRO`() = runTest {
        whenever(
            movEquipProprioPassagRepository.add(
                matricColab = 19759,
                flowApp = FlowApp.CHANGE,
                id = 0
            )
        ).thenReturn(
            Result.success(Unit)
        )
        whenever(
            movEquipProprioRepository.setSend(1)
        ).thenReturn(
            Result.success(Unit)
        )
        val result = usecase(
            matricColab = "19759",
            flowApp = FlowApp.CHANGE,
            typeOcupante = TypeOcupante.PASSAGEIRO,
            id = 0
        )
        assertEquals(
            true,
            result.isSuccess
        )
    }

}