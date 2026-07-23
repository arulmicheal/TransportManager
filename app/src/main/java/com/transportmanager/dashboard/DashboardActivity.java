package com.transportmanager.dashboard;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.transportmanager.R;
import com.transportmanager.member.MemberActivity;
import com.transportmanager.trip.TripEntryActivity;
import com.transportmanager.trip.TripHistoryActivity;
import com.transportmanager.reports.ReportsActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        findViewById(R.id.cardMembers).setOnClickListener(v -> 
            startActivity(new Intent(DashboardActivity.this, MemberActivity.class)));

        findViewById(R.id.cardTripEntry).setOnClickListener(v -> 
            startActivity(new Intent(DashboardActivity.this, TripEntryActivity.class)));

        findViewById(R.id.cardTripHistory).setOnClickListener(v -> 
            startActivity(new Intent(DashboardActivity.this, TripHistoryActivity.class)));

        findViewById(R.id.cardReports).setOnClickListener(v ->
            startActivity(new Intent(DashboardActivity.this, ReportsActivity.class)));
    }
}
