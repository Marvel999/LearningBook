package com.Marvel999.letsstartlearning.instagramdemo.service

import android.content.Context
import com.Marvel999.letsstartlearning.instagramdemo.InstagramService
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitBuilder {
    fun getRetrofitBuilder(context: Context?): Retrofit{
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory()) // Needed if not using codegen for all classes
            .build()

        val client =
            context?.let {
                OkHttpClient.Builder()
                    .addInterceptor(ChuckerInterceptor(it))
            }
                ?.build()

        val retrofit = Retrofit.Builder()
            .client(client)
            .baseUrl("https://api.unsplash.com")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
        return retrofit
    }

}