package com.example.myapplication.activity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.app.Fragment;

import com.example.myapplication.R;
import com.example.myapplication.fragment.ArmFragment;
import com.example.myapplication.fragment.BackHandFragment;
import com.example.myapplication.fragment.BridalFragment;
import com.example.myapplication.fragment.EidSpecialFragment;
import com.example.myapplication.fragment.FavoriteFragment;
import com.example.myapplication.fragment.FingerFragment;
import com.example.myapplication.fragment.FootFragment;
import com.example.myapplication.fragment.FrontHandFragment;
import com.example.myapplication.fragment.GolTikkiFragment;

public class HostActivity extends AppCompatActivity {
    public static int fragment_position = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_host);

        switch(fragment_position){
            case 0:
                changeFragment(new BackHandFragment());
                break;
            case 1:
                changeFragment(new FrontHandFragment());
                break;
            case 2:
                changeFragment(new FingerFragment());
                break;
            case 3:
                changeFragment(new BridalFragment());
                break;
            case 4:
                changeFragment(new FootFragment());
                break;
            case 5:
                changeFragment(new ArmFragment());
                break;
            case 6:
                changeFragment(new GolTikkiFragment());
                break;
            case 7:
                changeFragment(new EidSpecialFragment());
                break;
            case 8:
                changeFragment(new FavoriteFragment());
        }
    }

    private void changeFragment(Fragment fragment) {
        getFragmentManager().beginTransaction().replace(R.id.fragment_host, fragment).commit();
    }
    /*
    private class MyAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return 0;
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            return null;
        }
    }*/
}