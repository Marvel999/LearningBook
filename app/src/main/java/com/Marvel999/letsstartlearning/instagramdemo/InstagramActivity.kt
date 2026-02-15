package com.Marvel999.letsstartlearning

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.Marvel999.letsstartlearning.instagramdemo.FeedViewModel
import com.Marvel999.letsstartlearning.instagramdemo.UiState
import com.Marvel999.letsstartlearning.instagramdemo.model.InstagramImageItem
import com.Marvel999.letsstartlearning.instagramdemo.uicompnent.InstagramFeedItem
import com.Marvel999.letsstartlearning.instagramdemo.utils.Constants.isDoNextCall
import com.Marvel999.letsstartlearning.instagramdemo.utils.Constants.mockInstagramImageList
import com.Marvel999.letsstartlearning.instagramdemo.utils.Constants.page
import com.Marvel999.letsstartlearning.ui.theme.LetsStartLearningTheme

class InstagramActivity : ComponentActivity() {
    companion object{
       const val TAG = "MainActivity"
    }
    val  viewModel: FeedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.e(TAG, "getFeedListData before")
          viewModel.getFeedListData()
        Log.e(TAG, "getFeedListData after")

        setContent {
            LetsStartLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val uiState: UiState by viewModel.feedlist.collectAsStateWithLifecycle()

                    Box(modifier = Modifier.fillMaxSize()) {

                        if (uiState.isLoading) {
                            Log.e(TAG, "getFeedListData Loading")
                            CircularProgressIndicator(modifier = Modifier.wrapContentSize().align(
                                Alignment.Center))
                        } else if (uiState.data != null) {
                            Log.e(TAG, "getFeedListData data"+ uiState.data)

                            uiState.data?.let { data ->
                                InstagramFeed(data, loadMore = {
                                    viewModel.loadMoreFeed()
                                })
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InstagramFeed(data: List<InstagramImageItem?>, loadMore:()-> Unit) {
    LetsStartLearningTheme {
        val lazyState = rememberLazyListState()
        LaunchedEffect(lazyState) {
            snapshotFlow {
                lazyState.firstVisibleItemIndex
            }.collect { index ->
                Log.e(InstagramActivity.TAG,"First visible item index: $index"+(index>data.size-6).toString()+" : "
                        +isDoNextCall.toString())
                if(index>data.size-6 && isDoNextCall ){
                    isDoNextCall =  false
                    page++
                    loadMore()
                }
            }

        }
    LazyColumn(state = lazyState) {
        items(items= data){ feed ->
            InstagramFeedItem(
                imageUrl = feed?.urls?.small?:"",
                title = feed?.description?:"NA",
                description = feed?.altDescription?:"NA"
            )
        }
    }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

    LetsStartLearningTheme {
        InstagramFeed(data = mockInstagramImageList, loadMore = {

        })
    }
}