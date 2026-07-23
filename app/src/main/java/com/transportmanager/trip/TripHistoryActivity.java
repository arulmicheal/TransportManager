package com.transportmanager.trip;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.transportmanager.R;
import com.transportmanager.database.TripRepository;
import com.transportmanager.models.Trip;
import java.util.List;

public class TripHistoryActivity extends AppCompatActivity {

    private RecyclerView rvTrips;
    private TripAdapter adapter;
    private TripRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_history);

        rvTrips = findViewById(R.id.rvAllTrips);
        rvTrips.setLayoutManager(new LinearLayoutManager(this));
        
        repository = new TripRepository(this);
        List<Trip> trips = repository.getAllTrips();
        
        adapter = new TripAdapter(trips);
        rvTrips.setAdapter(adapter);
    }
}
