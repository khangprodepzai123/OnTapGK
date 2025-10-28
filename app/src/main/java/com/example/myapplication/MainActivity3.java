package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    ListView listView;
    String[] subjects = {
            "Tin học đại cương",
            "Lập trình Java",
            "Phát triển Ứng dụng web",
            "Khai phá dữ liệu lớn",
            "Kinh tế chính trị Mác - Lê nin",
            "..."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        listView = findViewById(R.id.listView);

        // Use simple built-in layout
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                subjects
        );

        listView.setAdapter(adapter);

        // Handle click
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selected = subjects[position];

                // Show Toast
                Toast.makeText(MainActivity3.this, "Bạn chọn: " + selected, Toast.LENGTH_SHORT).show();

                // Open next activity and send data
                Intent intent = new Intent(MainActivity3.this, Item3Activity.class);
                intent.putExtra("subject_name", selected);
                startActivity(intent);
            }
        });
    }
}
