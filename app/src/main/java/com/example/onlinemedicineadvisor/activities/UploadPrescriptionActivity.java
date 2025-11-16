package com.example.onlinemedicineadvisor.activities;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.onlinemedicineadvisor.R;

public class UploadPrescriptionActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private static final int PICK_PDF_REQUEST = 2;

    private ImageView prescriptionPreview;
    private Button btnSelectImage, btnSelectPdf, btnSubmit;

    private Uri fileUri = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_prescription);

        prescriptionPreview = findViewById(R.id.prescriptionPreview);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        btnSelectPdf = findViewById(R.id.btnSelectPdf);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSelectImage.setOnClickListener(v -> openFileChooser("image/*", PICK_IMAGE_REQUEST));
        btnSelectPdf.setOnClickListener(v -> openFileChooser("application/pdf", PICK_PDF_REQUEST));

        btnSubmit.setOnClickListener(v -> {
            if (fileUri != null) {
                Toast.makeText(this, "Prescription uploaded successfully!", Toast.LENGTH_SHORT).show();
                // In real app: upload to Firebase Storage or your backend server
            } else {
                Toast.makeText(this, "Please select a file first!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openFileChooser(String type, int requestCode) {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType(type);
        startActivityForResult(Intent.createChooser(intent, "Select File"), requestCode);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null && data.getData() != null) {
            fileUri = data.getData();

            if (requestCode == PICK_IMAGE_REQUEST) {
                prescriptionPreview.setImageURI(fileUri);
            } else {
                Toast.makeText(this, "PDF Selected: " + fileUri.getLastPathSegment(), Toast.LENGTH_SHORT).show();
            }
        }
    }
}
