package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Item3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(android.R.layout.simple_list_item_1); // use built-in layout

        TextView textView = findViewById(android.R.id.text1);
        String name = getIntent().getStringExtra("subject_name");
        textView.setText("Bạn đã chọn: " + name);
        textView.setTextSize(18);
        textView.setPadding(16, 16, 16, 16);
    }
}
