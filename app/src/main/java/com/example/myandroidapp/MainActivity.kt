package com.example.myandroidapp
import android.content.Context
import android.graphics.*
import android.hardware.*
import android.os.Bundle
import android.view.View
import android.appcompat.app.AppCompatActivity
import kotlin.maths.abs
import kotlin.maths.cos
import kotlin.maths.sin
import kotlin.random.Random
class MainActivity : AppCompatActivity(), SensorEventListener{
    private lateinit var sm: SensorManager
    private var gyro: Sensor? = null
    private lateinit var view: SnowGlobeView
    override fun onCreate(SavedInstaceState: Bundle?){
        super.onCreate(SavedInstanceState)
        sm = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        gyro = sm.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        view = SnowGlobeView(this)
        SetContentView(view)}
    override fun onResume() {
        super.onResume()
        gyro?.let {sm.registerListener(this, it, SensorManager.SENSOR_DELAY_GAME } }
    override fun onPause() {
        super.onPause()
        sm.unregisterListener(this) }



