package com.rajai.assistant;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class LlmClient {
    public interface Callback { void done(String answer, String error); }
    private final AssistantPrefs prefs;
    private final ConversationMemory memory;
    public LlmClient(Context c) { prefs = new AssistantPrefs(c); memory = new ConversationMemory(c); }

    public void ask(String prompt, Callback cb) {
        new Thread(() -> {
            HttpURLConnection conn = null;
            try {
                String endpoint = prefs.get("endpoint", "").trim();
                String key = prefs.get("api_key", "").trim();
                String model = prefs.get("model", "gpt-4o-mini").trim();
                if (endpoint.isEmpty() || key.isEmpty()) {
                    String local = "मैं RAJ AI हूँ। Online जवाबों के लिए Settings में अपना OpenAI-compatible endpoint, model और API key जोड़ें। अभी मैं Local Assistant Mode में हूँ।";
                    memory.add("user", prompt); memory.add("assistant", local);
                    cb.done(local, null); return;
                }
                JSONObject body = new JSONObject();
                JSONArray messages = new JSONArray();
                JSONObject sys = new JSONObject();
                sys.put("role", "system");
                sys.put("content", "You are RAJ AI, a helpful personal assistant. Reply in the user's language, especially Hindi, English, or Rajasthani/Shekhawati when possible. Be honest about limitations. Ask confirmation before consequential actions.");
                messages.put(sys);
                JSONArray history = memory.get();
                int start = Math.max(0, history.length()-16);
                for (int i=start;i<history.length();i++) messages.put(history.getJSONObject(i));
                JSONObject user = new JSONObject(); user.put("role","user"); user.put("content",prompt); messages.put(user);
                body.put("model", model); body.put("messages", messages); body.put("temperature", 0.7);
                URL url = new URL(endpoint);
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST"); conn.setConnectTimeout(20000); conn.setReadTimeout(30000);
                conn.setDoOutput(true); conn.setRequestProperty("Content-Type","application/json");
                conn.setRequestProperty("Authorization","Bearer "+key);
                try(OutputStream os=conn.getOutputStream()){ os.write(body.toString().getBytes("UTF-8")); }
                int code = conn.getResponseCode();
                InputStream is = code >= 200 && code < 300 ? conn.getInputStream() : conn.getErrorStream();
                String response = read(is);
                if (code < 200 || code >= 300) throw new Exception("Server HTTP "+code+": "+response);
                JSONObject json = new JSONObject(response);
                String answer = json.getJSONArray("choices").getJSONObject(0).getJSONObject("message").getString("content");
                memory.add("user", prompt); memory.add("assistant", answer);
                cb.done(answer, null);
            } catch(Exception e) { cb.done(null, e.getMessage()); }
            finally { if(conn!=null) conn.disconnect(); }
        }).start();
    }
    private String read(InputStream in) throws Exception {
        if(in==null) return "";
        ByteArrayOutputStream out=new ByteArrayOutputStream();
        byte[] b=new byte[4096]; int n;
        while((n=in.read(b))!=-1) out.write(b,0,n);
        return out.toString("UTF-8");
    }
}
