package br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio

import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.usecases.common.IGetNomeColab
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class IGetNomeColabTest {

    private val colabRepository = mock<ColabRepository>()
    private val usecase = IGetNomeColab(
        colabRepository
    )

    @Test
    fun `Check return failure if have failure in getNome`() = runTest {
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            resultFailure(
                "IColabRepository.getNomeByMatric",
                "-",
                Exception()
            )
        )
        val result = usecase("19759")
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetNomeColab -> IColabRepository.getNomeByMatric",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return NomeVigia if the process execute success`() = runTest {
        val colabRepository = mock<ColabRepository>()
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        val usecase = IGetNomeColab(
            colabRepository
        )
        val result = usecase("19759")
        assertEquals(
            true,
            result.isSuccess
        )
        assertEquals(
            "ANDERSON DA SILVA DELGADO",
            result.getOrNull()!!
        )
    }

}