package com.example.carsusingintents;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

import java.util.Arrays;

public class Maruti extends Fragment {

    ListView lv;

    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup,Bundle bundle) {

        View view=inflater.inflate(R.layout.maruti,viewGroup,false);

        lv=(ListView)view.findViewById(R.id.lmaruti);
        String cars[]={"Dzire","Brezza","Ertiga"};
        ArrayAdapter arrayAdapter=new
                ArrayAdapter(getContext(),android.R.layout.simple_list_item_1,Arrays.asList(cars)); lv.setAdapter(arrayAdapter);

        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override

            public void onItemClick(AdapterView<?>adapterView, View view, int i, long l) {
                Property p=(Property)getFragmentManager().findFragmentById(R.id.fragc); String prop="";
                if(i==0){

                    prop="Engine capacity – 1.2 liter\nSeating capacity - 5\nFuel type - Petrol"; p.change(R.drawable.dzire,prop);

                }
                else if(i==1){

                    prop="Engine capacity – 1.5 liter\nSeating capacity - 5\nFuel type - Diesel"; p.change(R.drawable.brezza,prop);

                }
                else if(i==2){

                    prop="Engine capacity – 1.5 liter\nSeating capacity - 7\nFuel type - Petrol"; p.change(R.drawable.ertiga,prop);

                }
            }


        });

        return view;
    }
}
