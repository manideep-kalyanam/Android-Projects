package com.example.callyourfriend;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    EditText e;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    public void dial(View view){
        Intent i =new Intent(Intent.ACTION_DIAL);
        e=findViewById((R.id.number));
        i.setData(Uri.parse("tel:"+e.getText().toString()));
        startActivity(i);
    }
}
