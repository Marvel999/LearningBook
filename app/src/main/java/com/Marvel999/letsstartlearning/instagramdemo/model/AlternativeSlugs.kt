package com.Marvel999.letsstartlearning.instagramdemo.model


import androidx.annotation.Keep
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@Keep
@JsonClass(generateAdapter = true)
data class AlternativeSlugs(
    @Json(name = "de")
    val de: String?= null,
    @Json(name = "en")
    val en: String?= null,
    @Json(name = "es")
    val es: String?= null,
    @Json(name = "fr")
    val fr: String?= null,
    @Json(name = "id")
    val id: String?= null,
    @Json(name = "it")
    val `it`: String?= null,
    @Json(name = "ja")
    val ja: String?= null,
    @Json(name = "ko")
    val ko: String?= null,
    @Json(name = "pt")
    val pt: String?= null
)