package com.rajai.assistant;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private LinearLayout messages;
    private EditText input;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(18, 24, 38));
        getWindow().setNavigationBarColor(Color.BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 18, 20, 16);
        root.setBackgroundColor(Color.rgb(12, 18, 30));

        TextView title = new TextView(this);
        title.setText("RAJ AI");
        title.setTextColor(Color.WHITE);
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 12, 0, 18);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        ScrollView scroll = new ScrollView(this);
        messages = new LinearLayout(this);
        messages.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(messages);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        addMessage("RAJ AI", "राम-राम! मैं RAJ AI हूँ। अभी यह शुरुआती ऐप स्क्रीन है। AI कनेक्शन अगली चरण में जोड़ा जाएगा।");

        LinearLayout composer = new LinearLayout(this);
        composer.setOrientation(LinearLayout.HORIZONTAL);
        input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("अपना सवाल लिखें...");
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.LTGRAY);
        composer.addView(input, new LinearLayout.LayoutParams(0, -2, 1));

        Button send = new Button(this);
        send.setText("भेजें");
        send.setOnClickListener(v -> {
            String question = input.getText().toString().trim();
            if (!question.isEmpty()) {
                addMessage("आप", question);
                addMessage("RAJ AI", "अभी AI provider कनेक्ट नहीं है। अगले चरण में सुरक्षित API सेटिंग और Multi-AI सिस्टम जोड़ा जाएगा।");
                input.setText("");
            }
        });
        composer.addView(send, new LinearLayout.LayoutParams(-2, -2));
        root.addView(composer);
        setContentView(root);
    }

    private void addMessage(String who, String body) {
        TextView item = new TextView(this);
        item.setText(who + "\n" + body);
        item.setTextColor(Color.WHITE);
        item.setTextSize(16);
        item.setPadding(16, 14, 16, 14);
        item.setBackgroundColor(Color.rgb(31, 43, 62));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, 8, 0, 8);
        messages.addView(item, lp);
    }
}
