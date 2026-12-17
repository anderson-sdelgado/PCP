package br.com.usinasantafe.pcp.domain.usecases.background

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import br.com.usinasantafe.pcp.domain.repositories.variable.ConfigRepository
import br.com.usinasantafe.pcp.domain.usecases.chave.CheckSendMovChave
import br.com.usinasantafe.pcp.domain.usecases.chave.SendMovChaveList
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.CheckSendMovChaveEquip
import br.com.usinasantafe.pcp.domain.usecases.chaveEquip.SendMovChaveEquipList
import br.com.usinasantafe.pcp.domain.usecases.common.SetStatusSend
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.CheckSendMovProprio
import br.com.usinasantafe.pcp.domain.usecases.veiculo.proprio.ListMovProprioSend
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.CheckSendMovResidencia
import br.com.usinasantafe.pcp.domain.usecases.veiculo.residencia.ListMovResidenciaSend
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.CheckSendMovVisitTerc
import br.com.usinasantafe.pcp.domain.usecases.veiculo.visitTerc.SendMovVisitTercList
import br.com.usinasantafe.pcp.lib.StatusSend
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.handleFailure

class ProcessWorkManager(
    context: Context,
    workerParameters: WorkerParameters,
    private val setStatusSend: SetStatusSend,
    private val configRepository: ConfigRepository,
    private val checkSendMovProprio: CheckSendMovProprio,
    private val listMovProprioSend: ListMovProprioSend,
    private val checkSendMovVisitTerc: CheckSendMovVisitTerc,
    private val sendMovVisitTercList: SendMovVisitTercList,
    private val checkSendMovResidencia: CheckSendMovResidencia,
    private val listMovResidenciaSend: ListMovResidenciaSend,
    private val checkSendMovChave: CheckSendMovChave,
    private val sendMovChaveList: SendMovChaveList,
    private val checkSendMovChaveEquip: CheckSendMovChaveEquip,
    private val sendMovChaveEquipList: SendMovChaveEquipList,
): CoroutineWorker(context, workerParameters) {

    override suspend fun doWork(): Result {

        sendStep(checkSendMovProprio::invoke, listMovProprioSend::invoke)?.let { return it }
        sendStep(checkSendMovVisitTerc::invoke, sendMovVisitTercList::invoke)?.let { return it }
        sendStep(checkSendMovResidencia::invoke, listMovResidenciaSend::invoke)?.let { return it }
        sendStep(checkSendMovChave::invoke, sendMovChaveList::invoke)?.let { return it }
        sendStep(checkSendMovChaveEquip::invoke, sendMovChaveEquipList::invoke)?.let { return it }

        val has = configRepository.hasConfig().getOrThrow()
        if(has) setStatusSend(StatusSend.SENT)
        return Result.success()
    }

    private suspend fun sendStep(
        check: suspend () -> kotlin.Result<Boolean>,
        send: suspend () -> kotlin.Result<Unit>
    ): Result? {
        val hasData = check().getOrElse {
            handleFailure(it, getClassAndMethod())
            return Result.success()
        }

        if (hasData) {
            setStatusSend(StatusSend.SENDING).onFailure { handleFailure(it, getClassAndMethod()) }
            send().onFailure { error ->
                handleFailure(error, getClassAndMethod())
                setStatusSend(StatusSend.SEND).onFailure { handleFailure(it, getClassAndMethod()) }
                return Result.retry()
            }
        }
        return null
    }

}