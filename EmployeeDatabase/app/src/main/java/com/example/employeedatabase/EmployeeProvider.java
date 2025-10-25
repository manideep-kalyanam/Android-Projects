package com.example.employeedatabase;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;

public class EmployeeProvider extends ContentProvider {

    static final String PROVIDER_NAME = "com.example.employeedatabase.EmployeeProvider";

    static final String URL = "content://" + PROVIDER_NAME + "/students";
    static final Uri CONTENT_URI = Uri.parse(URL);

    static final String _ID = "_id";
    static final String EMPID = "empid";
    static final String NAME = "empname";
    static final String DES = "des";
    static final String DEP = "dep";

    static final int EMPLOYEES = 1;
    static final int EMPLOYEE_ID = 2;

    static final UriMatcher uriMatcher;
    static{

        uriMatcher = new UriMatcher(UriMatcher.NO_MATCH);

        uriMatcher.addURI(PROVIDER_NAME, "employees", EMPLOYEES);// access all the rows in table
        uriMatcher.addURI(PROVIDER_NAME, "employees/*", EMPLOYEE_ID);//any type of columns

    }

    /**
     * Database specific constant declarations
     */

    private SQLiteDatabase db;
    static final String DATABASE_NAME = "College";
    static final String EMPLOYEES_TABLE_NAME = "employees";
    static final int DATABASE_VERSION = 1;
    static final String CREATE_DB_TABLE =
            " CREATE TABLE " + EMPLOYEES_TABLE_NAME +
                    " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " empid TEXT NOT NULL, " +
                    " empname TEXT NOT NULL, " +
                    " des TEXT NOT NULL, " +
                    " dep TEXT NOT NULL);";



    private static class DatabaseHelper extends SQLiteOpenHelper {
        DatabaseHelper(Context context){

            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL(CREATE_DB_TABLE);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " +  EMPLOYEES_TABLE_NAME);
            onCreate(db);
        }
    }

    @Override
    public boolean onCreate() {
        Context context = getContext();
        DatabaseHelper dbHelper = new DatabaseHelper(context);


        db = dbHelper.getWritableDatabase();
        return (db == null)? false:true;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {


        long rowID = db.insert(EMPLOYEES_TABLE_NAME, "", values);


        if (rowID > 0) {
            Uri _uri = ContentUris.withAppendedId(CONTENT_URI, rowID);

            return _uri;
        }

        throw new SQLException("Failed to add a record into " + uri);
    }

    @Override
    public Cursor query(Uri uri, String[] projection,
                        String selection, String[] selectionArgs, String sortOrder) {
        Context context = getContext();
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        db=dbHelper.getReadableDatabase();
        Cursor cursor;
        if (sortOrder == null || sortOrder == ""){

            sortOrder =_ID;
        }


        switch (uriMatcher.match(uri)) {
            case EMPLOYEES:
                cursor = db.query(EMPLOYEES_TABLE_NAME,projection,	selection,
                        selectionArgs,null, null, sortOrder);
                break;

            case EMPLOYEE_ID:
                cursor = db.query(EMPLOYEES_TABLE_NAME,	projection,	selection,
                        selectionArgs,null, null, sortOrder);
                break;

            default:
                throw new IllegalArgumentException("Unknown URI " + uri);
        }



        return cursor;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        int count=0;
        switch(uriMatcher.match(uri))
        {
            case EMPLOYEE_ID:
                count=db.delete(EMPLOYEES_TABLE_NAME,selection,selectionArgs);
                break;
            default:
                throw new IllegalArgumentException("Unknown URI " + uri);
        }

        return count;

    }
    @Override
    public int update(Uri uri, ContentValues values,
                      String selection, String[] selectionArgs) {
        int count = 0;
        switch (uriMatcher.match(uri))
        {
            case EMPLOYEE_ID:
                count=db.update(EMPLOYEES_TABLE_NAME,values,selection,selectionArgs);
                //return count;
                break;

            default:
                throw new IllegalArgumentException("Unknown URI " + uri);
        }

        return count;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

}
