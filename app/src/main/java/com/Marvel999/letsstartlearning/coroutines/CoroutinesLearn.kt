package com.Marvel999.letsstartlearning.coroutines

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext

class CoroutinesLearn{
    companion object{
        const val TAG = "CoroutinesLearn"
    }
    suspend fun someLongRunTask1(){
        Log.d(TAG, "someLongRunTask1 before")
        withContext(Dispatchers.IO){
            Log.d(TAG, "someLongRunTask1 in IO")
            delay(2000)
        }
        Log.d(TAG, "someLongRunTask1 after")
    }

    suspend fun someLongRunTaskOnMainImmediate (){
        Log.d(TAG, "someLongRunTask1 before")
        withContext(Dispatchers.Main.immediate){
            Log.d(TAG, "someLongRunTask1 in Main.immediate")
            delay(2000)
        }
        Log.d(TAG, "someLongRunTask1 after")
    }
}