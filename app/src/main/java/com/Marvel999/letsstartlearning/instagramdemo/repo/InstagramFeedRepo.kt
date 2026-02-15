package com.Marvel999.letsstartlearning.instagramdemo.repo

import com.Marvel999.letsstartlearning.InstagramApplication
import com.Marvel999.letsstartlearning.instagramdemo.InstagramService
import com.Marvel999.letsstartlearning.instagramdemo.model.InstagramImageItem
import com.Marvel999.letsstartlearning.instagramdemo.service.RetrofitBuilder
import com.Marvel999.letsstartlearning.instagramdemo.utils.Constants

class InstagramFeedRepo(): InstagramFeedInterface {
    val retrofit = RetrofitBuilder.getRetrofitBuilder(InstagramApplication.getAppContext())
    val apiService = retrofit.create(InstagramService::class.java)

    override suspend fun getFeed(): List<InstagramImageItem> {
        return apiService.getFeed(clientId = Constants.ACCESS_KEY, page = Constants.page, perPage= 10)
    }


}