package com.example.multiscreenactivitiesex;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button next1;
    TextView tv1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        next1=(Button)findViewById(R.id.button1);
        tv1=(TextView)findViewById(R.id.t1);
        tv1.setText("What is an android");
        next1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // when you click on the next button second activity is to display for
                // android uses intents
                Intent intent=new Intent(MainActivity.this,MainActivity2.class);
                startActivity(intent);
            }
        });
    }
}