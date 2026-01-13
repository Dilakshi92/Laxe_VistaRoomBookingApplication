package com.example.luxevistaresortapp20;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class AddServiceActivity extends AppCompatActivity {

    private static final int IMAGE_REQUEST_CODE = 1; // For image selection
    private EditText serviceNameEditText, servicePriceEditText, serviceDescriptionEditText;
    private Button saveServiceButton, selectImageButton;
    private ImageView serviceImageView;
    private Uri imageUri;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_service);

        // Initialize UI elements
        serviceNameEditText = findViewById(R.id.serviceNameEditText);
        servicePriceEditText = findViewById(R.id.servicePriceEditText);
        serviceDescriptionEditText = findViewById(R.id.serviceDescriptionEditText);
        saveServiceButton = findViewById(R.id.saveServiceButton);
        selectImageButton = findViewById(R.id.selectImageButton);
        serviceImageView = findViewById(R.id.serviceImageView);

        // Initialize database helper
        databaseHelper = new DatabaseHelper(this);

        // Button click listener for selecting image
        selectImageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectImage();
            }
        });

        // Button click listener for saving service
        saveServiceButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveService();
            }
        });
    }

    // Open the image gallery to select an image
    private void selectImage() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, IMAGE_REQUEST_CODE);
    }

    // Handle the result of the image selection
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == IMAGE_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                serviceImageView.setImageBitmap(bitmap);
                serviceImageView.setVisibility(View.VISIBLE); // Show the selected image
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Save the service details to the database
    private void saveService() {
        String serviceName = serviceNameEditText.getText().toString().trim();
        String servicePriceString = servicePriceEditText.getText().toString().trim();
        String serviceDescription = serviceDescriptionEditText.getText().toString().trim();

        if (serviceName.isEmpty() || servicePriceString.isEmpty() || serviceDescription.isEmpty() || imageUri == null) {
            Toast.makeText(AddServiceActivity.this, "Please fill in all fields and select an image", Toast.LENGTH_SHORT).show();
            return;
        }

        double servicePrice = Double.parseDouble(servicePriceString);
        byte[] serviceImage = imageUriToByteArray(imageUri);

        // Insert the service details into the database
        long serviceId = addServiceToDatabase(serviceName, servicePrice, serviceDescription, serviceImage);

        if (serviceId != -1) {
            Toast.makeText(AddServiceActivity.this, "Service added successfully", Toast.LENGTH_SHORT).show();
            finish(); // Close the activity after saving
        } else {
            Toast.makeText(AddServiceActivity.this, "Failed to add service", Toast.LENGTH_SHORT).show();
        }
    }

    // Convert the image Uri to a byte array
    private byte[] imageUriToByteArray(Uri uri) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Method to add service to the database
    private long addServiceToDatabase(String serviceName, double price, String description, byte[] serviceImage) {
        SQLiteDatabase db = databaseHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("service_name", serviceName);
        values.put("service_price", price);
        values.put("service_description", description);
        values.put("service_image", serviceImage);  // Store image as byte array

        return db.insert("services", null, values);  // Insert service and return the service ID
    }
}
