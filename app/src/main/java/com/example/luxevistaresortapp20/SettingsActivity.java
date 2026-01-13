package com.example.luxevistaresortapp20;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class SettingsActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Switch notificationSwitch;
    private RadioGroup themeRadioGroup;
    private RadioButton lightThemeRadioButton, darkThemeRadioButton;
    private TextView versionInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings);

        // Initialize Drawer Layout and Navigation View
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);

        // Set up the toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize the settings views
        notificationSwitch = findViewById(R.id.notification_switch);
        themeRadioGroup = findViewById(R.id.theme_radio_group);
        lightThemeRadioButton = findViewById(R.id.radio_light);
        darkThemeRadioButton = findViewById(R.id.radio_dark);
        versionInfo = findViewById(R.id.version_info);

        // Set the app version dynamically
        versionInfo.setText("App Version: " + BuildConfig.VERSION_NAME);

        // Set up the notification switch
        SharedPreferences preferences = getSharedPreferences("Settings", MODE_PRIVATE);
        boolean notificationsEnabled = preferences.getBoolean("notifications_enabled", true);
        notificationSwitch.setChecked(notificationsEnabled);

        notificationSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Save the notification setting to preferences
            SharedPreferences.Editor editor = preferences.edit();
            editor.putBoolean("notifications_enabled", isChecked);
            editor.apply();
        });

        // Set the theme based on saved preferences
        int savedTheme = preferences.getInt("app_theme", R.id.radio_light);
        if (savedTheme == R.id.radio_light) {
            lightThemeRadioButton.setChecked(true);
        } else {
            darkThemeRadioButton.setChecked(true);
        }

        themeRadioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            SharedPreferences.Editor editor = preferences.edit();
            editor.putInt("app_theme", checkedId);
            editor.apply();
            // Apply the theme immediately (you can restart the activity if needed)
            if (checkedId == R.id.radio_dark) {
                setTheme(R.style.AppTheme_Dark);
            } else {
                setTheme(R.style.AppTheme_Light);
            }
            Toast.makeText(SettingsActivity.this, "Theme changed", Toast.LENGTH_SHORT).show();
        });

        // Set up the navigation drawer
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                // Handle navigation item clicks here
                if (item.getItemId() == R.id.nav_home) {
                    startActivity(new Intent(SettingsActivity.this, HomepageActivity.class));
                } else if (item.getItemId() == R.id.nav_about) {
                    startActivity(new Intent(SettingsActivity.this, AboutActivity.class));
                } else if (item.getItemId() == R.id.nav_room) {
                    startActivity(new Intent(SettingsActivity.this, ViewRoomActivity.class));
                } else if (item.getItemId() == R.id.nav_cart) {
                    startActivity(new Intent(SettingsActivity.this, CartSummary.class));
                } else if (item.getItemId() == R.id.nav_service) {
                    startActivity(new Intent(SettingsActivity.this, ServiceActivity.class));
                } else if (item.getItemId() == R.id.nav_table) {
                    startActivity(new Intent(SettingsActivity.this, TableBookingActivity.class));
                } else if (item.getItemId() == R.id.nav_profile) {
                    startActivity(new Intent(SettingsActivity.this, ProfileActivity.class));
                } else if (item.getItemId() == R.id.nav_settings) {
                    startActivity(new Intent(SettingsActivity.this, SettingsActivity.class));
                } else if (item.getItemId() == R.id.nav_logout) {
                    logout();
                }

                // Close the drawer after selecting an item
                drawerLayout.closeDrawers();
                return true;
            }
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
        startActivity(new Intent(SettingsActivity.this, LoginActivity.class));
        finish(); // Close the current activity
    }
}
