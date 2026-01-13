package com.example.luxevistaresortapp20;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class ProfileActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile);

        // Initialize Drawer Layout and Navigation View
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);

        // Set up the toolbar for the profile activity
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Set up the navigation drawer
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                // Handle navigation item clicks with if conditions
                if (item.getItemId() == R.id.nav_home) {
                    // For Home, just update the content text
                    startActivity(new Intent(ProfileActivity.this, HomepageActivity.class));
                } else if (item.getItemId() == R.id.nav_about) {
                    // Navigate to About Activity
                    startActivity(new Intent(ProfileActivity.this, AboutActivity.class));
                } else if (item.getItemId() == R.id.nav_room) {
                    // Navigate to Room Booking Activity
                    startActivity(new Intent(ProfileActivity.this, ViewRoomActivity.class));
                } else if (item.getItemId() == R.id.nav_cart) {
                    // Navigate to Cart Summary Activity
                    startActivity(new Intent(ProfileActivity.this, CartSummary.class));
                } else if (item.getItemId() == R.id.nav_service) {
                    // Navigate to Service Activity
                    startActivity(new Intent(ProfileActivity.this, ServiceActivity.class));
                } else if (item.getItemId() == R.id.nav_table) {
                    // Navigate to Table Booking Activity
                    startActivity(new Intent(ProfileActivity.this, TableBookingActivity.class));
                } else if (item.getItemId() == R.id.nav_profile) {
                    // Navigate to Profile Activity
                    startActivity(new Intent(ProfileActivity.this, ProfileActivity.class));
                } else if (item.getItemId() == R.id.nav_settings) {
                    // Navigate to Settings Activity
                    startActivity(new Intent(ProfileActivity.this, SettingsActivity.class));
                } else if (item.getItemId() == R.id.nav_logout) {
                    // Handle logout
                    logout();
                }

                // Close the drawer after selecting an item
                drawerLayout.closeDrawers();
                return true;
            }
        });

        // Handle the Edit Profile button click
        findViewById(R.id.edit_profile_button).setOnClickListener(v -> {
            // Implement action for editing profile
            Toast.makeText(ProfileActivity.this, "Edit Profile clicked", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(navigationView)) {
            drawerLayout.closeDrawer(navigationView);
        } else {
            super.onBackPressed();
        }
    }

    private void logout() {
        // Perform any necessary logout actions, such as clearing session data
        // Navigate to LoginActivity (or any other logout screen)
        startActivity(new Intent(ProfileActivity.this, LoginActivity.class));
        finish(); // Close the current activity
    }
}
