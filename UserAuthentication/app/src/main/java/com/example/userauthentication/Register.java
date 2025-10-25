package com.example.userauthentication;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.io.FileOutputStream;

public class Register extends AppCompatActivity {
    EditText user,pass;
    Button b;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);
        user=(EditText)findViewById(R.id.R_username);
        pass=(EditText)findViewById(R.id.R_password); b=(Button)findViewById(R.id.R_register);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String temp1 = user.getText().toString() + " " + pass.getText().toString() + "\n";
                    FileOutputStream Fout = openFileOutput("LoginDetails.txt", MODE_APPEND);
                    Fout.write(temp1.getBytes());
                    Fout.close();
                    Toast.makeText(Register.this, user.getText().toString() + ", your account created", Toast.LENGTH_LONG).show();
                }
                catch (Exception e)
                {
                    Toast.makeText(Register.this, user.getText().toString() + ", not registered. Please register.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
