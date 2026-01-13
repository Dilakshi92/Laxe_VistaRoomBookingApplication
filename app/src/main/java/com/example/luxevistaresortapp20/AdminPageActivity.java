package com.example.luxevistaresortapp20;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AdminPageActivity extends AppCompatActivity {

    private Button btnManageUsers, btnManageServices, btnManageReservations, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_page);

        // Initialize buttons
        // Initialize btnManageUsers
        btnManageServices = findViewById(R.id.btnManageServices);
        btnManageReservations = findViewById(R.id.btnManageReservations);
        btnLogout = findViewById(R.id.btnLogout);



        btnManageServices.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Manage Services activity
                startActivity(new Intent(AdminPageActivity.this, AddServiceActivity.class));
            }
        });

        btnManageReservations.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Manage Reservations activity
                startActivity(new Intent(AdminPageActivity.this, AddRoomActivity.class));
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle logout (redirect to login activity)
                startActivity(new Intent(AdminPageActivity.this, LoginActivity.class));
                finish();
            }
        });
    }
}
