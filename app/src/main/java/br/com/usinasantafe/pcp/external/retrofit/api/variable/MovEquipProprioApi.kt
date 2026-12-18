package br.com.usinasantafe.pcp.external.retrofit.api.variable

import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipProprioRetrofitModelInput
import br.com.usinasantafe.pcp.lib.WEB_SAVE_MOV_EQUIP_PROPRIO
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface MovEquipProprioApi {

    @Multipart
    @POST(WEB_SAVE_MOV_EQUIP_PROPRIO)
    suspend fun send(
        @Header("Authorization") auth: String,
        @Part("data") data: RequestBody,
        @Part fotos: List<MultipartBody.Part>
    ): Response<List<MovEquipProprioRetrofitModelInput>>

}
