package com.example.radiobuttonex;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    RadioGroup rg;
    RadioButton rb1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //instance of RadioGroup
        rg=(RadioGroup)findViewById(R.id.rg1);
        rg.clearCheck();
        rg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup rg, int checkedId) {
                rb1=(RadioButton)rg.findViewById(checkedId);
                if(checkedId !=-1)
                {
                    Toast.makeText(MainActivity.this,rb1.getText(),Toast.LENGTH_SHORT).show();
                }


            }
        });

    }
}