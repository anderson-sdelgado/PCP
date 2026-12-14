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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.test.assertEquals

class IGetDetalheMovChaveTest {

    private val movChaveRepository = mock<MovChaveRepository>()
    private val colabRepository = mock<ColabRepository>()
    private val getDescrFullChave = mock<GetDescrFullChave>()
    private val usecase = IGetDetalheMovChave(
        movChaveRepository = movChaveRepository,
        colabRepository = colabRepository,
        getDescrFullChave = getDescrFullChave
    )

    @Test
    fun `Check return failure if have error in MovChaveRepository`() =
        runTest {
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveRepository.getById",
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
                "IGetDetalheMovChave -> IMovChaveRepository.getById",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in ColabRepository getNome`() =
        runTest {
            val entity =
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
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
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
                "IGetDetalheMovChave -> IColabRepository.getNomeByMatric",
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
            val entity =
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
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
            )
            whenever(
                colabRepository.getNomeByMatric(19759)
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
            val result = usecase(1)
            assertEquals(
                true,
                result.isFailure
            )
            assertEquals(
                "IGetDetalheMovChave -> IGetDescrFullChave",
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
            val entity =
                MovChave(
                    idMovChave = 1,
                    dthrMovChave = Date(),
                    tipoMovChave = TypeMovKey.REMOVE,
                    idChaveMovChave = 1,
                    idLocalMovChave = 1,
                    matricColabMovChave = 19759,
                    matricVigiaMovChave = 19035,
                    observMovChave = "TESTE",
                )
            whenever(
                movChaveRepository.getById(1)
            ).thenReturn(
                Result.success(entity)
            )
            whenever(
                colabRepository.getNomeByMatric(19759)
            ).thenReturn(
                Result.success(
                    "ANDERSON DA SILVA DELGADO"
                )
            )
            whenever(
                getDescrFullChave(1)
            ).thenReturn(
                Result.success("01 - SALA TI - TI")
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val entityResult = result.getOrNull()!!
            assertEquals(
                SimpleDateFormat(
                    "dd/MM/yyyy HH:mm",
                    Locale("pt", "BR")
                ).format(Date()),
                entityResult.dthr
            )
            assertEquals(
                "RETIRADA",
                entityResult.tipoMov
            )
            assertEquals(
                "01 - SALA TI - TI",
                entityResult.chave
            )
            assertEquals(
                "19759 - ANDERSON DA SILVA DELGADO",
                entityResult.colab
            )
            assertEquals(
                "TESTE",
                entityResult.observ
            )
        }

}