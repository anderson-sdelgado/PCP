package br.com.usinasantafe.pcp.external.retrofit.api.variable

import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipVisitTercRetrofitModelInput
import br.com.usinasantafe.pcp.lib.WEB_SAVE_MOV_EQUIP_VISIT_TERC
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface MovEquipVisitTercApi {

    @Multipart
    @POST(WEB_SAVE_MOV_EQUIP_VISIT_TERC)
    suspend fun send(
        @Header("Authorization") auth: String,
        @Part("data") data: RequestBody,
        @Part fotos: List<MultipartBody.Part>
    ): Response<List<MovEquipVisitTercRetrofitModelInput>>

}
