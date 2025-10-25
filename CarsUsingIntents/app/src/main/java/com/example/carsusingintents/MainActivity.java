package com.example.carsusingintents;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.View;


public class MainActivity extends AppCompatActivity {
    FragmentManager fragmentManager;
    FragmentTransaction fragmentTransaction;

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fragmentManager= getSupportFragmentManager();
        fragmentTransaction= fragmentManager.beginTransaction();
        fragmentTransaction.add(R.id.fragb,new Maruti());
        fragmentTransaction.add(R.id.fragc,new Property());
        fragmentTransaction.commit();
    }

    public void maruti(View view) {

        fragmentTransaction= fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.fragb,new Maruti());
        fragmentTransaction.replace(R.id.fragc,new Property());
        fragmentTransaction.commit();
    }
    public void hyundai(View view) {

        fragmentTransaction= fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.fragb,new Hyundai());
        fragmentTransaction.replace(R.id.fragc,new Property());
        fragmentTransaction.commit();
    }
    public void toyota(View view) {

        fragmentTransaction= fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.fragb,new Toyota());
        fragmentTransaction.replace(R.id.fragc,new Property());
        fragmentTransaction.commit();
    }
    public void mahindra(View view) {

        fragmentTransaction= fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.fragb,new Mahindra());
        fragmentTransaction.replace(R.id.fragc,new Property());
        fragmentTransaction.commit();
    }
}
