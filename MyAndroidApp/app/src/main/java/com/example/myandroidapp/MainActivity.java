package com.example.myandroidapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    @Override
    protected void onStart()
    {
        super.onStart();
        Log.d("onStart()","method invoked");
    }
    @Override
    protected void onResume()
    {
        super.onResume();
        Log.d("onResume()","CBIT");
    }

    @Override
    protected void onStop(){
        super.onStop();
        Log.d("onStop","Session ended");
    }

    @Override
    protected void onRestart(){
        super.onRestart();
        Log.d("onRestart","Session restarted");
    }
    @Override
    protected void onDestroy(){
        super.onDestroy();
        Log.d("onDestroy","Session ended");
    }
    @Override
    protected void onPause(){
        super.onPause();
        Log.d("onPause","Session interupted");
    }
}
