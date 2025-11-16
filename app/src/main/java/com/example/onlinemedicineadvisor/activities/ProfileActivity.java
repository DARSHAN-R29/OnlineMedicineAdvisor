package com.example.onlinemedicineadvisor.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.onlinemedicineadvisor.R;

public class ProfileActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone;
    Button btnSave, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etName = findViewById(R.id.etProfileName);
        etEmail = findViewById(R.id.etProfileEmail);
        etPhone = findViewById(R.id.etProfilePhone);
        btnSave = findViewById(R.id.btnSaveProfile);
        btnLogout = findViewById(R.id.btnLogout);

        // Temporary demo values (later we load from Firebase)
        etName.setText("John Doe");
        etEmail.setText("john@gmail.com");
        etPhone.setText("9876543210");

        btnSave.setOnClickListener(v -> {
            Toast.makeText(this, "Profile Updated!", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Logged Out!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(ProfileActivity.this, LoginActivity.class));
            finish();
        });
    }
}
