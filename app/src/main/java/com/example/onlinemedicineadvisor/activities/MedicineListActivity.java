package com.example.onlinemedicineadvisor.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.onlinemedicineadvisor.R;
import com.example.onlinemedicineadvisor.adapter.MedicineAdapter;
import com.example.onlinemedicineadvisor.model.Medicine;

import java.util.ArrayList;
import java.util.List;

public class MedicineListActivity extends AppCompatActivity {

    RecyclerView recyclerMedicines;
    MedicineAdapter adapter;
    List<Medicine> medicineList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicine_list);

        recyclerMedicines = findViewById(R.id.recyclerMedicines);
        recyclerMedicines.setLayoutManager(new LinearLayoutManager(this));

        medicineList = new ArrayList<>();
        medicineList.add(new Medicine("Paracetamol", "Used for fever & pain relief", 50, R.mipmap.ic_launcher));
        medicineList.add(new Medicine("Amoxicillin", "Antibiotic for infections", 120, R.mipmap.ic_launcher));
        medicineList.add(new Medicine("Cetirizine", "Used for allergy & cold relief", 35, R.mipmap.ic_launcher));

        adapter = new MedicineAdapter(this, medicineList);
        recyclerMedicines.setAdapter(adapter);
    }
}
