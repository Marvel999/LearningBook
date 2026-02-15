package com.Marvel999.letsstartlearning.instagramdemo.model


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import androidx.annotation.Keep

@Keep
@JsonClass(generateAdapter = true)
data class Urls(
    @Json(name = "full")
    val full: String?= null,
    @Json(name = "raw")
    val raw: String?= null,
    @Json(name = "regular")
    val regular: String?= null,
    @Json(name = "small")
    val small: String?= null,
    @Json(name = "small_s3")
    val smallS3: String?= null,
    @Json(name = "thumb")
    val thumb: String?= null
)