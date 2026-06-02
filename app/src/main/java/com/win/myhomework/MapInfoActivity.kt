package com.win.myhomework

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import androidx.appcompat.app.AppCompatActivity
import com.amap.api.maps.AMap
import com.amap.api.maps.MapView
import com.win.myhomework.databinding.ActivityMapInfoBinding


class MapInfoActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMapInfoBinding

    private val mapView: MapView by lazy { binding.mapView }

    private var aMap: AMap? = null

    companion object {

        /**
         * location info
         */
        fun launch(context: Context) {
            val starter = Intent(context, MapInfoActivity::class.java)
            context.startActivity(starter)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMapInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        mapView.onCreate(savedInstanceState)

        if (aMap == null) {
            aMap = mapView.getMap()
        }
    }


    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onSaveInstanceState(outState: Bundle, outPersistentState: PersistableBundle) {
        super.onSaveInstanceState(outState, outPersistentState)
        mapView.onSaveInstanceState(outState)
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView.onDestroy()
    }
}