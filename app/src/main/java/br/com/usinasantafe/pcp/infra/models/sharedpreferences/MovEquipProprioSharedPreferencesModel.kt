package br.com.usinasantafe.pcp.infra.models.sharedpreferences

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipProprio
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import java.util.Date


data class MovEquipProprioSharedPreferencesModel(
    var dthrMovEquipProprio: Date = Date(),
    var tipoMovEquipProprio: TypeMovEquip? = null,
    var idEquipMovEquipProprio: Int? = null,
    var matricColabMovEquipProprio: Int? = null,
    var destinoMovEquipProprio: String? = null,
    var notaFiscalMovEquipProprio: Int? = null,
    var observMovEquipProprio: String? = null,
    var fotoList: List<String> = emptyList(),
)

fun MovEquipProprioSharedPreferencesModel.sharedPreferencesModelToEntity(): MovEquipProprio {
    return with(this){
        MovEquipProprio(
            dthrMovEquipProprio = this.dthrMovEquipProprio,
            tipoMovEquipProprio = this.tipoMovEquipProprio,
            idEquipMovEquipProprio = this.idEquipMovEquipProprio,
            matricColabMovEquipProprio = this.matricColabMovEquipProprio,
            destinoMovEquipProprio = this.destinoMovEquipProprio,
            notaFiscalMovEquipProprio = this.notaFiscalMovEquipProprio,
            observMovEquipProprio = this.observMovEquipProprio,
            fotoList = fotoList,
        )
    }
}


