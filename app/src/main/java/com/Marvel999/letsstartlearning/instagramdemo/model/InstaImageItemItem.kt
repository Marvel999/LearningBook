package com.Marvel999.letsstartlearning.instagramdemo.model


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import androidx.annotation.Keep

@Keep
@JsonClass(generateAdapter = true)
data class InstagramImageItem(
    @Json(name = "alt_description")
    val altDescription: String?= null,
    @Json(name = "alternative_slugs")
    val alternativeSlugs: AlternativeSlugs?= null,
    @Json(name = "blur_hash")
    val blurHash: String?= null,
    @Json(name = "breadcrumbs")
    val breadcrumbs: List<Any?>?= null,
    @Json(name = "color")
    val color: String?= null,
    @Json(name = "created_at")
    val createdAt: String?= null,
    @Json(name = "description")
    val description: String?= null,
    @Json(name = "height")
    val height: Int= 0,
    @Json(name = "id")
    val id: String?= null,
    @Json(name = "promoted_at")
    val promotedAt: String?= null,
    @Json(name = "slug")
    val slug: String?= null,
    @Json(name = "updated_at")
    val updatedAt: String?= null,
    @Json(name = "urls")
    val urls: Urls?= null,
    @Json(name = "width")
    val width: Int= 0
)