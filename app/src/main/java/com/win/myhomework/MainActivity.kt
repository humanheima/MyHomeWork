package com.win.myhomework

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.datepicker.MaterialDatePicker
import com.win.myhomework.databinding.ActivityMainBinding
import com.win.myhomework.ui.RvAdapter
import com.win.myhomework.vm.MainViewModel
import java.text.SimpleDateFormat
import java.util.Date

/**
 * Created by p_dmweidu on 2026/6/1
 * Desc:
 */
class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"

    private lateinit var binding: ActivityMainBinding

    /**
     * store the selected start time and end time in milliseconds,
     * which is used to compare the selected start time and end time
     */
    private var startTimeMilliSeconds: Long = 0
    private var endTimeMilliSeconds: Long = 0

    /**
     * format style: yyyy-MM-dd
     */
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd")

    private val viewModel: MainViewModel by lazy {
        MainViewModel(application)
    }

    /**
     * Adapter for RecyclerView, used to display earthquake data in a list
     */
    private val adapter = RvAdapter()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter.onclickAction = { feature ->
            MapInfoActivity.launch(this)
        }

        observeData()

        initViews()

        setListeners()
    }

    private fun observeData() {
        viewModel.uiState.observe(this) { uiState ->
            binding.progressLoading.visibility = if (uiState.isLoading) {
                android.view.View.VISIBLE
            } else {
                android.view.View.GONE
            }

            uiState.error?.let { errorMessage ->
                Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show()
            }

            uiState.data?.let { data ->
                //Log.d(TAG, "observeData: ${data.metadata}")
                val features = data?.features
                Log.d(TAG, "observeData: features size: ${features?.size}")
                if (features.isNullOrEmpty()) {
                    Toast.makeText(
                        this,
                        "No data found for the selected time range and minimum magnitude",
                        Toast.LENGTH_LONG
                    ).show()
                    adapter.submitList(emptyList())
                    return@let
                }
                adapter.submitList(features)

            }
        }
    }

    private fun initViews() {
        binding.rvList.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        binding.rvList.adapter = adapter
    }

    private fun setListeners() {
        binding.btnSelectStartTime.setOnClickListener {
            showDatePicker(selectStart = true)
        }
        binding.btnSelectEndTime.setOnClickListener {
            showDatePicker(selectStart = false)
        }

        binding.btnSendRequest.setOnClickListener {
            checkParamsAndSendRequest()
        }
    }

    /**
     * check the selected start time, end time and minimum magnitude,
     * and send request if all params are valid
     */
    private fun checkParamsAndSendRequest() {
        if (startTimeMilliSeconds == 0L || endTimeMilliSeconds == 0L) {
            Toast.makeText(this, "Please select start time and end time", Toast.LENGTH_LONG)
                .show()
            return
        }

        if (startTimeMilliSeconds > 0 && endTimeMilliSeconds > 0 && startTimeMilliSeconds > endTimeMilliSeconds) {
            Toast.makeText(this, "Start time cannot be later than end time", Toast.LENGTH_LONG)
                .show()
            return
        }

        val count = binding.etMinimumMagnitude.text.toString().toIntOrNull() ?: 0

        if (count <= 0) {
            Toast.makeText(this, "Minimum magnitude should greater than 0", Toast.LENGTH_LONG)
                .show()
            return
        }

        val startTime = binding.tvStartTime.text.toString()
        val endTime = binding.tvEndTime.text.toString()
        val minMagnitude = count

        viewModel.getMainPageData(startTime, endTime, minMagnitude)
    }

    /**
     * @param selectStart true for select start time, false for select end time
     */
    private fun showDatePicker(selectStart: Boolean = true) {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select Date")
            .setSelection(MaterialDatePicker.todayInUtcMilliseconds()) // 默认选中今天
            .build()

        datePicker.addOnPositiveButtonClickListener { selectedDateMillis ->
            if (selectStart) {
                startTimeMilliSeconds = selectedDateMillis
            } else {
                endTimeMilliSeconds = selectedDateMillis
            }

            if (startTimeMilliSeconds > 0 && endTimeMilliSeconds > 0 && startTimeMilliSeconds > endTimeMilliSeconds) {
                Toast.makeText(this, "Start time cannot be later than end time", Toast.LENGTH_LONG)
                    .show()
                return@addOnPositiveButtonClickListener
            }

            // format style: yyyy-MM-dd
            val date = Date(selectedDateMillis)

            val dateString = dateFormat.format(date)
            if (selectStart) {
                binding.tvStartTime.setText(dateString)
            } else {
                binding.tvEndTime.setText(dateString)
            }
        }

        datePicker.show(supportFragmentManager, "MATERIAL_DATE_PICKER")
    }
}