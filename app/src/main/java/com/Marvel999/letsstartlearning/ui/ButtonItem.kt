package com.Marvel999.letsstartlearning.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ButtonListItem(onClick:()-> Unit, title: String){
    Button(modifier = Modifier.fillMaxWidth().padding(horizontal = 15.dp).padding(top = 10.dp),content = {
        Text(title)
    }, onClick = onClick)
}