package com.example.campusevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EventDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_details);

        TextView tvResult = findViewById(R.id.tvResult);
        Button btnBack = findViewById(R.id.btnBack);

        // getIntent() returns the Intent that started this Activity
        Intent intent = getIntent();
        String name = intent.getStringExtra(MainActivity.EXTRA_NAME);
        int age = intent.getIntExtra(MainActivity.EXTRA_AGE, 0); // 0 = default if missing

//        tvResult.setText("Hello second screen");

        tvResult.setText("Hello, " + name + "!\nYou are " + age + " years old.");


        // finish() closes this screen and returns to MainActivity
        btnBack.setOnClickListener(v -> finish());
    }

}
