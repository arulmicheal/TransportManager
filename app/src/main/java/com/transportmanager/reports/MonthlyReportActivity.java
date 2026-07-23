package com.transportmanager.reports;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.transportmanager.R;
import com.transportmanager.database.TripRepository;
import com.transportmanager.models.Trip;
import com.transportmanager.utils.DateUtils;
import com.transportmanager.utils.RevenueCalculator;
import java.util.List;
import java.util.Locale;

public class MonthlyReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monthly_report);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        TextView tvMonth = findViewById(R.id.tvCurrentMonth);
        TextView tvTrips = findViewById(R.id.tvTotalTrips);
        TextView tvRevenue = findViewById(R.id.tvTotalRevenue);

        TripRepository repository = new TripRepository(this);
        List<Trip> allTrips = repository.getAllTrips();
        
        tvMonth.setText(DateUtils.getCurrentMonth());
        tvTrips.setText(String.format(Locale.getDefault(), "Total Trips: %d", allTrips.size()));
        tvRevenue.setText(String.format(Locale.getDefault(), "Total Revenue: $%.2f", 
                RevenueCalculator.calculateTotalRevenue(allTrips)));
    }
}
