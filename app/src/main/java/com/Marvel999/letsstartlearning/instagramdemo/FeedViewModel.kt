package com.Marvel999.letsstartlearning.instagramdemo

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Marvel999.letsstartlearning.InstagramApplication
import com.Marvel999.letsstartlearning.instagramdemo.model.InstagramImageItem
import com.Marvel999.letsstartlearning.instagramdemo.repo.InstagramFeedRepo
import com.Marvel999.letsstartlearning.instagramdemo.utils.Constants.isDoNextCall
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.lang.Exception

class FeedViewModel: ViewModel() {
    companion object{
        const val TAG = "FeedViewModel"
    }
    val repo = InstagramFeedRepo()
    val _feedlist = MutableStateFlow(UiState(isLoading = true))
    val feedlist: StateFlow<UiState> = _feedlist

    fun getFeedListData(){
        viewModelScope.launch(Dispatchers.IO+ SupervisorJob()+ CoroutineName("")) {
            if (feedlist.value.data==null) {
                try {
                    val feedList = repo.getFeed();
                    isDoNextCall = true
                    Log.d(TAG,"getFeed data befoe:"+_feedlist.value.data)
                    _feedlist.value = _feedlist.value.copy(data = feedList, isLoading = false)
                    Log.d(TAG,"getFeed data after:"+feedlist.value.data)

                }catch (e: Exception){
                    isDoNextCall = true
                    _feedlist.value = _feedlist.value.copy(data = null, isLoading = false, error = e.message )

                    Log.d(TAG,"getFeed Exception:"+e.message)
                    Log.d(TAG,"getFeed Exception:"+e.toString())
                }

            }else{
                Log.d(TAG,"Data is already persent")
            }

        }
    }

    fun loadMoreFeed() {
        viewModelScope.launch(Dispatchers.IO + SupervisorJob() + CoroutineName("")) {
                try {
                    val feedList = repo.getFeed();
                    isDoNextCall = true
                    Log.d(TAG, "getFeed data befoe:" + _feedlist.value.data)
                    _feedlist.value = _feedlist.value.copy(data = feedlist.value.data?.plus(feedList), isLoading = false)
                    Log.d(TAG, "getFeed data after:" + feedlist.value.data)

                } catch (e: Exception) {
                    isDoNextCall = true
                    _feedlist.value =
                        _feedlist.value.copy(data = null, isLoading = false, error = e.message)

                    Log.d(TAG, "getFeed Exception:" + e.message)
                    Log.d(TAG, "getFeed Exception:" + e.toString())
                }
        }
    }
}

data class UiState(
    val data:List<InstagramImageItem?>? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)