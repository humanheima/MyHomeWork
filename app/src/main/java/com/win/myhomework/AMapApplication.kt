package com.win.myhomework

import android.app.Application
import com.amap.api.location.AMapLocationClient
import com.amap.api.maps.MapsInitializer

/**
 * Created by p_dmweidu on 2026/6/2
 * Desc: For displaying map, we need to create a custom Application class to initialize the AMap SDK with privacy compliance settings.
 * This is required for AMap SDK version 8.1.0 and above, otherwise the map will not display.
 *
 * https://lbs.amap.com/api/android-sdk/guide/create-project/dev-attention#t2
 */
class AMapApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        MapsInitializer.updatePrivacyShow(this, true, true)
        MapsInitializer.updatePrivacyAgree(this, true)

        AMapLocationClient.updatePrivacyShow(this, true, true)
        AMapLocationClient.updatePrivacyAgree(this, true)
    }
}

