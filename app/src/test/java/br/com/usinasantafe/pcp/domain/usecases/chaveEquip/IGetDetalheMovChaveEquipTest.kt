package br.com.usinasantafe.pcp.domain.usecases.chaveEquip

import br.com.usinasantafe.pcp.domain.entities.variable.MovChaveEquip
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.EquipRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovChaveEquipRepository
import br.com.usinasantafe.pcp.lib.TypeMovKey
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.whenever
import java.util.Date
import kotlin.test.assertEquals

class IGetDetalheMovChaveEquipTest {

    private val movChaveEquipRepository = mock<MovChaveEquipRepository>()
    private val colabRepository = mock<ColabRepository>()
    private val equipRepository = mock<EquipRepository>()
    private val usecase = IGetDetalheMovChaveEquip(
        movChaveEquipRepository = movChaveEquipRepository,
        colabRepository = colabRepository,
        equipRepository = equipRepository
    )

    @Test
    fun `Check return failure if have error in MovChaveEquipRepository get`() =
        runTest {
            whenever(
                movChaveEquipRepository.getById(1)
            ).thenReturn(
                resultFailure(
                    "IMovChaveEquipRepository.getById",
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
                "IGetDetalheMovChaveEquip -> IMovChaveEquipRepository.getById",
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
                MovChaveEquip(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date(),
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip= 1,
                    idLocalMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    matricVigiaMovChaveEquip = 19035,
                    observMovChaveEquip = "teste",
                )
            whenever(
                movChaveEquipRepository.getById(1)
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
                "IGetDetalheMovChaveEquip -> IColabRepository.getNomeByMatric",
                result.exceptionOrNull()!!.message
            )
            assertEquals(
                "java.lang.Exception",
                result.exceptionOrNull()!!.cause.toString()
            )
        }

    @Test
    fun `Check return failure if have error in EquipRepository getDescr`() =
        runTest {
            val entity =
                MovChaveEquip(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date(),
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip= 1,
                    idLocalMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    matricVigiaMovChaveEquip = 19035,
                    observMovChaveEquip = "teste",
                )
            whenever(
                movChaveEquipRepository.getById(1)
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
                equipRepository.getDescrById(1)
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
                "IGetDetalheMovChaveEquip -> IEquipRepository.getDescrById",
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
                MovChaveEquip(
                    idMovChaveEquip = 1,
                    dthrMovChaveEquip = Date(),
                    tipoMovChaveEquip = TypeMovKey.RECEIPT,
                    idEquipMovChaveEquip= 1,
                    idLocalMovChaveEquip = 1,
                    matricColabMovChaveEquip = 19759,
                    matricVigiaMovChaveEquip = 19035,
                    observMovChaveEquip = "teste",
                )
            whenever(
                movChaveEquipRepository.getById(1)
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
                equipRepository.getDescrById(1)
            ).thenReturn(
                Result.success("TRATOR")
            )
            val result = usecase(1)
            assertEquals(
                true,
                result.isSuccess
            )
            val entityResult = result.getOrNull()!!
            assertEquals(
                "RECEBIMENTO",
                entityResult.tipoMov
            )
            assertEquals(
                "TRATOR",
                entityResult.equip
            )
            assertEquals(
                "19759 - ANDERSON DA SILVA DELGADO",
                entityResult.colab
            )
            assertEquals(
                "teste",
                entityResult.observ
            )
        }
}