package com.example.luxevistaresortapp20;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class TableBookingActivity extends AppCompatActivity {

    private RecyclerView tablesRecyclerView;
    private TableAdapter tableAdapter;
    private List<Table> availableTables;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private Button bookButton;
    private ImageView selectedTableImage;
    private EditText selectedDateEditText, selectedTimeEditText; // EditTexts for date and time selection
    private int selectedYear, selectedMonth, selectedDay, selectedHour, selectedMinute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.table_booking);

        // Initialize Views
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);
        toolbar = findViewById(R.id.toolbar);
        tablesRecyclerView = findViewById(R.id.tablesRecyclerView);
        bookButton = findViewById(R.id.bookButton);
        selectedTableImage = findViewById(R.id.tableImage1);
        selectedDateEditText = findViewById(R.id.selectedDate);
        selectedTimeEditText = findViewById(R.id.selectedTime);

        // Set up the Toolbar
        setSupportActionBar(toolbar);

        // Set up the Drawer Toggle for opening and closing the navigation drawer
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Set up Navigation Item Click Listener
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                handleNavigationItemSelected(item);
                return true;
            }
        });

        // Initialize RecyclerView
        availableTables = new ArrayList<>();
        tableAdapter = new TableAdapter(this, availableTables);
        tablesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        tablesRecyclerView.setAdapter(tableAdapter);

        // Load available tables
        loadAvailableTables();

        // Handle Book Button click
        bookButton.setOnClickListener(v -> handleBooking());

        // Set up date and time selection
        selectedDateEditText.setOnClickListener(v -> showDatePicker());
        selectedTimeEditText.setOnClickListener(v -> showTimePicker());
    }

    private void handleNavigationItemSelected(MenuItem item) {
        // Using if-else instead of switch-case
        if (item.getItemId() == R.id.nav_home) {
            navigateToPage("home");
        } else if (item.getItemId() == R.id.nav_about) {
            navigateToPage("about");
        } else if (item.getItemId() == R.id.nav_room) {
            navigateToPage("room");

        } else if (item.getItemId() == R.id.nav_cart) {
            navigateToPage("cart");}
        else if (item.getItemId() == R.id.nav_service) {
            navigateToPage("service");
        } else if (item.getItemId() == R.id.nav_table) {
            navigateToPage("table");
        } else if (item.getItemId() == R.id.nav_profile) {
            navigateToPage("profile");
        } else if (item.getItemId() == R.id.nav_settings) {
            navigateToPage("settings");
        } else if (item.getItemId() == R.id.nav_logout) {
            navigateToPage("logout");
        }
        drawerLayout.closeDrawers();
    }

    private void navigateToPage(String condition) {
        if (condition.equals("home")) {
            startActivity(new Intent(this, HomepageActivity.class));
        } else if (condition.equals("about")) {
            startActivity(new Intent(this, AboutActivity.class));
        } else if (condition.equals("room")) {
            startActivity(new Intent(this, ViewRoomActivity.class));
        }else if (condition.equals("cart")) {
            startActivity(new Intent(this, CartSummary.class));}
        else if (condition.equals("service")) {
            startActivity(new Intent(this, ServiceActivity.class));
        } else if (condition.equals("table")) {
            startActivity(new Intent(this, TableBookingActivity.class));
        } else if (condition.equals("profile")) {
            startActivity(new Intent(this,ProfileActivity.class));
        } else if (condition.equals("settings")) {
            startActivity(new Intent(this, SettingsActivity.class));
        } else if (condition.equals("logout")) {
            logout();
        } else {
            Toast.makeText(this, "Invalid page selection", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadAvailableTables() {
        availableTables.add(new Table(1, "Available", "2-4 People"));
        availableTables.add(new Table(2, "Available", "4-6 People"));
        availableTables.add(new Table(3, "Reserved", "2-3 People"));
        availableTables.add(new Table(4, "Available", "6-8 People"));
        availableTables.add(new Table(5, "Available", "2-4 People"));
        tableAdapter.notifyDataSetChanged();
    }

    private void handleBooking() {
        Table selectedTable = tableAdapter.getSelectedTable();
        if (selectedTable != null) {
            if (selectedYear != 0 && selectedMonth != 0 && selectedDay != 0 && selectedHour != 0 && selectedMinute != 0) {
                String dateTime = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear + " " + selectedHour + ":" + selectedMinute;
                Toast.makeText(this, "Table " + selectedTable.getTableNumber() + " booked for " + dateTime, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please select a date and time.", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Please select a table to book.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, monthOfYear, dayOfMonth) -> {
                    selectedYear = year;
                    selectedMonth = monthOfYear;
                    selectedDay = dayOfMonth;
                    selectedDateEditText.setText(selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }

    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();
        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute) -> {
                    selectedHour = hourOfDay;
                    selectedMinute = minute;
                    selectedTimeEditText.setText(selectedHour + ":" + selectedMinute);
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                false);
        timePickerDialog.show();
    }

    private void logout() {
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
        // Add logout logic if needed
    }
}
