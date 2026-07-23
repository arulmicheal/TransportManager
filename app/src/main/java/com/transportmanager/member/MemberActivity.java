package com.transportmanager.member;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.transportmanager.R;
import com.transportmanager.database.MemberRepository;
import com.transportmanager.models.Member;
import java.util.List;

public class MemberActivity extends AppCompatActivity implements MemberAdapter.OnMemberClickListener {

    private RecyclerView rvMembers;
    private MemberAdapter adapter;
    private MemberRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        rvMembers = findViewById(R.id.rvMembers);
        rvMembers.setLayoutManager(new LinearLayoutManager(this));
        
        repository = new MemberRepository(this);
        List<Member> members = repository.getAllMembers();
        
        adapter = new MemberAdapter(members, this);
        rvMembers.setAdapter(adapter);

        findViewById(R.id.btnAddMember).setOnClickListener(v -> 
            startActivity(new Intent(MemberActivity.this, AddMemberActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null && repository != null) {
            adapter.updateData(repository.getAllMembers());
        }
    }

    @Override
    public void onMemberClick(Member member) {
        Intent intent = new Intent(this, MemberDetailsActivity.class);
        intent.putExtra("MEMBER_ID", member.getId());
        startActivity(intent);
    }
}
