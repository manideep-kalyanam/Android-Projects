package com.example.studentnotification;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    Button click;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        click=(Button)findViewById(R.id.clickMe);
        //check whether your version is oreo or above oreo
        final NotificationManager notificationManager=(NotificationManager)getSystemService(Context.NOTIFICATION_SERVICE);
        if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.O)
        {
            // create NotificationChannel
            NotificationChannel notificationChannel=new NotificationChannel("My Notification","NotificationExample", NotificationManager.IMPORTANCE_DEFAULT);

            notificationManager.createNotificationChannel(notificationChannel);
        }
        click.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // code for create and display notifications
                Bitmap bitmap= BitmapFactory.decodeResource(getResources(),R.drawable.ic_baseline_message_24);
                NotificationCompat.Builder builder=new NotificationCompat.Builder(MainActivity.this,"My Notification");
                builder.setContentTitle("Message");
                builder.setSmallIcon(R.drawable.ic_baseline_message_24);
                builder.setLargeIcon(bitmap);
                builder.setContentText("Good morning to all my dear students");
                builder.setSubText("see message");
                Intent intent= new Intent();
                intent.setComponent(new ComponentName(getApplicationContext(),MainActivity.class));
                PendingIntent pendingIntent=PendingIntent.getActivity(getApplicationContext(),0,intent,0);
                builder.setContentIntent(pendingIntent);
                notificationManager.notify(1,builder.build());

            }
        });
    }
}