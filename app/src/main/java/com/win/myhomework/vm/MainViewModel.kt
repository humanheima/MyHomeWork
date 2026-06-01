package com.win.myhomework.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.win.myhomework.network.NetInterface
import com.win.myhomework.network.RetrofitFactory
import kotlinx.coroutines.launch


/**
 * Created by p_dmweidu on 2026/6/1
 * Desc:
 */
class MainViewModel(val app: Application) : AndroidViewModel(app) {

    private val _uiState = MutableLiveData<MainUIState>(MainUIState())
    val uiState: LiveData<MainUIState> = _uiState

    /**
     * @param starttime  the start time
     * @param endtime  the end time
     * @param minmagnitude the minimum magnitude
     */
    fun getMainPageData(starttime: String, endtime: String, minmagnitude: Int) {
        _uiState.value = _uiState.value?.copy(
            isLoading = true,
            error = null
        )

        viewModelScope.launch {
            try {
                val pageData = RetrofitFactory.retrofit
                    .create(NetInterface::class.java)
                    .getMainPageData("geojson", starttime, endtime, minmagnitude)

                _uiState.value = _uiState.value?.copy(
                    isLoading = false,
                    error = null,
                    data = pageData
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value?.copy(
                    isLoading = false,
                    error = e.message ?: "Network error! Please try again",
                    data = null
                )
            }

        }
    }


}