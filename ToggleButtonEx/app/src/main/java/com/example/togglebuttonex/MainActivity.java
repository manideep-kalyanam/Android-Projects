package com.example.togglebuttonex;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.widget.ToggleButton;

public class MainActivity extends AppCompatActivity {
    ToggleButton tb1,tb2;
    Button b1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // creating objects for components by their id used in xml file
        tb1=(ToggleButton)findViewById(R.id.toggleButton1);
        tb2=(ToggleButton)findViewById(R.id.toggleButton2);
        b1=(Button)findViewById(R.id.button);
        // register listeners with Button Class
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String status="ToggleButton1:\t"+tb1.getText().toString()+"\nToggleButton2:\t"+tb2.getText().toString();
                Toast.makeText(getApplicationContext(),status,Toast.LENGTH_LONG).show();
            }
        });
    }
}