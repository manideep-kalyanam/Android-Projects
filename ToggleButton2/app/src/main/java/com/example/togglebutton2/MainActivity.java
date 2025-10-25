package com.example.togglebutton2;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import android.widget.ToggleButton;

public class MainActivity extends AppCompatActivity {
    ToggleButton tb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tb=(ToggleButton)findViewById(R.id.togglebutton);
        tb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(tb.isChecked())//enabled return true
                {
                    String enabled="You enabled the button";
                    tb.setChecked(true);
                    Toast.makeText(getApplicationContext(),enabled,Toast.LENGTH_LONG).show();
                }
                else{
                    String disabled="You disabled the button";
                    //tb.setChecked(true);
                    Toast.makeText(getApplicationContext(),disabled,Toast.LENGTH_LONG).show();
                    tb.setChecked(false);
                }
            }
        });
    }
}