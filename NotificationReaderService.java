package com.rajai.assistant;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

public class NotificationReaderService extends NotificationListenerService {
    private static volatile String latest = "अभी कोई नोटिफिकेशन उपलब्ध नहीं है।";
    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null || sbn.getNotification() == null) return;
        CharSequence title=sbn.getNotification().extras.getCharSequence("android.title");
        CharSequence text=sbn.getNotification().extras.getCharSequence("android.text");
        latest=(title==null?"":title.toString())+": "+(text==null?"":text.toString());
    }
    public static String latest() { return latest; }
}
