package com.Marvel999.letsstartlearning.flowApi

import android.util.Log
import com.Marvel999.letsstartlearning.flowApi.LearnFlow.Companion.TAG
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flatMapMerge
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.reduce
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class LearnFlow {
    companion object {
        val TAG = "LearnFlow"
    }

    /**
     * Simple cold flow implementation
     * Here flow will start when you start collecting it.
     */
    suspend fun coldFlow() {
        val flow = flow {
            (1..5).forEach {
                delay(500)
                emit(it)
                emit(it)
            }
        }
            .flowOn(Dispatchers.IO)
        flow.collect {
            Log.d(TAG, it.toString())
        }
    }

    /**
     * Reduce operator in flow
     */
    suspend fun coldFlowReduce() {
        val flow = flow {
            (1..5).forEach {
                delay(500)
                emit(it)
                emit(it)
            }
        }
            .flowOn(Dispatchers.IO)
        flow.reduce { ac, value ->
            ac+value
            Log.d(TAG, ac.toString()+" : "+value.toString())
        }
    }

    /**
     * Map operator in flow
     */
    suspend fun coldFlowMap() {
        val flow = flow {
            (1..5).forEach {
                emit(it)
                delay(500)
            }
        }.map { value ->
           value*10
        }
        flow.collect {
            Log.d(TAG, it.toString())
        }
    }

    /**
     * filter operator in flow
     */
    suspend fun coldFlowFilter() {
        val flow = flow {
            (1..5).forEach {
                emit(it)
                delay(500)
            }
        }.filter { value ->
            if (value>3)
                return@filter true
            else
                return@filter false
        }
        flow.collect {
            Log.d(TAG, it.toString())
        }
    }

    suspend fun coldFlowWithDistinct() {
        val flow = flow {
            (1..5).forEach {
                delay(500)
                emit(it)
                emit(it)
            }
        }
            .distinctUntilChanged()
            .flowOn(Dispatchers.IO)
        flow.collect {
            Log.d(TAG, it.toString())
        }
    }

    suspend fun coldFlowWithFlatMapLatest() {
        val flow = flow {
            (1..5).forEach {
                delay(500)
                emit(it)
            }
        }
            .flatMapLatest {
                flow {
                    delay(1000)
                    emit(it * 100)
                }
            }
        flow.collect {
            Log.d(TAG, it.toString())
        }
    }


    suspend fun coldFlowWithFlatMapConcat() {
        val flow = flow {
            (1..5).forEach {
                delay(500)
                emit(it)
            }
        }
            .flatMapConcat {
                flow {
                    delay(1000)
                    emit(it * 100)
                }
            }
        flow.collect {
            Log.d(TAG, it.toString())
        }
    }

    suspend fun coldFlowWithFlatMapMerge() {
        val flow = flow {
            (1..5).forEach {
                delay(500)
                emit(it)
            }
        }
            .flatMapMerge {
                flow {
                    delay(1000)
                    emit(it * 100)
                }
            }
        flow.collect {
            Log.d(TAG, it.toString())
        }
    }


    /**
     * Search debounce Implementation by flow
     */
    suspend fun searchDebounceFlow() {
        flow {
            (1..15).forEach {
                delay(100)
                emit(it)
                emit(it + 100)
                delay(500)
            }
        }
            .filter {
                if (it > 5) {
                    return@filter true
                } else {
                    return@filter false
                }
            }
            .distinctUntilChanged()
            .debounce(300)
            .flatMapMerge { value ->
                flow {
                    emit(value)
                }

            }
            .collect {
                Log.d(TAG, "API CALL " + it.toString())

            }

    }


}


/**
 * Our custom debounce in Android
 */
class Debounce(private val coroutineScope: CoroutineScope, private val waitTime: Long) {
    var job: Job? = null
    var oldSearchKey: String? = null
    fun post(searchKey: String, block: () -> Unit) {
        if (job != null)
            job?.cancel()

        if (!oldSearchKey.equals(searchKey)) {
            oldSearchKey = searchKey
            job = coroutineScope.launch {
                delay(waitTime)
                block()
            }
        }
    }
}

/**
 * Testing custom Debounced
 */
fun main() {
    runBlocking {

        val debounce = Debounce(CoroutineScope(Dispatchers.IO + CoroutineName("Debounce")), 300L)
        delay(200)
        debounce.post("M") {
            Log.d(TAG, "Search:- M")
        }
        delay(250)
        debounce.post("Ma") {
            Log.d(TAG, "Search:- Ma")
        }
        delay(300)
        debounce.post("Man") {
            Log.d(TAG, "Search:- Man")
        }
        delay(350)
        debounce.post("Mani") {
            Log.d(TAG, "Search:- Mani")
        }
        delay(150)
        debounce.post("Manish") {
            Log.d(TAG, "Search:- Manish")
        }


    }
}


/**
 * @distinctUntilChanged -> it will only return  the distinct value
 */
class Distinct() {
    var lastValue: Int = 0;
    fun distinctUntilChanged(newValue: Flow<Int>) {
        newValue.filter {
            if (it != lastValue) {
                lastValue = it;
                return@filter false
            } else {
                return@filter true
            }
        }
    }
}