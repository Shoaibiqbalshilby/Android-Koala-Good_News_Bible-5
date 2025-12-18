package com.ibaks.goodnewsbible.app;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;

import androidx.core.app.NotificationCompat;

import com.ibaks.goodnewsbible.R;
import com.ibaks.goodnewsbible.Started;

import java.util.Random;


public class NotificationReceiver extends BroadcastReceiver {

    private int wordID;

    private Random r = new Random();
    private MediaPlayer mp;

    @Override
    public void onReceive(Context context, Intent intent) {

        mp = new MediaPlayer();
        Notify(context);

    }

    private void Notify(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        Intent repeating_Intent = new Intent(context, Started.class);
        repeating_Intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(context, 100,
                repeating_Intent, PendingIntent.FLAG_UPDATE_CURRENT);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "dailyVerseNotificationChannel")
                .setContentIntent(pendingIntent)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setLargeIcon(BitmapFactory.decodeResource(context.getResources(), R.mipmap.ic_launcher))
                .setContentTitle("Hello Ahmed")
                .setContentText("This is description")
                .setAutoCancel(true);

        notificationManager.notify(100, builder.build());
//        playSound(sound, context);
    }

    private void playSound(String sound_name, Context context){

        if(sound_name != null){
            Resources res = context.getResources();
            int soundId = res.getIdentifier(sound_name,
                    "raw", context.getPackageName());

            if(soundId == 0){
//                        Toast.makeText(this, "Sound not found", Toast.LENGTH_SHORT).show();
            }else{
                mp.stop();
                mp.release();
                mp = MediaPlayer.create(context, soundId);
                mp.start();
            }
        }
    }

}

