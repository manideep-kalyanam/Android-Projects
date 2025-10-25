package com.example.spinnerex;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener{
    // initialize array of strings
    String[] courses={"Select your favourite game","Cricket","Badminton","Basketball","Football","Chess"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
//Create instance of Spinner from XML id
        Spinner spin = (Spinner) findViewById(R.id.course);
//  add the listener onItemSelectedListener to the Spinner object
        spin.setOnItemSelectedListener(this);// this refer to OnItemSelectedListener

//Creating instance of ArrayAdapter to add the list of courses
        ArrayAdapter aa = new ArrayAdapter(this,android.R.layout.simple_spinner_item,courses);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//Setting the ArrayAdapter data on the Spinner
        spin.setAdapter(aa);
    }
    //Performing action onItemSelected and onNothing selected
    @Override
    public void onItemSelected(AdapterView<?> x, View arg1, int position,long id) {
        if(position>0)
            Toast.makeText(getApplicationContext(), courses[position], Toast.LENGTH_LONG).show();
    }

    @Override
    public void onNothingSelected(AdapterView<?> x) {
// TODO Auto-generated method stub

    }
}