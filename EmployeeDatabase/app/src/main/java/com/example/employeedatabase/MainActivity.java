package com.example.employeedatabase;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText et1,et2,et3,et4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        et1=(EditText)findViewById(R.id.empid);
        et2=(EditText)findViewById(R.id.empname);
        et3=(EditText)findViewById(R.id.des);
        et4=(EditText)findViewById(R.id.dep);

    }
    public void onClickAddName(View view)
    {
        ContentValues values = new ContentValues();
        values.put(EmployeeProvider.EMPID,et1.getText().toString());
        values.put(EmployeeProvider.NAME,et2.getText().toString());
        values.put(EmployeeProvider.DES,et3.getText().toString());
        values.put(EmployeeProvider.DEP,et4.getText().toString());
        ContentResolver cr=getContentResolver();
        Uri uri = cr.insert(EmployeeProvider.CONTENT_URI, values);

        Toast.makeText(getBaseContext(),
                "record inserted", Toast.LENGTH_LONG).show();



    }
    public void onClickRetrieveStudents(View view){
        String[] projection={EmployeeProvider._ID,EmployeeProvider.EMPID,EmployeeProvider.NAME,EmployeeProvider.DES,EmployeeProvider.DEP};

        Uri uri=EmployeeProvider.CONTENT_URI;
        ContentResolver cr=getContentResolver();
        Cursor c = cr.query(uri, projection, null, null,null);
        if(c!=null) {
            while (c.moveToNext()) {

                Toast t = Toast.makeText(this,
                        c.getString(c.getColumnIndex(EmployeeProvider._ID)) +
                                ", " + c.getString(c.getColumnIndex(EmployeeProvider.EMPID)) +
                                ", " + c.getString(c.getColumnIndex(EmployeeProvider.NAME)) +
                                ", " + c.getString(c.getColumnIndex(EmployeeProvider.DES)) +
                                ", " + c.getString(c.getColumnIndex(EmployeeProvider.DEP)),
                        Toast.LENGTH_SHORT);
                t.show();
            }
        }
    }
    public void onClickDelete(View view)
    {
        int x;
        String empid=et1.getText().toString();
        String selection=EmployeeProvider.EMPID+" =? ";
        String[] selectionArgs={empid};// where name=?
        ContentResolver cr=getContentResolver();
        Uri uri=Uri.withAppendedPath(EmployeeProvider.CONTENT_URI,empid);

        x=cr.delete(uri,selection,selectionArgs);

        if(x>0)
        {
            Toast t=Toast.makeText(getApplicationContext(),"record deleted"+x,Toast.LENGTH_LONG);
            t.show();

        }

    }
    public void onClickUpdate(View view)
    {
        int x;
        String empid=et1.getText().toString();
        String newName=et2.getText().toString();
        String newDes=et3.getText().toString();
        String newDep=et4.getText().toString();
        String selection=EmployeeProvider.EMPID+" =?";
        String[] selectionArgs={empid};
        ContentValues values=new ContentValues();
        values.put(EmployeeProvider.NAME,newName);
        values.put(EmployeeProvider.DES,newDes);
        values.put(EmployeeProvider.DEP,newDep);
        ContentResolver cr=getContentResolver();
        Uri uri=EmployeeProvider.CONTENT_URI;
        x=cr.update(uri,values,selection,selectionArgs);
        Toast t=Toast.makeText(getApplicationContext(),"record updated"+x,Toast.LENGTH_LONG);
        t.show();

    }

}