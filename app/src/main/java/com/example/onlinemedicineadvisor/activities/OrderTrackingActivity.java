package com.example.onlinemedicineadvisor.activities;

import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlinemedicineadvisor.R;

public class OrderTrackingActivity extends AppCompatActivity {

    TextView step1, step2, step3, step4, step5;
    ImageView icon1, icon2, icon3, icon4, icon5;

    int currentStep = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_tracking);

        step1 = findViewById(R.id.step1);
        step2 = findViewById(R.id.step2);
        step3 = findViewById(R.id.step3);
        step4 = findViewById(R.id.step4);
        step5 = findViewById(R.id.step5);

        icon1 = findViewById(R.id.icon1);
        icon2 = findViewById(R.id.icon2);
        icon3 = findViewById(R.id.icon3);
        icon4 = findViewById(R.id.icon4);
        icon5 = findViewById(R.id.icon5);

        updateStatus();

        // Auto progress every 3 seconds for demo
        new Handler().postDelayed(this::progressOrder, 3000);
    }

    private void updateStatus() {
        resetSteps();

        switch (currentStep) {
            case 1:
                highlight(step1, icon1);
                break;
            case 2:
                highlight(step2, icon2);
                break;
            case 3:
                highlight(step3, icon3);
                break;
            case 4:
                highlight(step4, icon4);
                break;
            case 5:
                highlight(step5, icon5);
                break;
        }
    }

    private void resetSteps() {
        step1.setTextColor(getResources().getColor(R.color.black));
        step2.setTextColor(getResources().getColor(R.color.black));
        step3.setTextColor(getResources().getColor(R.color.black));
        step4.setTextColor(getResources().getColor(R.color.black));
        step5.setTextColor(getResources().getColor(R.color.black));

        icon1.setImageResource(R.drawable.circle_gray);
        icon2.setImageResource(R.drawable.circle_gray);
        icon3.setImageResource(R.drawable.circle_gray);
        icon4.setImageResource(R.drawable.circle_gray);
        icon5.setImageResource(R.drawable.circle_gray);
    }

    private void highlight(TextView textView, ImageView iconView) {
        textView.setTextColor(getResources().getColor(R.color.purple_500));
        iconView.setImageResource(R.drawable.circle_filled);
    }

    private void progressOrder() {
        if (currentStep < 5) {
            currentStep++;
            updateStatus();
            new Handler().postDelayed(this::progressOrder, 3000);
        }
    }
}
