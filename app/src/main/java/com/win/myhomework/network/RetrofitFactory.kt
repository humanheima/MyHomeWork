package com.win.myhomework.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Created by p_dmweidu on 2026/6/1
 * Desc:
 */
object RetrofitFactory {

    /**
     * https://earthquake.usgs.gov/fdsnws/event/1/query?format=geojson&starttime=2023-01-01&endtime=2024-01-01&minmagnitude=7
     */
    private const val BASE_URL = "https://earthquake.usgs.gov/"

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(OkHttpClient.Builder().build())
            .addConverterFactory(GsonConverterFactory.create())        // Gson
            .build()
    }

}