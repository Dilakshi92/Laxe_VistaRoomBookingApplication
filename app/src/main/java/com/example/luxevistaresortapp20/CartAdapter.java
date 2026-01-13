package com.example.luxevistaresortapp20;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class CartAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Room> cartList;

    public CartAdapter(Context context, ArrayList<Room> cartList) {
        this.context = context;
        this.cartList = cartList;
    }

    @Override
    public int getCount() {
        return cartList.size();
    }

    @Override
    public Object getItem(int position) {
        return cartList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        // Reuse or inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.cart_item, parent, false);
        }

        // Bind views
        ImageView roomImage = convertView.findViewById(R.id.roomImage);
        TextView roomName = convertView.findViewById(R.id.roomName);
        TextView roomPrice = convertView.findViewById(R.id.roomPrice);

        // Populate data
        Room room = cartList.get(position);

        byte[] imageBytes = room.getRoomImage();
        if (imageBytes != null) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            roomImage.setImageBitmap(bitmap);
        } else {
            roomImage.setImageResource(R.drawable.room_foreground);
        }

        roomName.setText(room.getRoomName());
        roomPrice.setText("Price: RS " + room.getRoomPrice());

        return convertView;
    }
}







