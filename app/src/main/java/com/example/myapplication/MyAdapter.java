package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.myapplication.activity.ViewActivity;

public class MyAdapter extends BaseAdapter {
    private String[] list;
    private Context context;

    public MyAdapter(Context context, String[] list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() {
        return list.length;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @SuppressLint("ViewHolder")
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = LayoutInflater.from(context).inflate(R.layout.raw_item,parent,false);

        ImageView rawImg = convertView.findViewById(R.id.rawImg);
        ImageView rawFavIcon = convertView.findViewById(R.id.rawFavIcon);

        rawImg.setImageResource(R.drawable.me);

        rawFavIcon.setOnClickListener(v -> {
            if(rawFavIcon.getTag() != null && rawFavIcon.getTag().toString().contains("noFab")){
                rawFavIcon.setTag("isFab");
                Toast.makeText(context, "added to favorite", Toast.LENGTH_SHORT).show();
                rawFavIcon.setImageResource(R.drawable.fav_fill);

                //add favorite code here
            } else if (rawFavIcon.getTag() != null && rawFavIcon.getTag().toString().contains("isFab")) {
                rawFavIcon.setTag("noFab");
                Toast.makeText(context, "remove from favorite", Toast.LENGTH_SHORT).show();
                rawFavIcon.setImageResource(R.drawable.fav_outline);

                //remove favorite code here
            }
        });

        convertView.setOnClickListener(v->{
            Bitmap bitmap = ( (BitmapDrawable) rawImg.getDrawable() ).getBitmap();
            ViewActivity.MY_BITMAP = bitmap;

            context.startActivity(new Intent(context, ViewActivity.class));
        });






        return convertView;
    }
}
