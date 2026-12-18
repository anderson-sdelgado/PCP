package br.com.usinasantafe.pcp.external.retrofit.datasource.variable

import br.com.usinasantafe.pcp.external.retrofit.api.variable.MovEquipVisitTercApi
import br.com.usinasantafe.pcp.infra.datasource.retrofit.variable.MovEquipVisitTercRetrofitDatasource
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipVisitTercRetrofitModelInput
import br.com.usinasantafe.pcp.infra.models.retrofit.variable.MovEquipVisitTercRetrofitModelOutput
import br.com.usinasantafe.pcp.utils.getClassAndMethod
import br.com.usinasantafe.pcp.utils.result
import com.google.gson.Gson
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import javax.inject.Inject

class IMovEquipVisitTercRetrofitDatasource @Inject constructor(
    private val api: MovEquipVisitTercApi
): MovEquipVisitTercRetrofitDatasource {

    private val gson = Gson()
    override suspend fun send(
        list: List<MovEquipVisitTercRetrofitModelOutput>,
        token: String
    ): Result<List<MovEquipVisitTercRetrofitModelInput>> =
        result(getClassAndMethod()) {

            val compressedFiles = mutableListOf<File>()
            val photoPaths = list.flatMap { it.fotoList ?: emptyList() }

            val photos = photoPaths.map { path ->
                val original = File(path)
                val file = original

                compressedFiles.add(file)

                MultipartBody.Part.createFormData(
                    "photos[]",
                    file.name,
                    file.asRequestBody("image/jpeg".toMediaTypeOrNull() ?: "image/jpeg".toMediaType())
                )
            }

            val jsonString = gson.toJson(list)
            val dataBody = jsonString.toRequestBody("application/json; charset=utf-8".toMediaTypeOrNull())

            try {
                val response = api.send(token, dataBody, photos)
                response.body()!!
            } finally {
                compressedFiles.forEach { file ->
                    if (file.exists()) {
                        file.delete()
                    }
                }
            }
        }

}