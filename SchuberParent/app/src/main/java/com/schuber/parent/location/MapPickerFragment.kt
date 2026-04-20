package com.schuber.parent.location

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.schuber.parent.R
import com.schuber.parent.common.Constants
import com.schuber.parent.common.LocationHelper
import com.schuber.parent.databinding.FragmentMapPickerBinding

class MapPickerFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentMapPickerBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PickupDropViewModel by activityViewModels()
    private var googleMap: GoogleMap? = null
    private var currentLat = 12.9352
    private var currentLng = 77.6245
    private lateinit var locationHelper: LocationHelper

    // MODE: "pickup" or "drop"
    var mode: String = "pickup"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMapPickerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        locationHelper = LocationHelper(requireContext())
        val mapFrag = childFragmentManager.findFragmentById(R.id.pickerMap) as SupportMapFragment
        mapFrag.getMapAsync(this)

        binding.btnConfirmLocation.setOnClickListener { confirmLocation() }
        binding.btnMyLocation.setOnClickListener { goToMyLocation() }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.uiSettings.apply {
            isZoomControlsEnabled = false
            isCompassEnabled = true
        }
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(LatLng(currentLat, currentLng), Constants.MAP_ZOOM_DEFAULT))

        // Update address as camera moves
        map.setOnCameraIdleListener {
            val center = map.cameraPosition.target
            currentLat = center.latitude
            currentLng = center.longitude
            val address = locationHelper.getAddressFromLatLng(currentLat, currentLng)
            binding.tvSelectedAddress.text = address
        }
    }

    private fun confirmLocation() {
        val address = binding.tvSelectedAddress.text.toString()
        if (mode == "pickup") viewModel.setPickupLocation(currentLat, currentLng, address)
        else viewModel.setDropLocation(currentLat, currentLng, address)
        parentFragmentManager.popBackStack()
    }

    private fun goToMyLocation() {
        locationHelper.getCurrentLocation(
            onSuccess = { loc ->
                currentLat = loc.latitude
                currentLng = loc.longitude
                googleMap?.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(LatLng(currentLat, currentLng), Constants.MAP_ZOOM_DEFAULT)
                )
            },
            onFailure = {}
        )
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }

    companion object {
        fun newInstance(mode: String) = MapPickerFragment().apply { this.mode = mode }
    }
}
