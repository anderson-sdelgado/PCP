package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.stable.Chave
import br.com.usinasantafe.pcp.domain.repositories.stable.ChaveRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.LocalTrabRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class IGetDescrFullChaveTest {

    private val chaveRepository = mock<ChaveRepository>()
    private val localTrabRepository = mock<LocalTrabRepository>()

    private val usecase = IGetDescrFullChave(
        chaveRepository = chaveRepository,
        localTrabRepository = localTrabRepository
    )

    @Test
    fun `Check return failure if have error in ChaveRepository get`() =
        runTest {
            whenever(
                chaveRepository.get(1)
            ).thenReturn(
                resultFailure(
                    "IChaveRepository.get",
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
                "IGetDescrFullChave -> IChaveRepository.get",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in LocalTrabRepository getDescr`() =
        runTest {
            whenever(
                chaveRepository.get(1)
            ).thenReturn(
                Result.success(
                    Chave(
                        idChave = 1,
                        descrChave = "01 - SALA TI",
                        idLocalTrab = 1
                    )
                )
            )
            whenever(
                localTrabRepository.getDescrById(1)
            ).thenReturn(
                resultFailure(
                    "ILocalTrabRepository.getDescrById",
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
                "IGetDescrFullChave -> ILocalTrabRepository.getDescrById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return description if IGetDescrFullChave execute successfully`() =
        runTest {
            whenever(
                chaveRepository.get(1)
            ).thenReturn(
                Result.success(
                    Chave(
                        idChave = 1,
                        descrChave = "01 - SALA TI",
                        idLocalTrab = 1
                    )
                )
            )
            whenever(
                localTrabRepository.getDescrById(1)
            ).thenReturn(
                Result.success("TI")
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val descr = result.getOrNull()!!
            assertEquals(
                "01 - SALA TI - TI",
                descr
            )
        }
}