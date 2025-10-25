package com.example.registrationdb;

import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    EditText t1,t2,t3,t4;
    SQLiteDatabase sdb;
    Button register_btn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        t1=(EditText)findViewById(R.id.editTextTextPersonName);
        t2=(EditText)findViewById(R.id.editTextTextPassword);
        t3=(EditText)findViewById(R.id.editTextTextEmailAddress);
        t4=(EditText)findViewById(R.id.editTextPhone);
        register_btn=(Button)findViewById(R.id.register_btn);
        sdb=openOrCreateDatabase("registerdb", Context.MODE_PRIVATE,null);
        sdb.execSQL("create table if not exists registert(name varchar(20),password varchar(20),email varchar(50), phone number) ");
        register_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContentValues values=new ContentValues();
                values.put("name",t1.getText().toString());
                values.put("password",t2.getText().toString());
                values.put("email",t3.getText().toString());

                values.put("phone",Integer.parseInt((t4.getText().toString())));
                long count=sdb.insert("registert",null,values);
                if(count>0){

                    Toast.makeText(getApplicationContext(),"Registration Successful!",Toast.LENGTH_LONG).show();
                    t1.setText("");
                    t2.setText("");
                    t3.setText("");
                    t4.setText("");
                }
                else{
                    Toast.makeText(getApplicationContext(),"Couldn't register!",Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
