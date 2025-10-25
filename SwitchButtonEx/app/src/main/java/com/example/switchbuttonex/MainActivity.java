package com.example.switchbuttonex;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Switch;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    Switch s;
    String s1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        s=(Switch)findViewById(R.id.switchbutton);
        s.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(s.isChecked())
                {
                    s1="your Wifi is turned on";

                }
                else
                {
                    s1="your wifi is turned off";
                }
                Toast.makeText(getApplicationContext(),s1,Toast.LENGTH_LONG).show();
            }
        });
    }
}