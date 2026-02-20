package com.example.myapplication.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.app.Fragment;
import android.widget.ListView;

import com.example.myapplication.MyAdapter;
import com.example.myapplication.R;

public class EidSpecialFragment extends Fragment {

    public EidSpecialFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_main, container, false);

        String[] list;
        list = getResources().getStringArray(R.array.back_hend_fragment);
        ListView listView = view.findViewById(R.id.fragment_list);
        listView.setAdapter(new MyAdapter(getActivity(),list));
        return view;
    }
}