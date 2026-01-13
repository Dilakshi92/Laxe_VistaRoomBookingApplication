package com.example.luxevistaresortapp20;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class RoomAdapter extends BaseAdapter {

    private Context context;
    private List<Room> roomList;
    private List<Room> originalRoomList;  // Store the original list for resetting the filter
    private static ArrayList<Room> cartList = new ArrayList<>(); // Static cart list

    public RoomAdapter(Context context, List<Room> roomList) {
        this.context = context;
        this.roomList = roomList;
        this.originalRoomList = new ArrayList<>(roomList);  // Save the original room list
    }

    @Override
    public int getCount() {
        return roomList.size();
    }

    @Override
    public Object getItem(int position) {
        return roomList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    static class ViewHolder {
        ImageView roomImage;
        TextView roomName;
        TextView roomType;
        TextView roomPrice;
        TextView roomAvailability;
        Button addToCartButton;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;

        if (convertView == null) {
            viewHolder = new ViewHolder();
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.viewroom, parent, false);

            viewHolder.roomImage = convertView.findViewById(R.id.roomImage);
            viewHolder.roomName = convertView.findViewById(R.id.roomName);
            viewHolder.roomType = convertView.findViewById(R.id.roomType);
            viewHolder.roomPrice = convertView.findViewById(R.id.roomPrice);
            viewHolder.roomAvailability = convertView.findViewById(R.id.roomAvailability);
            viewHolder.addToCartButton = convertView.findViewById(R.id.addToCartButton);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        Room room = roomList.get(position);

        byte[] imageBytes = room.getRoomImage();
        if (imageBytes != null) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            viewHolder.roomImage.setImageBitmap(bitmap);
        } else {
            viewHolder.roomImage.setImageResource(R.drawable.room_foreground);
        }

        viewHolder.roomName.setText(room.getRoomName());
        viewHolder.roomType.setText(room.getRoomType());
        viewHolder.roomPrice.setText("Price: Rs " + room.getRoomPrice());
        viewHolder.roomAvailability.setText(room.isAvailable() ? "Available" : "Not Available");

        viewHolder.addToCartButton.setOnClickListener(v -> {
            cartList.add(room);  // Add room to cart
            Toast.makeText(context, room.getRoomName() + " added to cart", Toast.LENGTH_SHORT).show();

            // Navigate to CartSummary
        });

        return convertView;
    }

    public static ArrayList<Room> getCartList() {
        return cartList;
    }
}
