package br.com.usinasantafe.pcp.domain.usecases.common

import br.com.usinasantafe.pcp.domain.entities.variable.Config
import br.com.usinasantafe.pcp.domain.repositories.stable.ColabRepository
import br.com.usinasantafe.pcp.domain.repositories.stable.LocalRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.utils.resultFailure
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*

import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class IGetHeaderTest {

    @Test
    fun `Chech return failure Datasource if have error in getConfig`() = runTest {
        val configRepository = mock<ConfigRepository>()
        val colabRepository = mock<ColabRepository>()
        val localRepository = mock<LocalRepository>()
        whenever(
            configRepository.getConfig()
        ).thenReturn(
            resultFailure(
                "IConfigRepository.getConfig",
                "-",
                Exception()
            )
        )
        val usecase = IGetHeader(
            configRepository,
            colabRepository,
            localRepository
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetHeader -> IConfigRepository.getConfig",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            Exception().toString(),
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have failure in getNome`() = runTest {
        val config = Config(
            matricVigia = 19759
        )
        val configRepository = mock<ConfigRepository>()
        val colabRepository = mock<ColabRepository>()
        val localRepository = mock<LocalRepository>()
        whenever(
            configRepository.getConfig()
        ).thenReturn(
            Result.success(config)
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
        val usecase = IGetHeader(
            configRepository,
            colabRepository,
            localRepository
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetHeader -> IColabRepository.getNomeByMatric",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return failure if have failure in getDescr Local`() = runTest {
        val config = Config(
            matricVigia = 19759,
            idLocal = 1
        )
        val configRepository = mock<ConfigRepository>()
        val colabRepository = mock<ColabRepository>()
        val localRepository = mock<LocalRepository>()
        whenever(
            configRepository.getConfig()
        ).thenReturn(
            Result.success(config)
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        whenever(
            localRepository.getDescrById(1)
        ).thenReturn(
            resultFailure(
                "ILocalRepository.getDescrById",
                "-",
                Exception()
            )
        )
        val usecase = IGetHeader(
            configRepository,
            colabRepository,
            localRepository
        )
        val result = usecase()
        assertEquals(
            true,
            result.isFailure
        )
        assertEquals(
            "IGetHeader -> ILocalRepository.getDescrById",
            result.exceptionOrNull()!!.message
        )
        assertEquals(
            "java.lang.Exception",
            result.exceptionOrNull()!!.cause.toString()
        )
    }

    @Test
    fun `Check return Header if execute success`() = runTest {
        val config = Config(
            matricVigia = 19759,
            idLocal = 1
        )
        val configRepository = mock<ConfigRepository>()
        val colabRepository = mock<ColabRepository>()
        val localRepository = mock<LocalRepository>()
        whenever(
            configRepository.getConfig()
        ).thenReturn(
            Result.success(config)
        )
        whenever(
            colabRepository.getNomeByMatric(19759)
        ).thenReturn(
            Result.success("ANDERSON DA SILVA DELGADO")
        )
        whenever(
            localRepository.getDescrById(1)
        ).thenReturn(
            Result.success("1 - USINA")
        )
        val usecase = IGetHeader(
            configRepository,
            colabRepository,
            localRepository
        )
        val result = usecase()
        assertEquals(
            true,
            result.isSuccess
        )
        val header = result.getOrNull()!!
        assertEquals(
            "19759 - ANDERSON DA SILVA DELGADO",
            header.descrVigia
        )
        assertEquals(
            "1 - USINA",
            header.descrLocal
        )
    }
}