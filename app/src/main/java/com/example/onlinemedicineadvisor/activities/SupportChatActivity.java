package com.example.onlinemedicineadvisor.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlinemedicineadvisor.R;

public class SupportChatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_support_chat);

        Button btnChat = findViewById(R.id.btnChat);
        Button btnCall = findViewById(R.id.btnCall);
        Button btnEmail = findViewById(R.id.btnEmail);

        // ✅ Chat Button → Opens ChatActivity
        btnChat.setOnClickListener(v -> {
            Intent chat = new Intent(SupportChatActivity.this, ChatActivity.class);
            startActivity(chat);
        });

        // 📞 Phone Call Button
        btnCall.setOnClickListener(v -> {
            Intent dial = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:9876543210"));
            startActivity(dial);
        });

        // 📧 Email Button
        btnEmail.setOnClickListener(v -> {
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO,
                    Uri.fromParts("mailto", "support@medicineadvisor.com", null));
            startActivity(Intent.createChooser(emailIntent, "Send email..."));
        });
    }
}
