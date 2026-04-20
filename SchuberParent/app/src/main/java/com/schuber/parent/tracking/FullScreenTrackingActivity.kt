package com.schuber.parent.tracking

import android.animation.ValueAnimator
import android.graphics.Color
import android.os.Bundle
import android.view.animation.LinearInterpolator
import androidx.activity.viewModels
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.*
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.Constants
import com.schuber.parent.databinding.ActivityFullScreenTrackingBinding

class FullScreenTrackingActivity : BaseActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityFullScreenTrackingBinding
    private val viewModel: TrackingViewModel by viewModels()
    private var googleMap: GoogleMap? = null
    private var vanMarker: Marker? = null
    private var currentPos = LatLng(12.9352, 77.6245)
    private val schoolLatLng = LatLng(12.9716, 77.7499)
    private val homeLatLng = LatLng(12.9352, 77.6245)

    override fun getLayoutResId() = R.layout.activity_full_screen_tracking

    override fun initViews() {
        binding = ActivityFullScreenTrackingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val mapFrag = supportFragmentManager.findFragmentById(R.id.fullMap) as SupportMapFragment
        mapFrag.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.apply {
            setMapStyle(MapStyleOptions.loadRawResourceStyle(this@FullScreenTrackingActivity, R.raw.map_style_dark))
            uiSettings.isCompassEnabled = true
            uiSettings.isZoomControlsEnabled = false
        }
        // Markers
        map.addMarker(MarkerOptions().position(homeLatLng).title("Home")
            .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)))
        map.addMarker(MarkerOptions().position(schoolLatLng).title("School")
            .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)))
        vanMarker = map.addMarker(MarkerOptions().position(homeLatLng).title("Van")
            .icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_van_marker))
            .anchor(0.5f, 0.5f).flat(true))

        // Route polyline
        map.addPolyline(PolylineOptions()
            .add(homeLatLng, LatLng(12.9430, 77.6430), LatLng(12.9600, 77.6900), schoolLatLng)
            .width(8f).color(Color.parseColor("#FF9800"))
            .pattern(listOf(Dash(20f), Gap(10f))))

        map.moveCamera(CameraUpdateFactory.newLatLngZoom(homeLatLng, 13f))
        viewModel.startTracking()
    }

    override fun setupObservers() {
        viewModel.vanStatus.observe(this) { status ->
            val newPos = LatLng(status.lat, status.lng)
            animateMarker(vanMarker, currentPos, newPos)
            currentPos = newPos
            googleMap?.animateCamera(CameraUpdateFactory.newLatLng(newPos), 800, null)
            binding.tvStatusText.text = status.displayText
        }
        viewModel.etaText.observe(this) { binding.tvEta.text = it }
        viewModel.speedText.observe(this) { binding.tvSpeed.text = it }
    }

    override fun setupListeners() {
        binding.btnRecenter.setOnClickListener {
            googleMap?.animateCamera(CameraUpdateFactory.newLatLngZoom(currentPos, Constants.MAP_ZOOM_DEFAULT))
        }
        binding.btnZoomIn.setOnClickListener { googleMap?.animateCamera(CameraUpdateFactory.zoomIn()) }
        binding.btnZoomOut.setOnClickListener { googleMap?.animateCamera(CameraUpdateFactory.zoomOut()) }
    }

    private fun animateMarker(marker: Marker?, from: LatLng, to: LatLng) {
        marker ?: return
        ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 1200
            interpolator = LinearInterpolator()
            addUpdateListener { anim ->
                val f = anim.animatedFraction
                marker.position = LatLng(
                    from.latitude + f * (to.latitude - from.latitude),
                    from.longitude + f * (to.longitude - from.longitude)
                )
            }
            start()
        }
    }

    override fun onDestroy() { super.onDestroy(); viewModel.stopTracking() }
}
