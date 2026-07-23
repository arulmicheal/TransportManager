package com.transportmanager.member;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.transportmanager.R;
import com.transportmanager.database.MemberRepository;
import com.transportmanager.database.TripRepository;
import com.transportmanager.models.Member;
import com.transportmanager.trip.TripAdapter;
import java.util.List;

public class MemberDetailsActivity extends AppCompatActivity {

    private TextView tvName, tvPhone, tvAddress, tvJoiningDate;
    private RecyclerView rvTrips;
    private TripAdapter adapter;
    private MemberRepository memberRepository;
    private TripRepository tripRepository;
    private long memberId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_details);

        memberId = getIntent().getLongExtra("MEMBER_ID", -1);
        if (memberId == -1) {
            finish();
            return;
        }

        tvName = findViewById(R.id.tvDetailName);
        tvPhone = findViewById(R.id.tvDetailPhone);
        tvAddress = findViewById(R.id.tvDetailAddress);
        tvJoiningDate = findViewById(R.id.tvDetailJoiningDate);
        rvTrips = findViewById(R.id.rvMemberTrips);

        memberRepository = new MemberRepository(this);
        tripRepository = new TripRepository(this);

        rvTrips.setLayoutManager(new LinearLayoutManager(this));
        
        loadMemberDetails();

        findViewById(R.id.btnEditMember).setOnClickListener(v -> {
            Intent intent = new Intent(this, EditMemberActivity.class);
            intent.putExtra("MEMBER_ID", memberId);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMemberDetails();
    }

    private void loadMemberDetails() {
        List<Member> members = memberRepository.getAllMembers();
        Member member = null;
        for (Member m : members) {
            if (m.getId() == memberId) {
                member = m;
                break;
            }
        }

        if (member != null) {
            tvName.setText(member.getName());
            tvPhone.setText(member.getPhone());
            tvAddress.setText(member.getAddress());
            tvJoiningDate.setText("Joined: " + member.getJoiningDate());
            
            adapter = new TripAdapter(tripRepository.getTripsByMember(memberId));
            rvTrips.setAdapter(adapter);
        } else {
            finish();
        }
    }
}
