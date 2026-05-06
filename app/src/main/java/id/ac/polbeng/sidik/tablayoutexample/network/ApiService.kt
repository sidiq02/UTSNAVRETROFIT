package id.ac.polbeng.sidik.tablayoutexample.network

import id.ac.polbeng.sidik.tablayoutexample.model.PersonResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query
interface ApiService {

    @GET("persons")
    fun getPersons(
        @Query("_quantity") quantity: Int,
        @Query("_locale") locale: String,
        @Query("_gender") gender: String
    ): Call<PersonResponse>
}