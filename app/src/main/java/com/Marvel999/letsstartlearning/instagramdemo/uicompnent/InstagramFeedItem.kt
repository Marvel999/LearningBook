package com.Marvel999.letsstartlearning.instagramdemo.uicompnent

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.Marvel999.letsstartlearning.R
import com.Marvel999.letsstartlearning.ui.theme.LetsStartLearningTheme
import com.bumptech.glide.Glide
import com.skydoves.landscapist.ImageOptions
import com.skydoves.landscapist.glide.GlideImage

@Composable
fun InstagramFeedItem(imageUrl: String, title: String, description: String) {


    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .padding(horizontal = 5.dp, vertical = 5.dp)
    ) {

        GlideImage(
            imageModel = { imageUrl },
            requestBuilder = { Glide.with(LocalContext.current.applicationContext).asDrawable() },
            previewPlaceholder = painterResource(R.drawable.img_placeholder_image),
            imageOptions = ImageOptions(alignment = Alignment.Center, contentScale = ContentScale.Crop),
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        Text(
            text = title,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = description,
            overflow = TextOverflow.Ellipsis,
            maxLines = 2,
            style = MaterialTheme.typography.bodyMedium
        )
    }

}


@Preview
@Composable
fun InstagramFeedItemImagePreview() {
    LetsStartLearningTheme {
        InstagramFeedItem(
            "https://picsum.photos/200/300",
            title = "Sample",
            description = "testing"
        )
    }
}