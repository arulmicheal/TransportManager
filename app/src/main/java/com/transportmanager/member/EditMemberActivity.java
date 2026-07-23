package com.transportmanager.member;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.transportmanager.R;
import com.transportmanager.database.MemberRepository;
import com.transportmanager.models.Member;
import java.util.List;

public class EditMemberActivity extends AppCompatActivity {

    private TextInputEditText etName, etPhone, etAddress;
    private MemberRepository repository;
    private long memberId;
    private Member currentMember;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_member);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        memberId = getIntent().getLongExtra("MEMBER_ID", -1);
        if (memberId == -1) {
            finish();
            return;
        }

        etName = findViewById(R.id.etEditName);
        etPhone = findViewById(R.id.etEditPhone);
        etAddress = findViewById(R.id.etEditAddress);
        repository = new MemberRepository(this);

        loadMemberData();

        findViewById(R.id.btnUpdate).setOnClickListener(v -> {
            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();
            String address = etAddress.getText().toString();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please enter name and phone", Toast.LENGTH_SHORT).show();
                return;
            }

            currentMember.setName(name);
            currentMember.setPhone(phone);
            currentMember.setAddress(address);

            if (repository.updateMember(currentMember) > 0) {
                Toast.makeText(this, "Member updated successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error updating member", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnDelete).setOnClickListener(v -> {
            repository.deleteMember(memberId);
            Toast.makeText(this, "Member deleted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void loadMemberData() {
        List<Member> members = repository.getAllMembers();
        for (Member m : members) {
            if (m.getId() == memberId) {
                currentMember = m;
                etName.setText(m.getName());
                etPhone.setText(m.getPhone());
                etAddress.setText(m.getAddress());
                break;
            }
        }
    }
}
