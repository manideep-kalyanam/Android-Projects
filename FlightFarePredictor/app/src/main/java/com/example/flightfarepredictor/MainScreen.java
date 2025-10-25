package com.example.flightfarepredictor;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainScreen extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    int p;
    String[] source={"Source","Banglore", "Chennai", "Delhi", "Kolkata","Mumbai"};
    String[] destination={"Destination","Banglore", "Cochin", "Delhi", "Hyderabad", "Kolkata", "New Delhi"};
    String[] stops={"Number of stops","non-stop","1 stop","2 stops","3 stops","4 stops"};
    String[] airline={"Select Airline","Air Asia", "Air India", "GoAir", "IndiGo", "Jet Airways", "Jet Airways Business", "Multiple carriers",
                      "Multiple carriers Premium economy", "SpiceJet", "Trujet", "Vistara", "Vistara Premium economy"};
    TextView tvDate,tvDepTime,tvArrTime;
    private int mYear, mMonth, mDay, mDHour, mDMinute, mAHour, mAMinute;
    DatePickerDialog datePickerDialog;
    TimePickerDialog timePickerDialog;
    float[] input = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                     0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mainscreen);
        tvDate=(TextView) findViewById(R.id.textViewDate);
        tvDepTime=(TextView)findViewById(R.id.textViewDep);
        tvArrTime=(TextView)findViewById(R.id.textViewArr);

        p=1;
        Spinner spin1 = (Spinner) findViewById(R.id.spinner1);
        spin1.setOnItemSelectedListener(this);
        ArrayAdapter aa1 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,source);
        aa1.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spin1.setAdapter(aa1);

        p=2;
        Spinner spin2 = (Spinner) findViewById(R.id.spinner2);
        spin2.setOnItemSelectedListener(this);
        ArrayAdapter aa2 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,destination);
        aa2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spin2.setAdapter(aa1);

        p=3;
        Spinner spin3 = (Spinner) findViewById(R.id.spinner3);
        spin1.setOnItemSelectedListener(this);
        ArrayAdapter aa3 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,stops);
        aa3.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spin3.setAdapter(aa1);

        p=4;
        Spinner spin4 = (Spinner) findViewById(R.id.spinner4);
        spin4.setOnItemSelectedListener(this);
        ArrayAdapter aa4 = new ArrayAdapter(this,android.R.layout.simple_spinner_item,airline);
        aa4.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spin4.setAdapter(aa4);

    }

    @Override
    public void onItemSelected(AdapterView<?> x, View arg1, int position,long id) {
        if(position>0 && p==1)
            Toast.makeText(getApplicationContext(), source[position], Toast.LENGTH_LONG).show();
            input[position-1]=1;
        if(position>0 && p==2)
            Toast.makeText(getApplicationContext(), destination[position], Toast.LENGTH_LONG).show();
            input[5+position-1]=1;
        if(position>0 && p==3)
            Toast.makeText(getApplicationContext(), stops[position], Toast.LENGTH_LONG).show();
            input[19+position-1]=1;
        if(position>0 && p==4)
            Toast.makeText(getApplicationContext(), airline[position], Toast.LENGTH_LONG).show();
            input[20+position-1]=1;
    }

    @Override
    public void onNothingSelected(AdapterView<?> x) {
    }

    public void date(View view) {
        final Calendar c= Calendar.getInstance();
        mYear=c.get(Calendar.YEAR);
        mMonth=c.get(Calendar.MONTH);
        mDay=c.get(Calendar.DAY_OF_MONTH);
        DatePickerDialog datePickerDialog = new DatePickerDialog(MainScreen.this, new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year,
                                  int monthOfYear, int dayOfMonth) {

                tvDate.setText(dayOfMonth + "-" + (monthOfYear+1) + "-" + year);

            }
        }, mYear, mMonth, mDay);
        datePickerDialog.show();
    }


    public void Departure(View view) {
        // Get Current Time
        final Calendar c = Calendar.getInstance();
        mDHour = c.get(Calendar.HOUR_OF_DAY);
        mDMinute = c.get(Calendar.MINUTE);

        // Launch Time Picker Dialog
        TimePickerDialog timePickerDialog = new TimePickerDialog(MainScreen.this, new TimePickerDialog.OnTimeSetListener() {

            @Override
            public void onTimeSet(TimePicker view, int hourOfDay,
                                  int minute) {

                tvDepTime.setText(hourOfDay + ":" + minute);
            }
        }, mDHour, mDMinute, false);
        timePickerDialog.show();
    }


    public void Arrival(View view) {
        // Get Current Time
        final Calendar c = Calendar.getInstance();
        mAHour = c.get(Calendar.HOUR_OF_DAY);
        mAMinute = c.get(Calendar.MINUTE);

        // Launch Time Picker Dialog
        TimePickerDialog timePickerDialog = new TimePickerDialog(MainScreen.this, new TimePickerDialog.OnTimeSetListener() {

            @Override
            public void onTimeSet(TimePicker view, int hourOfDay,
                                  int minute) {

                tvArrTime.setText(hourOfDay + ":" + minute);
            }
        }, mAHour, mAMinute, false);
        timePickerDialog.show();
    }



}