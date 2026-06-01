package com.win.myhomework.network

import com.win.myhomework.model.MainPageData
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Created by p_dmweidu on 2026/6/1
 * Desc:
 */
interface NetInterface {


    /**
     * format=geojson&starttime=2023-01-01&endtime=2024-01-01&minmagnitude=7
     * @param format data format
     * @param starttime start time
     * @param endtime  end time
     * @param minmagnitude minimum magnitude
     */
    @GET("fdsnws/event/1/query")
    suspend fun getMainPageData(
        @Query("format") format: String,
        @Query("starttime") starttime: String,
        @Query("endtime") endtime: String,
        @Query("minmagnitude") minmagnitude: Int
    ): MainPageData

}