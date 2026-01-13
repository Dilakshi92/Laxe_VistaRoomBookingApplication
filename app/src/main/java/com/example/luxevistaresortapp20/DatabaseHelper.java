package com.example.luxevistaresortapp20;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Database name and version
    private static final String DATABASE_NAME = "LuxeVistaResort3.db";
    private static final int DATABASE_VERSION = 3;  // Incremented version for schema change

    // Table names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_ROOMS = "rooms";
    private static final String TABLE_SERVICES = "services";
    private static final String TABLE_BOOKINGS = "bookings";

    // Common column names
    private static final String COLUMN_ID = "id";

    // USERS table columns
    private static final String COLUMN_USER_NAME = "name";
    private static final String COLUMN_USER_EMAIL = "email";
    private static final String COLUMN_USER_PASSWORD = "password";

    // ROOMS table columns
    private static final String COLUMN_ROOM_NAME = "room_name";
    private static final String COLUMN_ROOM_TYPE = "room_type";
    private static final String COLUMN_ROOM_PRICE = "price";
    private static final String COLUMN_ROOM_AVAILABILITY = "availability";
    private static final String COLUMN_ROOM_IMAGE = "room_image";  // Image column for rooms

    // SERVICES table columns
    private static final String COLUMN_SERVICE_NAME = "service_name";
    private static final String COLUMN_SERVICE_PRICE = "service_price";
    private static final String COLUMN_SERVICE_DESCRIPTION = "service_description";
    private static final String COLUMN_SERVICE_IMAGE = "service_image";  // Image column for services

    // BOOKINGS table columns
    private static final String COLUMN_BOOKING_USER_ID = "Name";
    private static final String COLUMN_BOOKING_ROOM_ID = "Address";
    private static final String COLUMN_BOOKING_DATE = "booking_date";
    private static final String COLUMN_BOOKING_STATUS = "Time";
    private static final String COLUMN_BOOKING_IMAGE = "Email";  // Image column for bookings

    // Create users table SQL statement
    private static final String CREATE_TABLE_USERS = "CREATE TABLE " + TABLE_USERS + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_USER_NAME + " TEXT, " +
            COLUMN_USER_EMAIL + " TEXT, " +
            COLUMN_USER_PASSWORD + " TEXT" +
            ");";

    // Create rooms table SQL statement with image column
    private static final String CREATE_TABLE_ROOMS = "CREATE TABLE " + TABLE_ROOMS + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_ROOM_NAME + " TEXT, " +
            COLUMN_ROOM_TYPE + " TEXT, " +
            COLUMN_ROOM_PRICE + " REAL, " +
            COLUMN_ROOM_AVAILABILITY + " INTEGER, " +
            COLUMN_ROOM_IMAGE + " BLOB" +  // Image column for rooms
            ");";

    // Create services table SQL statement with image column
    private static final String CREATE_TABLE_SERVICES = "CREATE TABLE " + TABLE_SERVICES + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_SERVICE_NAME + " TEXT, " +
            COLUMN_SERVICE_PRICE + " REAL, " +
            COLUMN_SERVICE_DESCRIPTION + " TEXT, " +
            COLUMN_SERVICE_IMAGE + " BLOB" +  // Image column for services
            ");";

    // Create bookings table SQL statement with image column
    private static final String CREATE_TABLE_BOOKINGS = "CREATE TABLE " + TABLE_BOOKINGS + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_BOOKING_USER_ID + " TEXT, " +
            COLUMN_BOOKING_ROOM_ID + " TEXT, " +
            COLUMN_BOOKING_DATE + " TEXT, " +
            COLUMN_BOOKING_STATUS + " TEXT, " +
            COLUMN_BOOKING_IMAGE + " TEXT, " +  // Image column for bookings
            "FOREIGN KEY(" + COLUMN_BOOKING_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_ID + "), " +
            "FOREIGN KEY(" + COLUMN_BOOKING_ROOM_ID + ") REFERENCES " + TABLE_ROOMS + "(" + COLUMN_ID + ")" +
            ");";

    // Constructor
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create tables
        db.execSQL(CREATE_TABLE_USERS);
        db.execSQL(CREATE_TABLE_ROOMS);
        db.execSQL(CREATE_TABLE_SERVICES);
        db.execSQL(CREATE_TABLE_BOOKINGS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop the old tables and recreate them if the database version changes
        if (oldVersion < 3) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROOMS);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICES);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKINGS);
            onCreate(db);
        }
    }

    // Add a new room with image
    public long addRoom(String roomName, String roomType, double price, int availability, byte[] roomImage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ROOM_NAME, roomName);
        values.put(COLUMN_ROOM_TYPE, roomType);
        values.put(COLUMN_ROOM_PRICE, price);
        values.put(COLUMN_ROOM_AVAILABILITY, availability);
        values.put(COLUMN_ROOM_IMAGE, roomImage);  // Insert image as byte array

        // Insert the row and return the room ID
        long roomId = db.insert(TABLE_ROOMS, null, values);
        db.close();
        return roomId;
    }

    // Add a new service with image
    public long addService(String serviceName, double price, String description, byte[] serviceImage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SERVICE_NAME, serviceName);
        values.put(COLUMN_SERVICE_PRICE, price);
        values.put(COLUMN_SERVICE_DESCRIPTION, description);
        values.put(COLUMN_SERVICE_IMAGE, serviceImage);  // Insert image as byte array

        // Insert the row and return the service ID
        long serviceId = db.insert(TABLE_SERVICES, null, values);
        db.close();
        return serviceId;
    }

    // Add a new booking with image
    public long addBooking(String name, String address, String date, String time, String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_BOOKING_USER_ID, name);
        values.put(COLUMN_BOOKING_ROOM_ID, address);
        values.put(COLUMN_BOOKING_DATE, date);
        values.put(COLUMN_BOOKING_STATUS, time);
        values.put(COLUMN_BOOKING_IMAGE, email);  // Insert image as byte array

        // Insert the row and return the booking ID
        long bookingId = db.insert(TABLE_BOOKINGS, null, values);
        db.close();
        return bookingId;
    }

    // Get all rooms (including image data)
    public Cursor getAllRooms() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_ROOMS, null);
    }

    // Get all services (including image data)
    public Cursor getAllServices() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_SERVICES, null);
    }

    // Get all bookings (including image data)
    public Cursor getAllBookings() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_BOOKINGS, null);
    }

    // Get room details by room ID (including image data)
    public Cursor viewRoomDetails(int roomId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = COLUMN_ID + " = ?";
        String[] selectionArgs = { String.valueOf(roomId) };

        // Query the database and return the result as a Cursor
        return db.query(
                TABLE_ROOMS,               // Table name
                null,                       // All columns (could be replaced with specific columns)
                selection,                  // WHERE clause
                selectionArgs,              // WHERE clause arguments
                null,                       // GROUP BY
                null,                       // HAVING
                null                        // ORDER BY
        );
    }

    // Method to get image data from a Cursor (e.g., in getAllRooms)
    @SuppressLint("Range")
    public byte[] getRoomImage(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(COLUMN_ROOM_IMAGE));
    }

    // Method to get image data from a Cursor (e.g., in getAllServices)
    @SuppressLint("Range")
    public byte[] getServiceImage(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(COLUMN_SERVICE_IMAGE));
    }

    // Method to get image data from a Cursor (e.g., in getAllBookings)
    @SuppressLint("Range")
    public byte[] getBookingImage(Cursor cursor) {
        return cursor.getBlob(cursor.getColumnIndex(COLUMN_BOOKING_IMAGE));
    }
}
