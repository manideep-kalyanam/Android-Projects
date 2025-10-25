package com.example.userauthentication;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;

public class Login extends AppCompatActivity {
    EditText user, pass;
    Button b;
    AlertDialog.Builder builder;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);
        user=(EditText)findViewById(R.id.username);
        pass=(EditText)findViewById(R.id.password);
        b=(Button)findViewById(R.id.l_login);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    FileInputStream Fin=openFileInput("LoginDetails.txt");
                    InputStreamReader Fin2=new InputStreamReader(Fin);
                    BufferedReader B= new BufferedReader(Fin2);
                    String Username=user.getText().toString();
                    String Password=pass.getText().toString();
                    String line=null;
                    String [] UP;
                    int status=0;
                    while ((line=B.readLine())!=null){ UP=line.split(" ");
                        if (Username.equals(UP[0]) && Password.equals(UP[1]))
                        {
                            status=1;
                            break;
                        }
                    }
                    if (status==1)
                    {
                        builder.setTitle(Username);
                        builder.setMessage("Your login is successful").setCancelable(true);
                        builder.show();
                    }
                    else{
                        builder.setTitle("Username: "+Username);
                        builder.setMessage("Invalid credentials").setCancelable(true);
                        builder.show();
                    }
                }
                catch (Exception e){
                    Toast.makeText(Login.this, "Error", Toast.LENGTH_LONG).show();
                }
            }
        });
        builder=new AlertDialog.Builder(this);
    }
}
