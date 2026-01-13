package com.example.luxevistaresortapp20;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class AddRoomActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private EditText roomNameEditText, roomTypeEditText, roomPriceEditText, roomAvailabilityEditText;
    private Button selectImageButton, saveRoomButton;
    private ImageView roomImageView;
    private Uri imageUri;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_room);

        // Initialize UI components
        roomNameEditText = findViewById(R.id.roomNameEditText);
        roomTypeEditText = findViewById(R.id.roomTypeEditText);
        roomPriceEditText = findViewById(R.id.roomPriceEditText);
        roomAvailabilityEditText = findViewById(R.id.roomAvailabilityEditText);
        selectImageButton = findViewById(R.id.selectImageButton);
        saveRoomButton = findViewById(R.id.saveRoomButton);
        roomImageView = findViewById(R.id.roomImageView);

        // Initialize DatabaseHelper
        databaseHelper = new DatabaseHelper(this);

        // Select image button click listener
        selectImageButton.setOnClickListener(v -> openImagePicker());

        // Save room button click listener
        saveRoomButton.setOnClickListener(v -> saveRoomDetails());
    }

    // Open image picker to select a room image
    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    // Handle the result of the image picker
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                roomImageView.setImageBitmap(bitmap);
                roomImageView.setVisibility(ImageView.VISIBLE);
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Save room details to the database
    private void saveRoomDetails() {
        String roomName = roomNameEditText.getText().toString().trim();
        String roomType = roomTypeEditText.getText().toString().trim();
        String priceString = roomPriceEditText.getText().toString().trim();
        String availabilityString = roomAvailabilityEditText.getText().toString().trim();

        if (roomName.isEmpty() || roomType.isEmpty() || priceString.isEmpty() || availabilityString.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price = Double.parseDouble(priceString);
        int availability = Integer.parseInt(availabilityString);

        // Convert the selected image to a byte array
        byte[] roomImageByteArray = null;
        if (imageUri != null) {
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                roomImageByteArray = byteArrayOutputStream.toByteArray();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Failed to convert image", Toast.LENGTH_SHORT).show();
            }
        }

        // Insert room details into the database
        long roomId = databaseHelper.addRoom(roomName, roomType, price, availability, roomImageByteArray);

        if (roomId != -1) {
            Toast.makeText(this, "Room added successfully", Toast.LENGTH_SHORT).show();
            finish();  // Close the activity after successful insertion
        } else {
            Toast.makeText(this, "Failed to add room", Toast.LENGTH_SHORT).show();
        }
    }
}
