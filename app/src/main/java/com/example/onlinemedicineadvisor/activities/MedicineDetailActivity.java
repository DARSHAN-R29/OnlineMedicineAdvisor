package com.example.onlinemedicineadvisor.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.onlinemedicineadvisor.R;

public class MedicineDetailActivity extends AppCompatActivity {

    ImageView medicineImage;
    TextView medicineName, medicineDescription, medicinePrice;
    Button addToCartBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicine_detail);

        medicineImage = findViewById(R.id.detail_medicine_image);
        medicineName = findViewById(R.id.detail_medicine_name);
        medicineDescription = findViewById(R.id.detail_medicine_description);
        medicinePrice = findViewById(R.id.detail_medicine_price);
        addToCartBtn = findViewById(R.id.add_to_cart_btn);

        // Get data from intent
        String name = getIntent().getStringExtra("name");
        String description = getIntent().getStringExtra("description");
        double price = getIntent().getDoubleExtra("price", 0);
        int imageResId = getIntent().getIntExtra("imageResId", R.mipmap.ic_launcher);

        // Set values to UI
        medicineImage.setImageResource(imageResId);
        medicineName.setText(name);
        medicineDescription.setText(description);
        medicinePrice.setText("₹" + price);

        addToCartBtn.setOnClickListener(v ->
                Toast.makeText(this, name + " added to cart!", Toast.LENGTH_SHORT).show()
        );
    }
}
