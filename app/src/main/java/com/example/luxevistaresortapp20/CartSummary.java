package com.example.luxevistaresortapp20;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.appcompat.app.ActionBarDrawerToggle;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

public class CartSummary extends AppCompatActivity {

    private TextView totalAmountTextView;
    private ListView cartListView;
    private CartAdapter cartAdapter;
    private Button checkoutButton;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cartsummary);

        // Initialize views
        totalAmountTextView = findViewById(R.id.totalAmountTextView);
        cartListView = findViewById(R.id.cartListView);
        checkoutButton = findViewById(R.id.checkoutButton);
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.nav_view);

        // Set up toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Set up Drawer toggle
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, R.string.drawer_open, R.string.drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Set up Navigation Drawer item click listener
        navigationView.setNavigationItemSelectedListener(this::onNavigationItemSelected);

        // Get cart items from RoomAdapter (or your cart model)
        ArrayList<Room> cartList = RoomAdapter.getCartList();

        // Use AtomicReference to hold the value of totalAmount
        AtomicReference<Double> totalAmount = new AtomicReference<>(0.0);

        // Calculate initial total amount
        for (Room room : cartList) {
            totalAmount.set(totalAmount.get() + room.getRoomPrice());
        }

        totalAmountTextView.setText("Total: $" + totalAmount.get());



        cartListView.setAdapter(cartAdapter);

        // Handle the Checkout button click
        checkoutButton.setOnClickListener(v -> {
            // Pass the total amount using totalAmount.get()
            Intent checkoutIntent = new Intent(CartSummary.this, CheckoutActivity.class);
            checkoutIntent.putExtra("TOTAL_AMOUNT", totalAmount.get()); // Pass the total amount
            startActivity(checkoutIntent);
        });
    }

    // Handle item selection in the navigation drawer using if conditions
    private boolean onNavigationItemSelected(MenuItem item) {
        // Use if conditions to check the selected menu item
        if (item.getItemId() == R.id.nav_home) {
            // For Home, just update the content text
            startActivity(new Intent(CartSummary.this, HomepageActivity.class));
        } else if (item.getItemId() == R.id.nav_about) {
            // Navigate to About Activity
            startActivity(new Intent(CartSummary.this, AboutActivity.class));
        } else if (item.getItemId() == R.id.nav_room) {
            // Navigate to Room Booking Activity
            startActivity(new Intent(CartSummary.this, ViewRoomActivity.class));
        }else if (item.getItemId() == R.id.nav_cart) {
            // Navigate to Room Booking Activity
            startActivity(new Intent(CartSummary.this, CartSummary.class));
        }else if (item.getItemId() == R.id.nav_service) {
            // Navigate to Service Booking Activity
            startActivity(new Intent(CartSummary.this, ServiceActivity.class));
        } else if (item.getItemId() == R.id.nav_table) {
            // Navigate to Table Booking Activity
            startActivity(new Intent(CartSummary.this, TableBookingActivity.class));
        } else if (item.getItemId() == R.id.nav_profile) {
            // Navigate to Profile Activity
            startActivity(new Intent(CartSummary.this,ProfileActivity.class));
        } else if (item.getItemId() == R.id.nav_settings) {
            // Navigate to Settings Activity
            startActivity(new Intent(CartSummary.this, SettingsActivity.class));
        } else if (item.getItemId() == R.id.nav_logout) {
            // Handle logout
            logout();
        }

        // Close the drawer after selection
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void logout() {
        // Implement your logout logic here, such as clearing the user session
        startActivity(new Intent(CartSummary.this, LoginActivity.class));
    }
}


