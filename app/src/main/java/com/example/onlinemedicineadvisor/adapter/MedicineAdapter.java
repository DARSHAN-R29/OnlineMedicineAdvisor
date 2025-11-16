package com.example.onlinemedicineadvisor.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.onlinemedicineadvisor.R;
import com.example.onlinemedicineadvisor.activities.MedicineDetailActivity;
import com.example.onlinemedicineadvisor.model.Medicine;

import java.util.List;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder> {

    private Context context;
    private List<Medicine> medicineList;

    public MedicineAdapter(Context context, List<Medicine> medicineList) {
        this.context = context;
        this.medicineList = medicineList;
    }

    @NonNull
    @Override
    public MedicineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_medicine, parent, false);
        return new MedicineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicineViewHolder holder, int position) {
        Medicine medicine = medicineList.get(position);
        holder.name.setText(medicine.getName());
        holder.description.setText(medicine.getDescription());
        holder.price.setText("₹" + medicine.getPrice());
        holder.image.setImageResource(medicine.getImageResId());

        // 🔹 On item click — open MedicineDetailActivity
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, MedicineDetailActivity.class);
            intent.putExtra("name", medicine.getName());
            intent.putExtra("description", medicine.getDescription());
            intent.putExtra("price", medicine.getPrice());
            intent.putExtra("imageResId", medicine.getImageResId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return medicineList.size();
    }

    public static class MedicineViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name, description, price;

        public MedicineViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.medicine_image);
            name = itemView.findViewById(R.id.medicine_name);
            description = itemView.findViewById(R.id.medicine_description);
            price = itemView.findViewById(R.id.medicine_price);
        }
    }
}
