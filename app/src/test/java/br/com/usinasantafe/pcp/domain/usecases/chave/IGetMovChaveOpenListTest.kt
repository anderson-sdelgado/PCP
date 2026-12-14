package br.com.usinasantafe.pcp.domain.usecases.chave

import br.com.usinasantafe.pcp.domain.entities.variable.MovChave
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveRepository
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class IGetMovChaveOpenListTest {

    private val movChaveRepository = mock<MovChaveRepository>()
    private val colabRepository = mock<ColabRepository>()
    private val getDescrFullChave = mock<GetDescrFullChave>()
    private val usecase = IGetMovChaveOpenList(
        movChaveRepository = movChaveRepository,
        colabRepository = colabRepository,
        getDescrFullChave = getDescrFullChave
    )

    @Test
    fun `Check return failure if have error in MovChaveRepository listOpen`() =
        runTest {
            whenever(
                movChaveRepository.listOpen()
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.listOpen",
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
                "IGetMovChaveOpenList -> IMovChaveRepository.listOpen",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in ColabRepository GetNome`() =
        runTest {
            whenever(
                movChaveRepository.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        MovChave(
                            idMovChave = 1,
                            dthrMovChave = Date(),
                            tipoMovChave = TypeMovKey.REMOVE,
                            idChaveMovChave = 1,
                            idLocalMovChave = 1,
                            matricColabMovChave = 19759,
                            matricVigiaMovChave = 19035,
                            observMovChave = "teste",
                        )
                    )
                )
            )
            whenever(
                colabRepository.getNomeByMatric(
                    matric = 19759
                )
            ).thenReturn(
                resultFailure(
                    "IColabRepository.getNomeByMatric",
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
                "IGetMovChaveOpenList -> IColabRepository.getNomeByMatric",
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
                movChaveRepository.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        MovChave(
                            idMovChave = 1,
                            dthrMovChave = Date(),
                            tipoMovChave = TypeMovKey.REMOVE,
                            idChaveMovChave = 1,
                            idLocalMovChave = 1,
                            matricColabMovChave = 19759,
                            matricVigiaMovChave = 19035,
                            observMovChave = "teste",
                        )
                    )
                )
            )
            whenever(
                colabRepository.getNomeByMatric(
                    matric = 19759
                )
            ).thenReturn(
                Result.success(
                    "ANDERSON DA SILVA DELGADO"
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
                "IGetMovChaveOpenList -> IGetDescrFullChave",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return list if MovChaveRepository listRemove execute successfully`() =
        runTest {
            whenever(
                movChaveRepository.listOpen()
            ).thenReturn(
                Result.success(
                    listOf(
                        MovChave(
                            idMovChave = 1,
                            dthrMovChave = Date(),
                            tipoMovChave = TypeMovKey.REMOVE,
                            idChaveMovChave = 1,
                            idLocalMovChave = 1,
                            matricColabMovChave = 19759,
                            matricVigiaMovChave = 19035,
                            observMovChave = "teste",
                        )
                    )
                )
            )
            whenever(
                colabRepository.getNomeByMatric(
                    matric = 19759
                )
            ).thenReturn(
                Result.success(
                    "ANDERSON DA SILVA DELGADO"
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
                list.size
            )
            val entity = list[0]
            assertEquals(
                1,
                entity.id
            )
            assertEquals(
                "19759 - ANDERSON DA SILVA DELGADO",
                entity.colab
            )
            assertEquals(
                "01 - SALA TI - TI",
                entity.chave
            )
            assertEquals(
                "RETIRADA",
                entity.tipoMov
            )
        }

}