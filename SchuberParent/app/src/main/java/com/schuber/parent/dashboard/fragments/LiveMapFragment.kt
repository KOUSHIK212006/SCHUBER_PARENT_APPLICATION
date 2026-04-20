package com.schuber.parent.dashboard.fragments

import android.animation.ValueAnimator
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.*
import com.schuber.parent.R
import com.schuber.parent.common.Constants
import com.schuber.parent.dashboard.HomeDashboardViewModel

class LiveMapFragment : Fragment(), OnMapReadyCallback {

    private val viewModel: HomeDashboardViewModel by activityViewModels()
    private var googleMap: GoogleMap? = null
    private var vanMarker: Marker? = null
    private var pickupMarker: Marker? = null
    private var schoolMarker: Marker? = null
    private var routePolyline: Polyline? = null
    private var currentVanLat = 12.9352
    private var currentVanLng = 77.6245

    // Mock fixed locations
    private val pickupLatLng = LatLng(12.9352, 77.6245)
    private val schoolLatLng = LatLng(12.9716, 77.7499)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_live_map, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val mapFragment = childFragmentManager
            .findFragmentById(R.id.map) as? SupportMapFragment
        mapFragment?.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.apply {
            setMapStyle(MapStyleOptions.loadRawResourceStyle(requireContext(), R.raw.map_style_dark))
            uiSettings.apply {
                isZoomControlsEnabled = false
                isMyLocationButtonEnabled = false
                isCompassEnabled = true
                isScrollGesturesEnabled = true
                isZoomGesturesEnabled = true
            }
        }
        setupMapMarkers()
        drawMockRoute()
        observeVanStatus()
    }

    private fun setupMapMarkers() {
        googleMap?.let { map ->
            // Pickup marker
            pickupMarker = map.addMarker(
                MarkerOptions()
                    .position(pickupLatLng)
                    .title("Pickup Point")
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN))
                    .snippet("Home")
            )
            // School marker
            schoolMarker = map.addMarker(
                MarkerOptions()
                    .position(schoolLatLng)
                    .title("School")
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE))
                    .snippet("Delhi Public School, Whitefield")
            )
            // Van marker
            vanMarker = map.addMarker(
                MarkerOptions()
                    .position(pickupLatLng)
                    .title("School Van")
                    .icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_van_marker))
                    .anchor(0.5f, 0.5f)
                    .flat(true)
            )
            // Initial camera
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(pickupLatLng, Constants.MAP_ZOOM_DEFAULT))
        }
    }

    private fun drawMockRoute() {
        val routePoints = listOf(
            pickupLatLng,
            LatLng(12.9358, 77.6260),
            LatLng(12.9375, 77.6310),
            LatLng(12.9420, 77.6540),
            LatLng(12.9500, 77.6820),
            LatLng(12.9600, 77.7100),
            LatLng(12.9680, 77.7350),
            schoolLatLng
        )
        routePolyline = googleMap?.addPolyline(
            PolylineOptions()
                .addAll(routePoints)
                .width(8f)
                .color(Color.parseColor("#FF9800"))
                .geodesic(true)
                .pattern(listOf(Dash(20f), Gap(10f)))
        )
    }

    private fun observeVanStatus() {
        viewModel.vanStatus.observe(viewLifecycleOwner) { status ->
            val newPos = LatLng(status.lat, status.lng)
            animateMarker(vanMarker, LatLng(currentVanLat, currentVanLng), newPos)
            currentVanLat = status.lat
            currentVanLng = status.lng
            // Follow van camera
            googleMap?.animateCamera(
                CameraUpdateFactory.newLatLng(newPos),
                600,
                null
            )
        }
    }

    private fun animateMarker(marker: Marker?, from: LatLng, to: LatLng) {
        marker ?: return
        val animator = ValueAnimator.ofFloat(0f, 1f).apply {
            duration = 1000
            interpolator = LinearInterpolator()
            addUpdateListener { anim ->
                val fraction = anim.animatedFraction
                val lat = from.latitude + fraction * (to.latitude - from.latitude)
                val lng = from.longitude + fraction * (to.longitude - from.longitude)
                marker.position = LatLng(lat, lng)
            }
        }
        animator.start()
    }

    fun zoomIn() { googleMap?.animateCamera(CameraUpdateFactory.zoomIn()) }
    fun zoomOut() { googleMap?.animateCamera(CameraUpdateFactory.zoomOut()) }
    fun centerOnVan() {
        vanMarker?.position?.let {
            googleMap?.animateCamera(CameraUpdateFactory.newLatLngZoom(it, Constants.MAP_ZOOM_DEFAULT))
        }
    }
}
