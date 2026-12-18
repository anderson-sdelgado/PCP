package br.com.usinasantafe.pcp.domain.usecases.initial

import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioEquipSegRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipProprioRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipResidenciaRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercPassagRepository
import br.com.usinasantafe.pcp.domain.repositories.variable.MovEquipVisitTercRepository
import br.com.usinasantafe.pcp.utils.EmptyResult
import br.com.usinasantafe.pcp.utils.call
import br.com.usinasantafe.pcp.utils.dateToDelete
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.required
import br.com.usinasantafe.pcp.utils.tryCatch
import javax.inject.Inject

interface DeleteMovSent {
    suspend operator fun invoke(): EmptyResult
}

class IDeleteMovSent @Inject constructor(
    private val movEquipProprioRepository: MovEquipProprioRepository,
    private val movEquipProprioPassagRepository: MovEquipProprioPassagRepository,
    private val movEquipProprioEquipSegRepository: MovEquipProprioEquipSegRepository,
    private val movEquipVisitTercRepository: MovEquipVisitTercRepository,
    private val movEquipVisitTercPassagRepository: MovEquipVisitTercPassagRepository,
    private val movEquipResidenciaRepository: MovEquipResidenciaRepository,
): DeleteMovSent {

    override suspend fun invoke(): EmptyResult =
        call(getClassAndMethod()) {
            val movProprioList = movEquipProprioRepository.listSent().getOrThrow()
            for(movProprio in movProprioList){
                val dthr = movProprio::dthrMovEquipProprio.required()
                if(dthr < dateToDelete()){
                    val idMov = movProprio::idMovEquipProprio.required()
                    movEquipProprioPassagRepository.delete(idMov).getOrThrow()
                    movEquipProprioEquipSegRepository.delete(idMov).getOrThrow()
                    movEquipProprioRepository.deleteById(idMov).getOrThrow()
                    deleteFotos(movProprio.fotoList)
                }
            }
            val movVisitTercList = movEquipVisitTercRepository.listSent().getOrThrow()
            for(movVisitTerc in movVisitTercList){
                val dthr = movVisitTerc::dthrMovEquipVisitTerc.required()
                if(dthr < dateToDelete()){
                    val idMov = movVisitTerc::idMovEquipVisitTerc.required()
                    movEquipVisitTercRepository.deleteById(idMov).getOrThrow()
                    movEquipVisitTercPassagRepository.delete(idMov).getOrThrow()
                    deleteFotos(movVisitTerc.fotoList)
                }
            }
            val movResidenciaList = movEquipResidenciaRepository.listSent().getOrThrow()
            for(movResidencia in movResidenciaList){
                val dthr = movResidencia::dthrMovEquipResidencia.required()
                if(dthr < dateToDelete()){
                    val idMov = movResidencia::idMovEquipResidencia.required()
                    movEquipResidenciaRepository.deleteById(idMov).getOrThrow()
                    deleteFotos(movResidencia.fotoList)
                }
            }
        }

    private suspend fun deleteFotos(fotoList: List<String>){
        fotoList.forEach { path ->
            tryCatch("deletePhoto") {
                val file = java.io.File(path)
                if (file.exists()) {
                    file.delete()
                }
            }
        }
    }

}
