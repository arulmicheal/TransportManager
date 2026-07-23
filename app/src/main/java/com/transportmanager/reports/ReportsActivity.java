package com.transportmanager.reports;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.transportmanager.R;
import com.transportmanager.database.MemberRepository;
import com.transportmanager.utils.CSVExporter;
import java.io.File;

public class ReportsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        findViewById(R.id.btnMonthlyReport).setOnClickListener(v -> 
            startActivity(new Intent(ReportsActivity.this, MonthlyReportActivity.class)));

        findViewById(R.id.btnExportCSV).setOnClickListener(v -> exportData());
    }

    private void exportData() {
        MemberRepository repository = new MemberRepository(this);
        File downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        File file = new File(downloadsDir, "members_export.csv");

        if (CSVExporter.exportMembersToCSV(repository.getAllMembers(), file)) {
            Toast.makeText(this, "Exported to " + file.getAbsolutePath(), Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "Export failed", Toast.LENGTH_SHORT).show();
        }
    }
}
