package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.stable.Chave
import br.com.usinasantafe.pcp.domain.repositories.stable.ChaveRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class IGetChaveListTest {

    private val chaveRepository = mock<ChaveRepository>()
    private val getDescrFullChave = mock<GetDescrFullChave>()
    private val usecase = IGetChaveList(
        chaveRepository = chaveRepository,
        getDescrFullChave = getDescrFullChave
    )

    @Test
    fun `Check return failure if have error in ChaveRepository listAll`() =
        runTest {
            whenever(
                chaveRepository.listAll()
            ).thenReturn(
                resultFailure(
                    "IChaveRepository.listAll",
                    "-",
                    Exception()
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetChaveList -> IChaveRepository.listAll",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in GetDescrFullChave`() =
        runTest {
            whenever(
                chaveRepository.listAll()
            ).thenReturn(
                Result.success(
                    listOf(
                        Chave(
                            idChave = 1,
                            descrChave = "01 - SALA TI - TI",
                            idLocalTrab = 1
                        )
                    )
                )
            )
            whenever(
                getDescrFullChave(1)
            ).thenReturn(
                resultFailure(
                    "IGetDescrFullChave",
                    "-",
                    Exception()
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetChaveList -> IGetDescrFullChave",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return correct if function execute successfully`() =
        runTest {
            whenever(
                chaveRepository.listAll()
            ).thenReturn(
                Result.success(
                    listOf(
                        Chave(
                            idChave = 1,
                            descrChave = "01 - SALA TI",
                            idLocalTrab = 1
                        )
                    )
                )
            )
            whenever(
                getDescrFullChave(1)
            ).thenReturn(
                Result.success(
                    "01 - SALA TI - TI"
                )
            )
            val result = usecase()
            assertEquals(
                true,
                result.isSuccess
            )
            val list = result.getOrNull()!!
            assertEquals(
                1,
                list.count()
            )
            val model = list[0]
            assertEquals(
                1,
                model.id
            )
            assertEquals(
                "01 - SALA TI - TI",
                model.description
            )
        }

}