package com.example.onlinemedicineadvisor.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.onlinemedicineadvisor.R;

public class CheckoutActivity extends AppCompatActivity {

    EditText etName, etPhone, etAddress;
    RadioButton rbUPI, rbCOD;
    TextView tvTotalAmount;
    Button btnPlaceOrder;

    double totalAmount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // Get total amount from cart
        totalAmount = getIntent().getDoubleExtra("total", 0);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        rbUPI = findViewById(R.id.rbUPI);
        rbCOD = findViewById(R.id.rbCOD);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        tvTotalAmount.setText("Total Payable: ₹" + totalAmount);

        btnPlaceOrder.setOnClickListener(v -> placeOrder());
    }

    private void placeOrder() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            Toast.makeText(this, "Please fill all details!", Toast.LENGTH_SHORT).show();
            return;
        }

        String payment = rbUPI.isChecked() ? "UPI" : "Cash on Delivery";

        Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_LONG).show();

        // Move to order tracking page
        Intent intent = new Intent(CheckoutActivity.this, OrderTrackingActivity.class);
        intent.putExtra("orderStatus", "Order Confirmed");
        startActivity(intent);
        finish();
    }
}
