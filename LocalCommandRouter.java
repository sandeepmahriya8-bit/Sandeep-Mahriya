package com.rajai.assistant;

import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.provider.Settings;
import java.util.Locale;

public class LocalCommandRouter {
    public interface Result { void show(String text); }
    private final Context c;
    public LocalCommandRouter(Context c) { this.c=c; }
    public boolean run(String raw, Result result) {
        String s=raw.toLowerCase(new Locale("hi","IN"));
        try {
            if(s.contains("सेटिंग") || s.contains("settings")) {
                c.startActivity(new Intent(Settings.ACTION_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                result.show("फोन की Settings खोल रहा हूँ।"); return true;
            }
            if(s.contains("वाईफाई") || s.contains("wifi")) {
                c.startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                result.show("Wi-Fi Settings खोल रहा हूँ।"); return true;
            }
            if(s.contains("ब्लूटूथ") || s.contains("bluetooth")) {
                c.startActivity(new Intent(Settings.ACTION_BLUETOOTH_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                result.show("Bluetooth Settings खोल रहा हूँ।"); return true;
            }
            if(s.contains("टॉर्च") || s.contains("torch") || s.contains("flash")) {
                CameraManager cm=(CameraManager)c.getSystemService(Context.CAMERA_SERVICE);
                String id=cm.getCameraIdList()[0];
                cm.setTorchMode(id, true);
                result.show("टॉर्च चालू करने की कोशिश की। बंद करने के लिए Settings/फोन कंट्रोल इस्तेमाल करें।"); return true;
            }
            if(s.startsWith("youtube") || s.contains("यूट्यूब")) {
                Intent i=c.getPackageManager().getLaunchIntentForPackage("com.google.android.youtube");
                if(i!=null) c.startActivity(i); else c.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com")));
                result.show("YouTube खोल रहा हूँ।"); return true;
            }
            if(s.contains("कैमरा") || s.contains("camera")) {
                c.startActivity(new Intent("android.media.action.IMAGE_CAPTURE").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                result.show("कैमरा खोल रहा हूँ।"); return true;
            }
        } catch(Exception e) { result.show("यह कमांड पूरी नहीं हुई: "+e.getMessage()); return true; }
        return false;
    }
}
