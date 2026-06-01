package com.win.myhomework.vm

import com.win.myhomework.model.MainPageData

/**
 * Created by p_dmweidu on 2026/6/1
 * Desc:
 */
data class MainUIState(
    val isLoading: Boolean = false, // Loading status
    val error: String? = null, // Error status
    val data: MainPageData? = null // normal Data
)