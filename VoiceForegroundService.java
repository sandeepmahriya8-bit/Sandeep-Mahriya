package com.rajai.assistant;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;

/*
 * Foreground-service foundation only. A production always-listening wake-word engine
 * requires a licensed/on-device wake-word model, explicit opt-in, battery testing,
 * and OS-compliant start flow. This service intentionally does not secretly record.
 */
public class VoiceForegroundService extends Service {
    private static final String CHANNEL="raj_voice";
    @Override public void onCreate() {
        super.onCreate();
        if(Build.VERSION.SDK_INT>=26) {
            NotificationManager nm=getSystemService(NotificationManager.class);
            nm.createNotificationChannel(new NotificationChannel(CHANNEL,"RAJ AI Voice",NotificationManager.IMPORTANCE_LOW));
            Notification n=new Notification.Builder(this,CHANNEL)
                .setContentTitle("RAJ AI Voice Service")
                .setContentText("Voice service is active only after you start it.")
                .setSmallIcon(android.R.drawable.ic_btn_speak_now).build();
            startForeground(71,n);
        }
    }
    @Override public int onStartCommand(Intent i,int flags,int id) { return START_NOT_STICKY; }
    @Override public IBinder onBind(Intent i) { return null; }
}
