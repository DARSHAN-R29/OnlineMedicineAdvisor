package com.example.onlinemedicineadvisor.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.onlinemedicineadvisor.R;
import com.example.onlinemedicineadvisor.adapter.CartAdapter;
import com.example.onlinemedicineadvisor.model.CartItem;

import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    RecyclerView recyclerCart;
    CartAdapter adapter;
    TextView tvTotalPrice;
    Button btnCheckout;
    List<CartItem> cartList;
    double total = 0;   // 🔥 Global total so we can send it to Checkout

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerCart = findViewById(R.id.recyclerCart);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnCheckout = findViewById(R.id.btnCheckout);

        recyclerCart.setLayoutManager(new LinearLayoutManager(this));

        cartList = new ArrayList<>();

        // 🧪 Temporary sample data (you will replace with real cart data later)
        cartList.add(new CartItem("Paracetamol", 50, 2, R.mipmap.ic_launcher));
        cartList.add(new CartItem("Amoxicillin", 120, 1, R.mipmap.ic_launcher));

        adapter = new CartAdapter(this, cartList);
        recyclerCart.setAdapter(adapter);

        updateTotal();

        // 🔥 STEP 4 — Checkout Screen Navigation (FULLY UPDATED)
        btnCheckout.setOnClickListener(v -> {
            if (total == 0) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
                intent.putExtra("total", total); // send total price to checkout screen
                startActivity(intent);
            }
        });
    }

    // 🔥 Calculates total correctly and updates UI
    private void updateTotal() {
        total = 0;
        for (CartItem item : cartList) {
            total += item.getTotalPrice();
        }
        tvTotalPrice.setText("Total: ₹" + total);
    }
}
