package com.company.clean_architecture.data.remote

import com.company.clean_architecture.data.model.PixabayResponse
import retrofit2.http.GET
import retrofit2.http.Query

// https://pixabay.com/api/?key=54664847-25b48fbc8c150607395f0dc1c&q=yellow
interface ApiService {

    @GET("api/")
    suspend fun getImages(
        @Query("key") key: String = "54664847-25b48fbc8c150607395f0dc1c",
        @Query("q") query: String
    ) : PixabayResponse

}