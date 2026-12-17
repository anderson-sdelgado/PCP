package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTerc
import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipVisitTercPassag
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.FlowApp
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date

class GetDetalheVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val movEquipVisitTercPassagRepository = mock<MovEquipVisitTercPassagRepository>()
    private val getMotoristaVisitTerc = mock<GetMotoristaVisitTerc>()
    private val usecase = IGetDetalheVisitTerc(
        movEquipVisitTercRepository = movEquipVisitTercRepository,
        movEquipVisitTercPassagRepository = movEquipVisitTercPassagRepository,
        getMotoristaVisitTerc = getMotoristaVisitTerc
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository Get`() = runTest {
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
            "IGetDetalheVisitTerc -> IMovEquipVisitTercRepository.getById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in Motorista VisitanteRepository Get`() = runTest {
        whenever(
            movEquipVisitTercRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipVisitTerc(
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
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTerc = 1
            )
        ).thenReturn(
            resultFailure(
                "IGetMotoristaVisitTerc",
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
            "IGetDetalheVisitTerc -> IGetMotoristaVisitTerc",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in Motorista TerceiroRepository Get`() = runTest {
        whenever(
            movEquipVisitTercRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 1,
                    dthrMovEquipVisitTerc = Date(),
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    veiculoMovEquipVisitTerc = "GOL",
                    placaMovEquipVisitTerc = "AAA-0000",
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                    idVisitTercMovEquipVisitTerc = 1,
                    destinoMovEquipVisitTerc = "Teste Destino",
                    observMovEquipVisitTerc = "Teste Observ"
                )
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.TERCEIRO,
                idVisitTerc = 1
            )
        ).thenReturn(
            resultFailure(
                "IGetMotoristaVisitTerc",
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
            "IGetDetalheVisitTerc -> IGetMotoristaVisitTerc",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in MovEquipVisitTercPassagRepository List`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.getById(1)
            ).thenReturn(
                Result.success(
                    MovEquipVisitTerc(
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
                )
            )
            whenever(
                getMotoristaVisitTerc(
                    typeVisitTerc = TypeVisitTerc.VISITANTE,
                    idVisitTerc = 1
                )
            ).thenReturn(
                Result.success(
                    "123.456.789-00 - Anderson"
                )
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
                "IGetDetalheVisitTerc -> IMovEquipVisitTercPassagRepository.list",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in  Passageiro VisitanteRepository Get`() = runTest {
        whenever(
            movEquipVisitTercRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipVisitTerc(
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
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTerc = 1
            )
        ).thenReturn(
            Result.success(
                "123.456.789-00 - Anderson"
            )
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
                        idMovEquipVisitTerc = 1,
                        idVisitTerc = 10
                    )
                )
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTerc = 10
            )
        ).thenReturn(
            resultFailure(
                "IGetMotoristaVisitTerc",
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
            "IGetDetalheVisitTerc -> IGetMotoristaVisitTerc",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have error in  Passageiro TerceiroRepository Get`() = runTest {
        whenever(
            movEquipVisitTercRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 1,
                    dthrMovEquipVisitTerc = Date(),
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    veiculoMovEquipVisitTerc = "GOL",
                    placaMovEquipVisitTerc = "AAA-0000",
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                    idVisitTercMovEquipVisitTerc = 1,
                    destinoMovEquipVisitTerc = "Teste Destino",
                    observMovEquipVisitTerc = "Teste Observ"
                )
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.TERCEIRO,
                idVisitTerc = 1
            )
        ).thenReturn(
            Result.success(
                "123.456.789-00 - Anderson"
            )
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
                        idMovEquipVisitTerc = 1,
                        idVisitTerc = 10
                    )
                )
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.TERCEIRO,
                idVisitTerc = 10
            )
        ).thenReturn(
            resultFailure(
                "IGetMotoristaVisitTerc",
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
            "IGetDetalheVisitTerc -> IGetMotoristaVisitTerc",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return detalhe if GetDetalheVisitTercImpl execute correctly Visitante`() = runTest {
        whenever(
            movEquipVisitTercRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipVisitTerc(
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
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTerc = 1
            )
        ).thenReturn(
            Result.success(
                "123.456.789-00 - Anderson"
            )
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
                        idMovEquipVisitTerc = 1,
                        idVisitTerc = 10
                    )
                )
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.VISITANTE,
                idVisitTerc = 10
            )
        ).thenReturn(
            Result.success(
                "123.456.789-01 - Passageiro"
            )
        )
        val result = usecase(1)
        assertTrue(result.isSuccess)
        val detalhe = result.getOrNull()!!
        assertEquals(
            "ENTRADA",
            detalhe.tipoMov
        )
        assertEquals(
            "GOL",
            detalhe.veiculo
        )
        assertEquals(
            "AAA-0000",
            detalhe.placa
        )
        assertEquals(
            "VISITANTE",
            detalhe.tipoVisitTerc
        )
        assertEquals(
            "123.456.789-00 - Anderson",
            detalhe.motorista
        )
        assertEquals(
            "123.456.789-01 - Passageiro;",
            detalhe.passageiro
        )
        assertEquals(
            "Teste Destino",
            detalhe.destino
        )
        assertEquals(
            "Teste Observ",
            detalhe.observ
        )
    }

    @Test
    fun `Check return detalhe if GetDetalheVisitTercImpl execute correctly Terceiro`() = runTest {
        whenever(
            movEquipVisitTercRepository.getById(1)
        ).thenReturn(
            Result.success(
                MovEquipVisitTerc(
                    idMovEquipVisitTerc = 1,
                    dthrMovEquipVisitTerc = Date(),
                    tipoMovEquipVisitTerc = TypeMovEquip.INPUT,
                    veiculoMovEquipVisitTerc = "GOL",
                    placaMovEquipVisitTerc = "AAA-0000",
                    tipoVisitTercMovEquipVisitTerc = TypeVisitTerc.TERCEIRO,
                    idVisitTercMovEquipVisitTerc = 1,
                    destinoMovEquipVisitTerc = "Teste Destino",
                    observMovEquipVisitTerc = "Teste Observ"
                )
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.TERCEIRO,
                idVisitTerc = 1
            )
        ).thenReturn(
            Result.success(
                "123.456.789-00 - Anderson"
            )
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
                        idMovEquipVisitTerc = 1,
                        idVisitTerc = 10
                    )
                )
            )
        )
        whenever(
            getMotoristaVisitTerc(
                typeVisitTerc = TypeVisitTerc.TERCEIRO,
                idVisitTerc = 10
            )
        ).thenReturn(
            Result.success(
                "123.456.789-01 - Passageiro"
            )
        )
        val result = usecase(1)
        assertTrue(result.isSuccess)
        val detalhe = result.getOrNull()!!
        assertEquals(
            "ENTRADA",
            detalhe.tipoMov
        )
        assertEquals(
            "GOL",
            detalhe.veiculo
        )
        assertEquals(
            "AAA-0000",
            detalhe.placa
        )
        assertEquals(
            "TERCEIRO",
            detalhe.tipoVisitTerc
        )
        assertEquals(
            "123.456.789-00 - Anderson",
            detalhe.motorista
        )
        assertEquals(
            "123.456.789-01 - Passageiro;",
            detalhe.passageiro
        )
        assertEquals(
            "Teste Destino",
            detalhe.destino
        )
        assertEquals(
            "Teste Observ",
            detalhe.observ
        )
    }
}