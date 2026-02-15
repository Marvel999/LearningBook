package com.Marvel999.letsstartlearning.flowApi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.lifecycleScope
import com.Marvel999.letsstartlearning.coroutines.CoroutineScreen
import com.Marvel999.letsstartlearning.coroutines.CoroutinesItem
import com.Marvel999.letsstartlearning.ui.ButtonListItem
import com.Marvel999.letsstartlearning.ui.theme.LetsStartLearningTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class FlowKotlinActivity : ComponentActivity() {

    val learnFlow = LearnFlow()

    val flowList = listOf<FlowItem>(
        FlowItem(id=1, title= "Cold Flow", onclick=  {
            lifecycleScope.launch {
                learnFlow.coldFlow()
            }
        }),
        FlowItem(id=1, title= "Map operator", onclick=  {
            lifecycleScope.launch {
                learnFlow.coldFlowMap()
            }
        }),
        FlowItem(id=1, title= "Filter operator", onclick=  {
            lifecycleScope.launch {
                learnFlow.coldFlowMap()
            }
        }),
        FlowItem(id=1, title= "Reduce operator", onclick=  {
            lifecycleScope.launch {
                learnFlow.coldFlowReduce()
            }
        }),
        FlowItem(id=2, title= "DistinctUntilChanged operator", onclick=  {
            lifecycleScope.launch {
                learnFlow.coldFlowWithDistinct()
            }
        }),
        FlowItem(id=3, title= "FlatMapConcat operator", onclick=  {
            lifecycleScope.launch {
                learnFlow.coldFlowWithFlatMapConcat()
            }
        }),
        FlowItem(id=4, title= "FlatMapLatest operator", onclick=  {
            lifecycleScope.launch {
                learnFlow.coldFlowWithFlatMapLatest()
            }
        }),
        FlowItem(id=5, title= "FlatMapMerge operator", onclick=  {
            lifecycleScope.launch {
                learnFlow.coldFlowWithFlatMapMerge()
            }
        }),
        FlowItem(id=6, title= "Search with Debounce", onclick=  {
            lifecycleScope.launch {
                learnFlow.searchDebounceFlow()
            }
        })
    )

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LetsStartLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
                    TopAppBar(
                        title = { Text("Flow API", color = Color.White) },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Color.Blue, // Example: Use Red or MaterialTheme.colorScheme.primaryContainer
                            titleContentColor = Color.White // Optional: Change title color for visibility
                        ),
                        navigationIcon = {
                            IconButton(
                                onClick = { onBackPressedDispatcher.onBackPressed() },
                                content = {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back_icon",
                                        tint = Color.White
                                    )
                                })
                        })
                }) { innerPadding ->
                    LetsStartLearningTheme {
                        FlowScreen(list= flowList,modifier = Modifier.padding(innerPadding))
                    }
                }
            }
        }
    }

    @Composable
    fun FlowScreen(modifier: Modifier= Modifier, list: List<FlowItem>) {
        LetsStartLearningTheme {
            LazyColumn(modifier= modifier) {
                itemsIndexed(list, key = {_,item-> item.title}){ _,item->
                    ButtonListItem(title = item.title, onClick = item.onclick)
                }
            }
        }
    }

}

data class FlowItem(val id: Int, val title: String, val onclick: () -> Unit)