package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void chuyenmanhinh2(View v){
        Intent thuchuyenmanghinh2  = new Intent(MainActivity.this, MainActivity2.class);
        startActivity(thuchuyenmanghinh2);

    }
    public void chuyenmanhinh3(View v){
        Intent thuchuyenmanghinh3  = new Intent(MainActivity.this, MainActivity3.class);
        startActivity(thuchuyenmanghinh3);

    }

    public void chuyenmanhinh4(View v){
        Intent thuchuyenmanghinh4  = new Intent(MainActivity.this, MainActivity4.class);
        startActivity(thuchuyenmanghinh4);

    }

}