package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity4 extends AppCompatActivity {

    RecyclerView recyclerView;
    List<SchoolActivity> activityList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);

        recyclerView = findViewById(R.id.recyclerView4);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Dữ liệu mẫu
        activityList = new ArrayList<>();
        activityList.add(new SchoolActivity("Tiêu đề hoạt động 1", "08:00 20/10/2025"));
        activityList.add(new SchoolActivity("Tiêu đề hoạt động 2", "14:00 21/10/2025"));
        activityList.add(new SchoolActivity("Tiêu đề hoạt động 3", "09:30 22/10/2025"));

        SchoolActivityAdapter adapter = new SchoolActivityAdapter(activityList, this::onItemClick);
        recyclerView.setAdapter(adapter);
    }

    private void onItemClick(SchoolActivity item) {
        Toast.makeText(this, "Bạn chọn: " + item.getTitle(), Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, Item4Activity.class);
        intent.putExtra("title", item.getTitle());
        intent.putExtra("time", item.getTime());
        startActivity(intent);
    }
}
