package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {


    EditText inpa,inpb,inpc;
    TextView outd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
         inpa = findViewById(R.id.inpa);
         inpb = findViewById(R.id.inpb);
         inpc = findViewById(R.id.inpc);
         outd = findViewById(R.id.outd);

    }

    public void tinhtb(View view){
        double a = Double.parseDouble(inpa.getText().toString())*2.0;
        double b = Double.parseDouble(inpb.getText().toString())*3.0;
        double c = Double.parseDouble(inpc.getText().toString())*5.0;

        double tbc= (a+b+c) /9;
        outd.setText("Trung binh:" + tbc);




    }

}