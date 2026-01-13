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

import java.util.ArrayList;
import java.util.List;

public class ViewRoomActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private ListView roomListView;
    private RoomAdapter roomAdapter;
    private List<Room> roomList;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_room);

        // Initialize Views
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);
        toolbar = findViewById(R.id.toolbar);
        roomListView = findViewById(R.id.roomListView);
        databaseHelper = new DatabaseHelper(this);

        // Set up Toolbar
        setSupportActionBar(toolbar);

        // Set up Drawer Toggle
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
                if (item.getItemId() == R.id.nav_home) {
                    startActivity(new Intent(ViewRoomActivity.this, HomepageActivity.class));
                } else if (item.getItemId() == R.id.nav_about) {
                    startActivity(new Intent(ViewRoomActivity.this, AboutActivity.class));
                } else if (item.getItemId() == R.id.nav_room) {
                    startActivity(new Intent(ViewRoomActivity.this, ViewRoomActivity.class));}
                     else if (item.getItemId() == R.id.nav_cart) {
                        startActivity(new Intent(ViewRoomActivity.this, CartSummary.class));

                } else if (item.getItemId() == R.id.nav_service) {
                    startActivity(new Intent(ViewRoomActivity.this, ServiceActivity.class));
                } else if (item.getItemId() == R.id.nav_table) {
                    startActivity(new Intent(ViewRoomActivity.this,TableBookingActivity.class));
                } else if (item.getItemId() == R.id.nav_profile) {
                    startActivity(new Intent(ViewRoomActivity.this, ProfileActivity.class));
                } else if (item.getItemId() == R.id.nav_settings) {
                    startActivity(new Intent(ViewRoomActivity.this, SettingsActivity.class));
                } else if (item.getItemId() == R.id.nav_logout) {
                    logout();
                }

                // Close Drawer
                drawerLayout.closeDrawers();
                return true;
            }
        });

        // Populate Room List
        loadRoomData();
    }

    private void loadRoomData() {
        roomList = new ArrayList<>();
        Cursor cursor = databaseHelper.getAllRooms();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String roomName = cursor.getString(cursor.getColumnIndex("room_name"));
                String roomType = cursor.getString(cursor.getColumnIndex("room_type"));
                double price = cursor.getDouble(cursor.getColumnIndex("price"));
                int availability = cursor.getInt(cursor.getColumnIndex("availability"));
                byte[] roomImage = cursor.getBlob(cursor.getColumnIndex("room_image"));

                Room room = new Room(roomName, roomType, price, availability, roomImage);
                roomList.add(room);
            } while (cursor.moveToNext());
            cursor.close();
        }

        roomAdapter = new RoomAdapter(this, roomList);
        roomListView.setAdapter(roomAdapter);
    }

    private void logout() {
        startActivity(new Intent(ViewRoomActivity.this, LoginActivity.class));
        finish();
    }
}