package com.Marvel999.letsstartlearning.instagramdemo.utils

import com.Marvel999.letsstartlearning.instagramdemo.model.AlternativeSlugs
import com.Marvel999.letsstartlearning.instagramdemo.model.InstagramImageItem
import com.Marvel999.letsstartlearning.instagramdemo.model.Urls

object Constants {

    var page =1;

    var isDoNextCall = false
    val ACCESS_KEY = "jlb_q3UItZzLC_5Nm3LxZpDM0eik65D0bcd96BtcPB8"

    val mockInstagramImageList = listOf(

        InstagramImageItem(
            id = "RJ0v-mj0Yxs",
            slug = "skincare-products-on-shelf",
            createdAt = "2024-01-15T10:20:30Z",
            updatedAt = "2024-01-16T08:10:00Z",
            promotedAt = "2024-01-16T09:00:00Z",
            width = 4000,
            height = 6000,
            color = "#E0E0E0",
            blurHash = "LKO2?U%2Tw=w]~RBVZRi};RPxuwH",
            description = "Aesthetic skincare products arranged on shelves",
            altDescription = "Bottles of skincare products displayed on shelves",
            breadcrumbs = emptyList(),

            alternativeSlugs = AlternativeSlugs(
                de = "hautpflegeprodukte-im-regal",
                en = "skincare-products-on-shelf",
                es = "productos-para-el-cuidado-de-la-piel",
                fr = "produits-de-soin-sur-etagere",
                id = "produk-perawatan-kulit",
                it = "prodotti-per-la-cura-della-pelle",
                ja = "スキンケア製品",
                ko = "스킨케어-제품",
                pt = "produtos-de-cuidados-com-a-pele"
            ),

            urls = Urls(
                raw = "https://images.unsplash.com/photo-1768881187102-ca0131989c8a",
                full = "https://images.unsplash.com/photo-1768881187102-ca0131989c8a?fm=jpg&q=80",
                regular = "https://images.unsplash.com/photo-1768881187102-ca0131989c8a?w=1080",
                small = "https://images.unsplash.com/photo-1768881187102-ca0131989c8a?w=400",
                thumb = "https://images.unsplash.com/photo-1768881187102-ca0131989c8a?w=200",
                smallS3 = "https://s3.us-west-2.amazonaws.com/images.unsplash.com/small/photo-1768881187102-ca0131989c8a"
            )
        ),

        InstagramImageItem(
            id = "K2OKbwVYBzE",
            slug = "modern-city-street-autumn",
            createdAt = "2024-01-10T09:00:00Z",
            updatedAt = "2024-01-11T11:30:00Z",
            promotedAt = "2024-01-11T12:00:00Z",
            width = 4200,
            height = 2800,
            color = "#A0522D",
            blurHash = "L9ASD*Rj00%M~qIUj[RjM{RjM{",
            description = "A modern city street during autumn",
            altDescription = "Modern building on a city street with autumn trees",
            breadcrumbs = emptyList(),

            alternativeSlugs = AlternativeSlugs(
                de = "moderne-stadtstrasse-im-herbst",
                en = "modern-city-street-autumn",
                es = "calle-moderna-en-otono",
                fr = "rue-moderne-en-automne",
                id = "jalan-kota-modern-musim-gugur",
                it = "strada-moderna-in-autunno",
                ja = "秋の街並み",
                ko = "가을-도시-거리",
                pt = "rua-moderna-no-outono"
            ),

            urls = Urls(
                raw = "https://images.unsplash.com/photo-1768873494900-3b666f8625e0",
                full = "https://images.unsplash.com/photo-1768873494900-3b666f8625e0?fm=jpg&q=80",
                regular = "https://images.unsplash.com/photo-1768873494900-3b666f8625e0?w=1080",
                small = "https://images.unsplash.com/photo-1768873494900-3b666f8625e0?w=400",
                thumb = "https://images.unsplash.com/photo-1768873494900-3b666f8625e0?w=200",
                smallS3 = "https://s3.us-west-2.amazonaws.com/images.unsplash.com/small/photo-1768873494900-3b666f8625e0"
            )
        ),

        InstagramImageItem(
            id = "sFEcIgnhxnw",
            slug = "venice-canal-sunrise",
            createdAt = "2024-01-05T06:45:00Z",
            updatedAt = "2024-01-06T07:00:00Z",
            promotedAt = "2024-01-06T08:00:00Z",
            width = 3800,
            height = 5700,
            color = "#4A6FA5",
            blurHash = "LHEy~q9F01Rj~qIUj[Rj00RjM{",
            description = "Romantic morning view of Venice canals",
            altDescription = "Boat on canal with buildings at sunrise",
            breadcrumbs = emptyList(),

            alternativeSlugs = AlternativeSlugs(
                de = "venedig-kanal-sonnenaufgang",
                en = "venice-canal-sunrise",
                es = "canal-de-venecia-al-amanecer",
                fr = "canal-de-venise-au-lever-du-soleil",
                id = "kanal-venesia-saat-matahari-terbit",
                it = "canale-di-venezia-all-alba",
                ja = "ヴェネツィアの運河",
                ko = "베니스-운하-일출",
                pt = "canal-de-veneza-ao-nascer-do-sol"
            ),

            urls = Urls(
                raw = "https://images.unsplash.com/photo-1768893517908-5661476bc1d4",
                full = "https://images.unsplash.com/photo-1768893517908-5661476bc1d4?fm=jpg&q=80",
                regular = "https://images.unsplash.com/photo-1768893517908-5661476bc1d4?w=1080",
                small = "https://images.unsplash.com/photo-1768893517908-5661476bc1d4?w=400",
                thumb = "https://images.unsplash.com/photo-1768893517908-5661476bc1d4?w=200",
                smallS3 = "https://s3.us-west-2.amazonaws.com/images.unsplash.com/small/photo-1768893517908-5661476bc1d4"
            )
        )
    )

}