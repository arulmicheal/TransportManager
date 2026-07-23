package com.transportmanager.trip;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.transportmanager.R;
import com.transportmanager.database.MemberRepository;
import com.transportmanager.database.TripRepository;
import com.transportmanager.models.Member;
import com.transportmanager.models.Trip;
import com.transportmanager.utils.DateUtils;
import java.util.ArrayList;
import java.util.List;

public class TripEntryActivity extends AppCompatActivity {

    private Spinner spMembers;
    private TextInputEditText etAmount, etDestination, etDate;
    private MemberRepository memberRepository;
    private TripRepository tripRepository;
    private List<Member> members;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_entry);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        spMembers = findViewById(R.id.spMembers);
        etAmount = findViewById(R.id.etAmount);
        etDestination = findViewById(R.id.etDestination);
        etDate = findViewById(R.id.etDate);
        etDate.setText(DateUtils.getCurrentDate());

        memberRepository = new MemberRepository(this);
        tripRepository = new TripRepository(this);

        loadMembers();

        findViewById(R.id.btnSaveTrip).setOnClickListener(v -> saveTrip());
    }

    private void loadMembers() {
        members = memberRepository.getAllMembers();
        List<String> memberNames = new ArrayList<>();
        for (Member m : members) {
            memberNames.add(m.getName());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, memberNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMembers.setAdapter(adapter);
    }

    private void saveTrip() {
        if (members.isEmpty()) {
            Toast.makeText(this, "No members available", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedPos = spMembers.getSelectedItemPosition();
        Member selectedMember = members.get(selectedPos);
        String amountStr = etAmount.getText().toString();
        String destination = etDestination.getText().toString();
        String date = etDate.getText().toString();

        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Please enter amount", Toast.LENGTH_SHORT).show();
            return;
        }

        Trip trip = new Trip();
        trip.setMemberId(selectedMember.getId());
        trip.setAmount(Double.parseDouble(amountStr));
        trip.setDestination(destination);
        trip.setDate(date);

        if (tripRepository.addTrip(trip) != -1) {
            Toast.makeText(this, "Trip added successfully", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error adding trip", Toast.LENGTH_SHORT).show();
        }
    }
}
