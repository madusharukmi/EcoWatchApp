package com.s23010192.ecowatch;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Button btnPollutionData = findViewById(R.id.btnPollutionData);
        Button btnGoogleMap = findViewById(R.id.btnGoogleMap);
        Button btnSensorAlerts = findViewById(R.id.btnSensorAlerts);
        Button btnEducationalResources = findViewById(R.id.btnEducationalResources);
        Button btnCommunityPosts = findViewById(R.id.btnCommunityPosts);
        Button btnSettings = findViewById(R.id.btnSettings);

        btnPollutionData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Add action for Pollution Data
            }
        });

        btnGoogleMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });

        btnSensorAlerts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });

        btnEducationalResources.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });

        btnCommunityPosts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });

        btnSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            }
        });
    }
}
