package com.example.luxevistaresortapp20;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class CheckoutActivity extends AppCompatActivity {

    private EditText nameEditText, addressEditText, emailEditText;
    private TextView dateEditText, timeEditText, checkoutTotalTextView;
    private Button checkoutButton;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.checkout);

        // Initialize views
        nameEditText = findViewById(R.id.nameEditText);
        addressEditText = findViewById(R.id.addressEditText);
        emailEditText = findViewById(R.id.emailEditText);
        dateEditText = findViewById(R.id.dateEditText);
        timeEditText = findViewById(R.id.timeEditText);
        checkoutTotalTextView = findViewById(R.id.checkoutTotalTextView);
        checkoutButton = findViewById(R.id.checkoutButton);

        dbHelper = new DatabaseHelper(this);

        // Set up date picker
        dateEditText.setOnClickListener(v -> showDatePicker());

        // Set up time picker
        timeEditText.setOnClickListener(v -> showTimePicker());

        checkoutButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString();
            String address = addressEditText.getText().toString();
            String date = dateEditText.getText().toString();
            String time = timeEditText.getText().toString();
            String email = emailEditText.getText().toString();

            // Check if all fields are filled
            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(address) || TextUtils.isEmpty(date) ||
                    TextUtils.isEmpty(time) || TextUtils.isEmpty(email)) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Add booking to the database
                long bookingId = dbHelper.addBooking(name, address, date, time, email);
                if (bookingId != -1) {
                    Toast.makeText(this, "Booking Successful", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Booking Failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year1, month1, dayOfMonth) -> {
            // Update the TextView with selected date
            dateEditText.setText(dayOfMonth + "/" + (month1 + 1) + "/" + year1);
        }, year, month, day);

        datePickerDialog.show();
    }

    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this, (view, hourOfDay, minute1) -> {
            // Update the TextView with selected time
            timeEditText.setText(hourOfDay + ":" + (minute1 < 10 ? "0" + minute1 : minute1));
        }, hour, minute, true);

        timePickerDialog.show();
    }
}
