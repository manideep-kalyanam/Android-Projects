package com.example.dateandtimepickerex;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;
import android.content.Context;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {
    // declare objects for Button and EditText
    Button btnDate,btnTime;
    EditText etDate,etTime;
    private int mYear, mMonth, mDay, mHour, mMinute;
    DatePickerDialog datePickerDialog;
    TimePickerDialog timePickerDialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // create instances by XML ids
        btnDate=(Button)findViewById(R.id.btn_date);
        btnTime=(Button)findViewById(R.id.btn_time);
        etDate=(EditText)findViewById(R.id.in_date);
        etTime=(EditText)findViewById(R.id.in_time);
        
    }

    public void button_date(View view) {
        // Get Current Date by creating Calender instance
        final Calendar c= Calendar.getInstance();
        mYear=c.get(Calendar.YEAR);
        mMonth=c.get(Calendar.MONTH);
        mDay=c.get(Calendar.DAY_OF_MONTH);
        // create instance of DatePickerDialog class to create calander as dialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(MainActivity.this,new DatePickerDialog.OnDateSetListener() {

            @Override
            public void onDateSet(DatePicker view, int year,
                                  int monthOfYear, int dayOfMonth) {

                etDate.setText("Your BirthDay is on "+dayOfMonth + "-" + monthOfYear + "-" + year);

            }
        }, mYear, mMonth, mDay);
        datePickerDialog.show();
    }

    public void button_time(View view) {
        // Get Current Time
        final Calendar c = Calendar.getInstance();
        mHour = c.get(Calendar.HOUR_OF_DAY);
        mMinute = c.get(Calendar.MINUTE);

        // Launch Time Picker Dialog
        TimePickerDialog timePickerDialog = new TimePickerDialog(MainActivity.this, new TimePickerDialog.OnTimeSetListener() {

            @Override
            public void onTimeSet(TimePicker view, int hourOfDay,
                                  int minute) {

                etTime.setText("Celebrate at "+hourOfDay + ":" + minute);
            }
        }, mHour, mMinute, false);
        timePickerDialog.show();
    }
}