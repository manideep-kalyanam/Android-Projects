package com.example.studentregistrationform;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.view.View.OnClickListener;
import android.widget.EditText;
import android.widget.TextView;

import com.example.studentregistrationform.R;

public class MainActivity extends AppCompatActivity {
    TextView result;
    EditText firstname, lastname, address, city, pincode, state, country, others,uname,email,mobile;
    Button b1,b2;



    @SuppressLint("CutPasteId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        firstname= (EditText) findViewById(R.id.edt_firstName);
        lastname= (EditText) findViewById(R.id.edt_lastname);
        email= (EditText) findViewById(R.id.edt_email);
        mobile= (EditText) findViewById(R.id.edt_mobile);
        address= (EditText) findViewById(R.id.edt_address);
        city= (EditText) findViewById(R.id.edt_city);
        pincode= (EditText) findViewById(R.id.edt_pincode);
        state= (EditText) findViewById(R.id.edt_state);
        country= (EditText) findViewById(R.id.edt_country);
        others= (EditText) findViewById(R.id.edt_hobbies6);
        uname= (EditText) findViewById(R.id.edt_address);
        b1=(Button)findViewById(R.id.btsubmit);
        //you have to register onClick litstener with login button
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (firstname.getText().toString().isEmpty() || lastname.getText().toString().isEmpty() || address.getText().toString().isEmpty() || city.getText().toString().isEmpty()
                        || pincode.getText().toString().isEmpty() || state.getText().toString().isEmpty() || country.getText().toString().isEmpty()) {
                    result.setText("Please Fill All the Details");
                }
            }
        });
        b2 =(Button)findViewById(R.id.btreset);
        b2.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                uname.setText(" ");
            }

        });
    }
}
