package com.example.onlinemedicineadvisor.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.example.onlinemedicineadvisor.R;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        LinearLayout btnBrowse = findViewById(R.id.btnBrowseMedicine);
        LinearLayout btnUpload = findViewById(R.id.btnUploadPrescription);
        LinearLayout btnCart = findViewById(R.id.btnCart);
        LinearLayout btnTrack = findViewById(R.id.btnTrackOrder);
        LinearLayout btnProfile = findViewById(R.id.btnProfile);
        LinearLayout btnSupport = findViewById(R.id.btnSupport);

        btnBrowse.setOnClickListener(v -> startActivity(new Intent(this, MedicineListActivity.class)));
        btnUpload.setOnClickListener(v -> startActivity(new Intent(this, UploadPrescriptionActivity.class)));
        btnCart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        btnTrack.setOnClickListener(v -> startActivity(new Intent(this, OrderTrackingActivity.class)));
        btnProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        btnSupport.setOnClickListener(v -> startActivity(new Intent(this, SupportChatActivity.class)));
    }
}
