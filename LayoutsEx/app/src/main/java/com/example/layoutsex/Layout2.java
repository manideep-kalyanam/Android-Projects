package com.example.layoutsex;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class Layout2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout2);
    }

    public void previous(View view) {
        Intent intent2= new Intent(getApplicationContext(),MainActivity.class);
        startActivity(intent2);
    }
}