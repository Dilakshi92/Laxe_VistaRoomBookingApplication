package com.example.luxevistaresortapp20;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class ServiceAdapter extends BaseAdapter {

    private Context context;
    private Cursor cursor;

    public ServiceAdapter(Context context, Cursor cursor) {
        this.context = context;
        this.cursor = cursor;
    }

    @Override
    public int getCount() {
        return cursor.getCount();
    }

    @Override
    public Object getItem(int position) {
        cursor.moveToPosition(position);
        return cursor;
    }

    @Override
    public long getItemId(int position) {
        cursor.moveToPosition(position);
        return cursor.getLong(cursor.getColumnIndex("id"));
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.service_item, parent, false);
        }

        // Move the cursor to the correct position
        cursor.moveToPosition(position);

        // Bind data from the cursor to the view
        TextView serviceName = convertView.findViewById(R.id.serviceName);
        TextView serviceDescription = convertView.findViewById(R.id.serviceDescription);
        TextView servicePrice = convertView.findViewById(R.id.servicePrice);
        ImageView serviceImage = convertView.findViewById(R.id.serviceImage);

        // Extract the data from the cursor
        String name = cursor.getString(cursor.getColumnIndex("service_name"));
        String description = cursor.getString(cursor.getColumnIndex("service_description"));
        double price = cursor.getDouble(cursor.getColumnIndex("service_price"));
        byte[] image = cursor.getBlob(cursor.getColumnIndex("service_image"));

        // Set the data to the views
        serviceName.setText(name);
        serviceDescription.setText(description);
        servicePrice.setText("Price: Rs " + price);

        // Set the image to the ImageView (convert the byte[] image data to Bitmap)
        if (image != null) {
            serviceImage.setImageBitmap(Utils.getImageFromBytes(image)); // You will need to implement this utility method
        }

        return convertView;
    }
}
