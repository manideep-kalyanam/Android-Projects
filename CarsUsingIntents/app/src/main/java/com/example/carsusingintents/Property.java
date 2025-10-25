package com.example.carsusingintents;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class Property extends Fragment {
    ImageView img;
    TextView tv;

    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {

        View view = inflater.inflate(R.layout.property,viewGroup,false);

        img=(ImageView)view.findViewById(R.id.img);
        tv=(TextView)view.findViewById(R.id.desc);
        return view;
    }
    public void change(int iv, String sr) {
        img.setImageResource(iv);
        tv.setText(sr);
    }
}
