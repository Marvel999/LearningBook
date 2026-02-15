package com.Marvel999.letsstartlearning.coroutines

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.Marvel999.letsstartlearning.ui.ButtonListItem
import com.Marvel999.letsstartlearning.ui.theme.LetsStartLearningTheme
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.w3c.dom.Text

class CoroutinesActivity : ComponentActivity() {

    val coroutinesLearn = CoroutinesLearn()
    val coroutinesList = listOf(
        CoroutinesItem(id = 1, title = "someLongRunTask1", onclick = {
            runSomething()
        }),
        CoroutinesItem(id = 2, title = "runSomethingIO", onclick = {
            runSomethingIO()
        }),
        CoroutinesItem(id = 2, title = "runOnMainImmediateThread", onclick = {
            runOnMainImmediateThread()
        })
    )

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LetsStartLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
                    TopAppBar(
                        title = { Text("Coroutines", color = Color.White) },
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
                        CoroutineScreen(
                            list = coroutinesList,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }

    fun runSomething() {
        Log.d(CoroutinesLearn.TAG, "runSomething1 before")
        lifecycleScope.launch {
            coroutinesLearn.someLongRunTask1()
        }
        Log.d(CoroutinesLearn.TAG, "runSomething1 after")

    }

    fun runSomethingIO() {
        Log.d(CoroutinesLearn.TAG, "runSomething1 before")
        lifecycleScope.launch(Dispatchers.IO+ SupervisorJob()+ CoroutineName("runSomethingIO")) {
            coroutinesLearn.someLongRunTask1()
        }
        Log.d(CoroutinesLearn.TAG, "runSomething1 after")
    }

    fun runOnMainImmediateThread() {
        lifecycleScope.launch {
            coroutinesLearn.someLongRunTaskOnMainImmediate()
        }
    }
}

@Composable
fun CoroutineScreen(modifier: Modifier = Modifier, list: List<CoroutinesItem>) {
    LetsStartLearningTheme {
        LazyColumn(modifier = modifier) {
            itemsIndexed(list, key = { _, item -> item.title }) { _, item ->
                ButtonListItem(title = item.title, onClick = item.onclick)
            }
        }
    }
}

data class CoroutinesItem(val id: Int, val title: String, val onclick: () -> Unit)