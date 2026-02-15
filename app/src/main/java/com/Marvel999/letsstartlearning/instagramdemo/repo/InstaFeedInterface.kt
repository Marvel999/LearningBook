package com.Marvel999.letsstartlearning.instagramdemo.repo

import com.Marvel999.letsstartlearning.instagramdemo.model.InstagramImageItem

interface InstagramFeedInterface {
    suspend fun getFeed(): List<InstagramImageItem>
}