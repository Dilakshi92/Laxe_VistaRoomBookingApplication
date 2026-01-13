package com.example.luxevistaresortapp20;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import android.view.MenuItem;
import androidx.core.view.GravityCompat;

public class AboutActivity extends AppCompatActivity{

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private TextView contentText;  // Declare TextView for content

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.about);

        // Initialize views
        drawerLayout = findViewById(R.id.drawer_layout2);
        navigationView = findViewById(R.id.navigation_view);
        toolbar = findViewById(R.id.toolbar);
        // Initialize contentText (TextView)

        // Set up the Toolbar
        setSupportActionBar(toolbar);

        // Set up the Drawer Toggle for opening/closing the navigation drawer
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Handle menu item clicks in the navigation drawer
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                // Handle Home page navigation
                if (item.getItemId() == R.id.nav_home) {
                    startActivity(new Intent(AboutActivity.this, HomepageActivity.class));
                } else if (item.getItemId() == R.id.nav_about) {
                    // Navigate to About Activity
                    startActivity(new Intent(AboutActivity.this, AboutActivity.class));
                } else if (item.getItemId() == R.id.nav_room) {
                    // Navigate to Room Booking Activity
                    startActivity(new Intent(AboutActivity.this, ViewRoomActivity.class));
                }
                else if (item.getItemId() == R.id.nav_cart) {
                    startActivity(new Intent(AboutActivity.this, CartSummary.class));}
                else if (item.getItemId() == R.id.nav_service) {
                    // Navigate to Service Booking Activity
                    startActivity(new Intent(AboutActivity.this, ServiceActivity.class));
                } else if (item.getItemId() == R.id.nav_table) {
                    // Navigate to Table Booking Activity
                    startActivity(new Intent(AboutActivity.this, TableBookingActivity.class));
                } else if (item.getItemId() == R.id.nav_profile) {
                    // Navigate to Profile Activity
                    startActivity(new Intent(AboutActivity.this, ProfileActivity.class));
                } else if (item.getItemId() == R.id.nav_settings) {
                    // Navigate to Settings Activity
                    startActivity(new Intent(AboutActivity.this, SettingsActivity.class));
                } else if (item.getItemId() == R.id.nav_logout) {
                    // Handle logout
                    logout();
                }

                // Close the navigation drawer after an item is selected
                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });
    }

    // Implement the logout method
    private void logout() {
        // Clear shared preferences or session data if necessary
        // Example:
        // SharedPreferences preferences = getSharedPreferences("user_session", MODE_PRIVATE);
        // preferences.edit().clear().apply();

        // Redirect to login activity
        Intent intent = new Intent(AboutActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();  // Close AboutActivity to prevent going back to it
    }
}
