package com.example.logindb;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

public class MainActivity extends AppCompatActivity{
    private EditText e1,e2;
    private Button b;
    SQLiteDatabase myDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        e1=(EditText)findViewById(R.id.user);
        e2=(EditText)findViewById(R.id.password);
        b=(Button)findViewById(R.id.login);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validate();
            }
        });
        myDB=openOrCreateDatabase("mydb", Context.MODE_PRIVATE,null);
        myDB.execSQL("Create table if not exists users(userID varchar(20),password varchar(10))");
        Cursor cursor=myDB.rawQuery("Select * from users",new String[] {});
        if (!(cursor.getCount()>0)){
            ContentValues contentValues=new ContentValues();
            contentValues.put("userID","Manideep");
            contentValues.put("password","12345678");
            myDB.insert("users",null,contentValues);
        }
    }

    private void validate() {
        if(e1.getText().toString().equals("")){
            Toast.makeText(MainActivity.this,"Enter UserID",Toast.LENGTH_LONG).show();
        }
        else if(e2.getText().toString().equals("")){
            Toast.makeText(MainActivity.this,"Enter Password",Toast.LENGTH_LONG).show();
        }
        else{
            checkUser(e1.getText().toString());
        }
    }
    public void checkUser(String userID){
        Cursor cursor=myDB.rawQuery("Select * from users where userID=?",new String[] {userID});
        if (cursor.getCount()>0)
            checkpassword(userID,e2.getText().toString());
        else
            Toast.makeText(MainActivity.this,"No such user exits",Toast.LENGTH_SHORT).show();
    }
    public void checkpassword(String user,String passwd){
        Cursor c=myDB.rawQuery("Select * from users where userID=? and password=?",new String[] {user,passwd});
        if(c.getCount()>0){
            Intent i=new Intent(MainActivity.this,Login.class);
            startActivity(i);
        }
        else
            Toast.makeText(MainActivity.this,"Incorrect password",Toast.LENGTH_SHORT).show();
    }
}
