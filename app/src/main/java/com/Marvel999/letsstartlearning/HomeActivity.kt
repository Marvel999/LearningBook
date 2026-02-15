package com.Marvel999.letsstartlearning

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.Marvel999.letsstartlearning.coroutines.CoroutinesActivity
import com.Marvel999.letsstartlearning.flowApi.FlowKotlinActivity
import com.Marvel999.letsstartlearning.instagramdemo.FeedViewModel
import com.Marvel999.letsstartlearning.ui.ButtonListItem
import com.Marvel999.letsstartlearning.ui.theme.LetsStartLearningTheme
import java.util.concurrent.Flow
import kotlin.getValue

class HomeActivity : ComponentActivity() {
    companion object{
        const val TAG = "HomeActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val homeList: List<HomeData> = listOf(
            HomeData(id=1,"InstagramFeed", intent = Intent(this, InstagramActivity::class.java)),
            HomeData(id=2,"Learn Coroutines", intent = Intent(this, CoroutinesActivity::class.java)),
            HomeData(id=3,"Learn Flow API", intent = Intent(this, FlowKotlinActivity::class.java)),
            )
        setContent {

            val intent= Intent(this, InstagramActivity::class.java)
                HomeScreen(homeList)

        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun HomeScreen(homeListData: List<HomeData>){
        LetsStartLearningTheme {
            Scaffold(topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Blue, // Example: Use Red or MaterialTheme.colorScheme.primaryContainer
                        titleContentColor = Color.White // Optional: Change title color for visibility
                    ),
                    title = { Text("HomeScreen", color = Color.White) }
                )
            }, content = {
                Column(modifier = Modifier.fillMaxSize().padding(top = 100.dp)) {
                    LazyColumn {
                        itemsIndexed(
                            items = homeListData,
                            key = { _, item -> item.id }) { _, item ->
                            ButtonListItem(title = item.title, onClick = {
                                startActivity((item.intent))
                            })
                        }
                    }
                }
            })
        }
    }
}

data class HomeData(val id: Int, val title: String, val intent: Intent)