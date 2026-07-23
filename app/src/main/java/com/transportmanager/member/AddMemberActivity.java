package com.transportmanager.member;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.transportmanager.R;
import com.transportmanager.database.MemberRepository;
import com.transportmanager.models.Member;
import com.transportmanager.utils.DateUtils;

public class AddMemberActivity extends AppCompatActivity {

    private TextInputEditText etName, etPhone, etAddress;
    private MemberRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_member);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        repository = new MemberRepository(this);

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();
            String address = etAddress.getText().toString();

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please enter name and phone", Toast.LENGTH_SHORT).show();
                return;
            }

            Member member = new Member();
            member.setName(name);
            member.setPhone(phone);
            member.setAddress(address);
            member.setJoiningDate(DateUtils.getCurrentDate());

            if (repository.addMember(member) != -1) {
                Toast.makeText(this, "Member added successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error adding member", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
