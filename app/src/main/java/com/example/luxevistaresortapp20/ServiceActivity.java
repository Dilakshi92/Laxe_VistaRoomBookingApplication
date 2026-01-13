package com.example.luxevistaresortapp20;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class ServiceActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView serviceListView;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service);

        // Initialize views
        dbHelper = new DatabaseHelper(this);
        serviceListView = findViewById(R.id.serviceListView);
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);
        toolbar = findViewById(R.id.toolbar);

        // Set up the toolbar
        setSupportActionBar(toolbar);

        // Set up the ActionBarDrawerToggle for opening and closing the drawer
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Set up the navigation item click listener
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                // Handle navigation item clicks with if conditions
                if (item.getItemId() == R.id.nav_home) {
                    // For Home, just update the content text
                    startActivity(new Intent(ServiceActivity.this, HomepageActivity.class));
                } else if (item.getItemId() == R.id.nav_about) {
                    // Navigate to About Activity
                    startActivity(new Intent(ServiceActivity.this, AboutActivity.class));
                } else if (item.getItemId() == R.id.nav_room) {
                    // Navigate to Room Booking Activity
                    startActivity(new Intent(ServiceActivity.this, ViewRoomActivity.class));
                }  else if (item.getItemId() == R.id.nav_cart) {
                    startActivity(new Intent(ServiceActivity.this, CartSummary.class));}
                else if (item.getItemId() == R.id.nav_service) {
                    // Navigate to Service Booking Activity
                    startActivity(new Intent(ServiceActivity.this, ServiceActivity.class));
                } else if (item.getItemId() == R.id.nav_table) {
                    // Navigate to Table Booking Activity
                    startActivity(new Intent(ServiceActivity.this, TableBookingActivity.class));
                } else if (item.getItemId() == R.id.nav_profile) {
                    // Navigate to Profile Activity
                    startActivity(new Intent(ServiceActivity.this, ProfileActivity.class));
                } else if (item.getItemId() == R.id.nav_settings) {
                    // Navigate to Settings Activity
                    startActivity(new Intent(ServiceActivity.this, SettingsActivity.class));
                } else if (item.getItemId() == R.id.nav_logout) {
                    // Handle logout
                    logout();
                }

                // Close the drawer after selecting an item
                drawerLayout.closeDrawers();
                return true;
            }
        });

        // Get all services from the database
        Cursor cursor = dbHelper.getAllServices();

        // Create and set the adapter for the ListView
        ServiceAdapter serviceAdapter = new ServiceAdapter(this, cursor);
        serviceListView.setAdapter(serviceAdapter);
    }

    // Method to handle logout
    private void logout() {
        // Perform logout actions, e.g., clear session data or preferences
        startActivity(new Intent(ServiceActivity.this, LoginActivity.class));
        finish(); // Close current activity
    }

    @Override
    public void onBackPressed() {
        // Handle back button press to close the drawer if it's open
        if (drawerLayout.isDrawerOpen(navigationView)) {
            drawerLayout.closeDrawer(navigationView);
        } else {
            super.onBackPressed();
        }
    }
}
