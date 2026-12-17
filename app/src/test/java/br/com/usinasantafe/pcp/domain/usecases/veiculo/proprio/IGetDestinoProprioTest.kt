package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class IGetDestinoProprioTest {

    private val movEquipProprioRepository = mock<MovEquipProprioRepository>()
    private val usecase = IGetDestinoProprio(
        movEquipProprioRepository = movEquipProprioRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipProprioRepository getDestino`() =
        runTest {
            whenever(
                movEquipProprioRepository.getDestinoById(
                    id = 1
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipProprioRepository.getDestinoById",
                    "-",
                    Exception()
                )
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetDestinoProprio -> IMovEquipProprioRepository.getDestinoById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return destino if GetDestino execute success`() =
        runTest {
            whenever(
                movEquipProprioRepository.getDestinoById(
                    id = 1
                )
            ).thenReturn(
                Result.success("Destino")
            )
            val result = usecase(id = 1)
            assertEquals(
                true,
                result.isSuccess
            )
            assertEquals(
                "Destino",
                result.getOrNull()!!
            )
        }
}