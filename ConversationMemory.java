package com.rajai.assistant;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

public class ConversationMemory {
    private final AssistantPrefs prefs;
    public ConversationMemory(Context c) { prefs = new AssistantPrefs(c); }
    public synchronized void add(String role, String content) {
        try {
            JSONArray a = new JSONArray(prefs.get("history", "[]"));
            JSONObject item = new JSONObject();
            item.put("role", role); item.put("content", content);
            a.put(item);
            while (a.length() > 40) {
                JSONArray b = new JSONArray();
                for (int i=1;i<a.length();i++) b.put(a.get(i));
                a = b;
            }
            prefs.set("history", a.toString());
        } catch (Exception ignored) {}
    }
    public synchronized JSONArray get() {
        try { return new JSONArray(prefs.get("history", "[]")); }
        catch (Exception e) { return new JSONArray(); }
    }
    public void clear() { prefs.set("history", "[]"); }
}
