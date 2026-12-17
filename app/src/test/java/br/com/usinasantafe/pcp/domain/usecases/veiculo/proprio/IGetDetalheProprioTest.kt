package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprio
import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprioEquipSeg
import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprioPassag
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.StatusData
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date

class IGetDetalheProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val movEquipProprioEquipSegRepository = mock<MovEquipProprioEquipSegRepository>()
    private val movEquipProprioPassagRepository = mock<MovEquipProprioPassagRepository>()
    private val equipRepository = mock<EquipRepository>()
    private val colabRepository = mock<ColabRepository>()
    private val usecase = IGetDetalheProprio(
        movEquipProprioRepository,
        movEquipProprioEquipSegRepository,
        movEquipProprioPassagRepository,
        equipRepository,
        colabRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipProprioRepository get`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioRepository.getById",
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
            "IGetDetalheProprio -> IMovEquipProprioRepository.getById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in EquipRepository getNro`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipProprio(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 10,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = Date(1723213270250),
                    idEquipMovEquipProprio = 10,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND,
                )
            )
        )
        whenever(
            equipRepository.getDescrById(10)
        ).thenReturn(
            resultFailure(
                "IEquipRepository.getDescrById",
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
            "IGetDetalheProprio -> IEquipRepository.getDescrById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in MovEquipProprioEquipSegRepository list`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipProprio(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 10,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = Date(1723213270250),
                    idEquipMovEquipProprio = 10,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND,
                )
            )
        )
        whenever(
            equipRepository.getDescrById(10)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            movEquipProprioEquipSegRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioEquipSegRepository.list",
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
            "IGetDetalheProprio -> IMovEquipProprioEquipSegRepository.list",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in EquipRepository getNro EquipSeg`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipProprio(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 10,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = Date(1723213270250),
                    idEquipMovEquipProprio = 10,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND,
                    movEquipProprioEquipSegList = listOf(
                        MovEquipProprioEquipSeg(
                            idMovEquipProprioEquipSeg = 1,
                            idMovEquipProprio = 1,
                            idEquip = 100
                        )
                    ),
                    movEquipProprioPassagList = listOf(
                        MovEquipProprioPassag(
                            idMovEquipProprioPassag = 1,
                            idMovEquipProprio = 1,
                            matricColab = 19035
                        )
                    )
                )
            )
        )
        whenever(
            equipRepository.getDescrById(10)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            movEquipProprioEquipSegRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioEquipSeg(
                        idMovEquipProprioEquipSeg = 1,
                        idMovEquipProprio = 1,
                        idEquip = 100
                    )
                )
            )
        )
        whenever(
            equipRepository.getNroById(
                idEquip = 100
            )
        ).thenReturn(
            resultFailure(
                "IEquipRepository.getNroById",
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
            "IGetDetalheProprio -> IEquipRepository.getNroById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in ColabRepository getNome`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipProprio(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 10,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = Date(1723213270250),
                    idEquipMovEquipProprio = 10,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND,
                    movEquipProprioEquipSegList = listOf(
                        MovEquipProprioEquipSeg(
                            idMovEquipProprioEquipSeg = 1,
                            idMovEquipProprio = 1,
                            idEquip = 100
                        )
                    ),
                    movEquipProprioPassagList = listOf(
                        MovEquipProprioPassag(
                            idMovEquipProprioPassag = 1,
                            idMovEquipProprio = 1,
                            matricColab = 19035
                        )
                    )
                )
            )
        )
        whenever(
            equipRepository.getDescrById(10)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            movEquipProprioEquipSegRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioEquipSeg(
                        idMovEquipProprioEquipSeg = 1,
                        idMovEquipProprio = 1,
                        idEquip = 100
                    )
                )
            )
        )
        whenever(
            equipRepository.getNroById(idEquip = 100)
        ).thenReturn(
            Result.success(200)
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            resultFailure(
                "IColabRepository.getNomeByMatric",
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
            "IGetDetalheProprio -> IColabRepository.getNomeByMatric",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in MovEquipProprioPassagRepository list`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipProprio(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 10,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = Date(1723213270250),
                    idEquipMovEquipProprio = 10,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND,
                    movEquipProprioEquipSegList = listOf(
                        MovEquipProprioEquipSeg(
                            idMovEquipProprioEquipSeg = 1,
                            idMovEquipProprio = 1,
                            idEquip = 100
                        )
                    ),
                    movEquipProprioPassagList = listOf(
                        MovEquipProprioPassag(
                            idMovEquipProprioPassag = 1,
                            idMovEquipProprio = 1,
                            matricColab = 19035
                        )
                    )
                )
            )
        )
        whenever(
            equipRepository.getDescrById(10)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            movEquipProprioEquipSegRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioEquipSeg(
                        idMovEquipProprioEquipSeg = 1,
                        idMovEquipProprio = 1,
                        idEquip = 100
                    )
                )
            )
        )
        whenever(
            equipRepository.getNroById(100)
        ).thenReturn(
            Result.success(200)
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        whenever(
            movEquipProprioPassagRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            resultFailure(
                "IMovEquipProprioPassagRepository.list",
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
            "IGetDetalheProprio -> IMovEquipProprioPassagRepository.list",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in ColabRepository getNome Passag`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipProprio(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 10,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = Date(1723213270250),
                    idEquipMovEquipProprio = 10,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND,
                    movEquipProprioEquipSegList = listOf(
                        MovEquipProprioEquipSeg(
                            idMovEquipProprioEquipSeg = 1,
                            idMovEquipProprio = 1,
                            idEquip = 100
                        )
                    ),
                    movEquipProprioPassagList = listOf(
                        MovEquipProprioPassag(
                            idMovEquipProprioPassag = 1,
                            idMovEquipProprio = 1,
                            matricColab = 19035
                        )
                    )
                )
            )
        )
        whenever(
            equipRepository.getDescrById(10)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            movEquipProprioEquipSegRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioEquipSeg(
                        idMovEquipProprioEquipSeg = 1,
                        idMovEquipProprio = 1,
                        idEquip = 100
                    )
                )
            )
        )
        whenever(
            equipRepository.getNroById(100)
        ).thenReturn(
            Result.success(200)
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        whenever(
            movEquipProprioPassagRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioPassag(
                        idMovEquipProprioPassag = 1,
                        idMovEquipProprio = 1,
                        matricColab = 19035
                    )
                )
            )
        )
        whenever(
            colabRepository.getNomeByMatric(19035)
        ).thenReturn(
            resultFailure(
                "IColabRepository.getNomeByMatric",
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
            "IGetDetalheProprio -> IColabRepository.getNomeByMatric",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return model if RecoverDetalheProprio execute with success`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipProprio(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 10,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = Date(1723213270250),
                    idEquipMovEquipProprio = 10,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND,
                    movEquipProprioEquipSegList = listOf(
                        MovEquipProprioEquipSeg(
                            idMovEquipProprioEquipSeg = 1,
                            idMovEquipProprio = 1,
                            idEquip = 100
                        )
                    ),
                    movEquipProprioPassagList = listOf(
                        MovEquipProprioPassag(
                            idMovEquipProprioPassag = 1,
                            idMovEquipProprio = 1,
                            matricColab = 19035
                        )
                    )
                )
            )
        )
        whenever(
            equipRepository.getDescrById(10)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            movEquipProprioEquipSegRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioEquipSeg(
                        idMovEquipProprioEquipSeg = 1,
                        idMovEquipProprio = 1,
                        idEquip = 100
                    )
                )
            )
        )
        whenever(
            equipRepository.getNroById(100)
        ).thenReturn(
            Result.success(200)
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        whenever(
            movEquipProprioPassagRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioPassag(
                        idMovEquipProprioPassag = 1,
                        idMovEquipProprio = 1,
                        matricColab = 19035
                    )
                )
            )
        )
        whenever(
            colabRepository.getNomeByMatric(19035)
        ).thenReturn(
            Result.success("JOSE DONIZETE")
        )
        val result = usecase(1)
        assertEquals(
            true,
            result.isSuccess
        )
        val model = result.getOrNull()!!
        assertEquals(
            "09/08/2024 11:21",
            model.dthr
        )
        assertEquals(
            "200 - ",
            model.veiculoSec
        )
    }

    @Test
    fun `Check return model if Equip Seg is empty`() = runTest {
        whenever(
            movEquipProprioRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipProprio(
                    idMovEquipProprio = 1,
                    matricVigiaMovEquipProprio = 19759,
                    idLocalMovEquipProprio = 10,
                    tipoMovEquipProprio = TypeMovEquip.INPUT,
                    dthrMovEquipProprio = Date(1723213270250),
                    idEquipMovEquipProprio = 10,
                    matricColabMovEquipProprio = 19759,
                    destinoMovEquipProprio = "TESTE DESTINO",
                    notaFiscalMovEquipProprio = 123456789,
                    observMovEquipProprio = "TESTE OBSERV",
                    statusMovEquipProprio = StatusData.OPEN,
                    statusSendMovEquipProprio = StatusSend.SEND,
                    movEquipProprioEquipSegList = listOf(
                        MovEquipProprioEquipSeg(
                            idMovEquipProprioEquipSeg = 1,
                            idMovEquipProprio = 1,
                            idEquip = 100
                        )
                    ),
                    movEquipProprioPassagList = listOf(
                        MovEquipProprioPassag(
                            idMovEquipProprioPassag = 1,
                            idMovEquipProprio = 1,
                            matricColab = 19035
                        )
                    )
                )
            )
        )
        whenever(
            equipRepository.getDescrById(10)
        ).thenReturn(
            Result.success("Teste")
        )
        whenever(
            movEquipProprioEquipSegRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf()
            )
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        whenever(
            movEquipProprioPassagRepository.list(
                flowApp = FlowApp.CHANGE,
                id = 1
            )
        ).thenReturn(
            Result.success(
                listOf(
                    MovEquipProprioPassag(
                        idMovEquipProprioPassag = 1,
                        idMovEquipProprio = 1,
                        matricColab = 19035
                    )
                )
            )
        )
        whenever(
            colabRepository.getNomeByMatric(19035)
        ).thenReturn(
            Result.success("JOSE DONIZETE")
        )
        val result = usecase(1)
        assertEquals(
            true,
            result.isSuccess
        )
        val model = result.getOrNull()!!
        assertEquals(
            "09/08/2024 11:21",
            model.dthr
        )
        assertEquals(
            "",
            model.veiculoSec
        )
    }
}