package com.s23010192.ecowatch;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;

import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GoogleMapActivity extends FragmentActivity implements OnMapReadyCallback, GoogleMap.OnMarkerClickListener {

    private GoogleMap mMap;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    private FusedLocationProviderClient fusedLocationClient;

    // List of Sri Lankan pollution hotspots with data (example data)
    private ArrayList<PollutionHotspot> pollutionHotspots;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_google_map);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Initialize hotspot data
        pollutionHotspots = new ArrayList<>();
        pollutionHotspots.add(new PollutionHotspot("Colombo", new LatLng(6.9271, 79.8612), 75, "2025-08-22 10:00"));
        pollutionHotspots.add(new PollutionHotspot("Kandy", new LatLng(7.2906, 80.6337), 55, "2025-08-22 09:45"));
        pollutionHotspots.add(new PollutionHotspot("Galle", new LatLng(6.0535, 80.2210), 65, "2025-08-22 10:15"));
        // Add more as needed

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map_fragment);
        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Example pollution hotspots
        List<PollutionHotspot> hotspots = Arrays.asList(
                new PollutionHotspot("Colombo", new LatLng(6.9271, 79.8612), 78, "2025-08-23 10:00"),
                new PollutionHotspot("Kandy", new LatLng(7.2906, 80.6337), 52, "2025-08-23 10:10"),
                new PollutionHotspot("Galle", new LatLng(6.0535, 80.2210), 64, "2025-08-23 10:05")
        );

        // Add pollution markers
        for (PollutionHotspot hotspot : pollutionHotspots) {
            MarkerOptions markerOptions = new MarkerOptions()
                    .position(hotspot.location)
                    .title(hotspot.name)
                    .snippet("AQI: " + hotspot.aqi + "\nTime: " + hotspot.timestamp);
            mMap.addMarker(markerOptions);
        }

        // Set listener to show info window on marker tap
        mMap.setOnMarkerClickListener(marker -> {
            marker.showInfoWindow();
            return true; // Consume event
        });

        enableMyLocation();

        showPollutionHotspots();

        // Move camera to Sri Lanka
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(7.87, 80.77), 7.5f));
    }

    private void showPollutionHotspots() {
        for (PollutionHotspot hotspot : pollutionHotspots) {
            MarkerOptions markerOptions = new MarkerOptions()
                    .position(hotspot.location)
                    .title(hotspot.name)
                    .snippet("AQI: " + hotspot.aqi + "\nTimestamp: " + hotspot.timestamp);
            mMap.addMarker(markerOptions);
        }
    }

    private void enableMyLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                        != PackageManager.PERMISSION_GRANTED) {
            // Request location permission
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            mMap.setMyLocationEnabled(true);
            getDeviceLocation();
        }
    }

    private void getDeviceLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        LatLng currentLatLng = new LatLng(location.getLatitude(), location.getLongitude());
                        mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(currentLatLng, 12f));

                        // Add current location pin (marker)
                        mMap.addMarker(new MarkerOptions().position(currentLatLng).title("You are here"));
                    }
                });
    }

    @Override
    public boolean onMarkerClick(Marker marker) {
        // Show info window when marker is clicked
        marker.showInfoWindow();
        return true;
    }

    // Handle permission request response
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                enableMyLocation();
            } else {
                Toast.makeText(this, "Location permission is needed to show current location", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Class for pollution hotspot details
    public static class PollutionHotspot {
        public String name;
        public LatLng location;
        public int aqi; // Air Quality Index
        public String timestamp;

        public PollutionHotspot(String name, LatLng location, int aqi, String timestamp) {
            this.name = name;
            this.location = location;
            this.aqi = aqi;
            this.timestamp = timestamp;
        }
    }


}





