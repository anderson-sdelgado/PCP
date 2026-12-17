package br.com.usinasantafe.pcp.infra.models.sharedpreferences

import br.com.usinasantafe.pcp.domain.entities.variable.MovEquipResidencia
import br.com.usinasantafe.pcp.lib.TypeMovEquip
import java.util.Date

data class MovEquipResidenciaSharedPreferencesModel(
    var dthrMovEquipResidencia: Date = Date(),
    var tipoMovEquipResidencia: TypeMovEquip = TypeMovEquip.INPUT,
    var motoristaMovEquipResidencia: String? = null,
    var veiculoMovEquipResidencia: String? = null,
    var placaMovEquipResidencia: String? = null,
    var observMovEquipResidencia: String? = null,
    var fotoList: List<String> = emptyList(),
)

fun MovEquipResidenciaSharedPreferencesModel.sharedPreferencesModelToEntity(): MovEquipResidencia {
    return with(this){
        MovEquipResidencia(
            dthrMovEquipResidencia = this.dthrMovEquipResidencia,
            tipoMovEquipResidencia = this.tipoMovEquipResidencia,
            motoristaMovEquipResidencia = this.motoristaMovEquipResidencia,
            veiculoMovEquipResidencia = this.veiculoMovEquipResidencia,
            placaMovEquipResidencia = this.placaMovEquipResidencia,
            observMovEquipResidencia = this.observMovEquipResidencia,
            fotoList = fotoList,
        )
    }
}

fun MovEquipResidencia.sharedPreferencesModelToEntity(): MovEquipResidenciaSharedPreferencesModel {
    return with(this){
        MovEquipResidenciaSharedPreferencesModel(
            dthrMovEquipResidencia = this.dthrMovEquipResidencia,
            tipoMovEquipResidencia = this.tipoMovEquipResidencia!!,
            motoristaMovEquipResidencia = this.motoristaMovEquipResidencia,
            veiculoMovEquipResidencia = this.veiculoMovEquipResidencia,
            placaMovEquipResidencia = this.placaMovEquipResidencia,
            observMovEquipResidencia = this.observMovEquipResidencia,
            fotoList = fotoList,
        )
    }
}
