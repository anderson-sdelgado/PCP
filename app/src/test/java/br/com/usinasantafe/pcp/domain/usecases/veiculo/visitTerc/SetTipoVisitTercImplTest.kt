package br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.lib.TypeVisitTerc
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever

class SetTipoVisitTercImplTest {

    private val movEquipVisitTercRepository = mock<MovEquipVisitTercRepository>()
    private val usecase = ISetTipoVisitTerc(
        movEquipVisitTercRepository
    )

    @Test
    fun `Check return failure if have error in MovEquipVisitTercRepository setPlaca`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.setTipoVisitTerc(
                    typeVisitTerc = TypeVisitTerc.TERCEIRO
                )
            ).thenReturn(
                resultFailure(
                    "IMovEquipVisitTercRepository.setTipoVisitTerc",
                    "-",
                    Exception()
                )
            )
            val result = usecase(
                typeVisitTerc = TypeVisitTerc.TERCEIRO
            )
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "ISetTipoVisitTerc -> IMovEquipVisitTercRepository.setTipoVisitTerc",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return true if SetTipoVisitTercImpl execute successfully`() =
        runTest {
            whenever(
                movEquipVisitTercRepository.setTipoVisitTerc(
                    typeVisitTerc = TypeVisitTerc.TERCEIRO
                )
            ).thenReturn(
                Result.success(Unit)
            )
            val result = usecase(
                typeVisitTerc = TypeVisitTerc.TERCEIRO
            )
            assertEquals(
                true,
                result.isSuccess
            )
        }

}