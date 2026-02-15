package com.Marvel999.letsstartlearning.instagramdemo

import com.Marvel999.letsstartlearning.instagramdemo.model.InstagramImageItem
import retrofit2.http.GET
import retrofit2.http.Query

interface InstagramService {
    @GET("photos")
    suspend fun getFeed(@Query("client_id") clientId: String,
                        @Query("page") page: Int,
                        @Query("per_page") perPage: Int ): List<InstagramImageItem>
}