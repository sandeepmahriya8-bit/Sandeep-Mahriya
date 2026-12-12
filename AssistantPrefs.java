package com.rajai.assistant;

import android.content.Context;
import android.content.SharedPreferences;

public final class AssistantPrefs {
    private static final String FILE = "raj_ai_settings";
    private final SharedPreferences p;
    public AssistantPrefs(Context c) { p = c.getSharedPreferences(FILE, Context.MODE_PRIVATE); }
    public String get(String k, String d) { return p.getString(k, d); }
    public void set(String k, String v) { p.edit().putString(k, v).apply(); }
    public boolean getBool(String k, boolean d) { return p.getBoolean(k, d); }
    public void setBool(String k, boolean v) { p.edit().putBoolean(k, v).apply(); }
}
