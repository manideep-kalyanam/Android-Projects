package com.example.notificationex2;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void notification(View view) {

        LayoutInflater layoutInflater=getLayoutInflater();
        View layout=layoutInflater.inflate(R.layout.custom_toast,(ViewGroup)findViewById(R.id.custom_toast_layout));
        Toast toast=new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_LONG);
        toast.setGravity(Gravity.CENTER_HORIZONTAL,0,350);
        toast.setView(layout);

        final NotificationManager notificationManager=(NotificationManager)getSystemService(Context.NOTIFICATION_SERVICE);

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel notificationChannel=new NotificationChannel("My Notification","NotificationExample",NotificationManager.IMPORTANCE_DEFAULT);
            notificationManager.createNotificationChannel(notificationChannel);
        }

        NotificationCompat.Builder n=new NotificationCompat.Builder(MainActivity.this,"My Notification");
        n.setSmallIcon(R.drawable.ic_baseline_notifications_24);

        Bitmap bitmap= BitmapFactory.decodeResource(getResources(),R.drawable.ic_baseline_notifications_24);
        n.setLargeIcon(bitmap);

        Bitmap bit= BitmapFactory.decodeResource(getResources(),R.drawable.facebook);
        n.setLargeIcon(bit);

        n.setContentTitle("Facebook");
        n.setContentText("You have some new notifications");
        n.setSubText("See Message!");


        Intent intent=getPackageManager().getLaunchIntentForPackage("com.facebook.katana");

        PendingIntent pi=PendingIntent.getActivity(getApplicationContext(),0,intent,0);

        n.setContentIntent(pi);
        n.setAutoCancel(true);

        long[] vibrate={100,200,300,400};
        n.setVibrate(vibrate);
        Uri uri= RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        n.setSound(uri);

        notificationManager.notify(1,n.build());
        toast.show();
    }
}
