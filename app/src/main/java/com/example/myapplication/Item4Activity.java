package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Item4Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView textView = new TextView(this);
        textView.setPadding(24, 24, 24, 24);
        textView.setTextSize(18);

        String title = getIntent().getStringExtra("title");
        String time = getIntent().getStringExtra("time");

        textView.setText("Chi tiết hoạt động:\n\n" + title + "\nThời gian: " + time);
        setContentView(textView);
    }
}
