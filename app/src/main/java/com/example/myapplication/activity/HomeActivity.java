package com.example.myapplication.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.model.ItemModel;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    List<ItemModel> itemModels;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        addingValue();
        GridView gridView = findViewById(R.id.dashboardGrid);
        gridView.setAdapter(new MyAdapter());
    }

    private void addingValue() {
        itemModels =new ArrayList<>();
        itemModels.add(new ItemModel("Back Hand",R.drawable.me));
        itemModels.add(new ItemModel("Front Hand",R.drawable.me));
        itemModels.add(new ItemModel("Finger",R.drawable.me));
        itemModels.add(new ItemModel("Bridal",R.drawable.me));
        itemModels.add(new ItemModel("Foot",R.drawable.me));
        itemModels.add(new ItemModel("Arm",R.drawable.me));
        itemModels.add(new ItemModel("Gol Tikki",R.drawable.me));
        itemModels.add(new ItemModel("Eid Special",R.drawable.me));
        itemModels.add(new ItemModel("favorite",R.drawable.me));
        itemModels.add(new ItemModel("More App",R.drawable.me));
    }

    private class MyAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return itemModels.size();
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
            convertView = LayoutInflater.from(getApplicationContext()).inflate(R.layout.raw_home,parent,false);

            TextView textView = convertView.findViewById(R.id.rawTv);
            ImageView imageView = convertView.findViewById(R.id.rawImg);

            ItemModel model = itemModels.get(position);
            textView.setText(model.getTitle());
            imageView.setImageResource(model.getImgResId());

            convertView.setOnClickListener(v -> {
                HostActivity.fragment_position = position;
                startActivity(new Intent(getApplicationContext(), HostActivity.class));
            });

            return convertView;
        }
    }
}