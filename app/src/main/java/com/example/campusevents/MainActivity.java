package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Keys for the extras. Using constants avoids typos on the receiving side.
    public static final String EXTRA_NAME = "com.example.campusevents.NAME";
    public static final String EXTRA_AGE = "com.example.campusevents.AGE";

    private EditText etName;
    private EditText etAge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);

        Button btnOpenSecond = findViewById(R.id.btnOpenSecond);

        // 1) EXPLICIT INTENT + data: open SecondActivity and pass name and age
        btnOpenSecond.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String ageText = etAge.getText().toString().trim();

            if (name.isEmpty() || ageText.isEmpty()) {
                Toast.makeText(this, "Please enter a name and an age", Toast.LENGTH_SHORT).show();
                return;
            }

            int age = Integer.parseInt(ageText);

            Intent intent = new Intent(MainActivity.this, EventDetailsActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_AGE, age);
            startActivity(intent);
        });

//        Button btnWebsite = findViewById(R.id.btnWebsite);
//        Button btnDial = findViewById(R.id.btnDial);
//        Button btnShare = findViewById(R.id.btnShare);
//
//        // 2) IMPLICIT INTENT: open a web page in any browser
//        btnWebsite.setOnClickListener(v -> {
//            Intent web = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.android.com"));
//            startSafely(web);
//        });
//
//        // 3) IMPLICIT INTENT: open the dialer with a number filled in
//        btnDial.setOnClickListener(v -> {
//            Intent dial = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:5551234"));
//            startSafely(dial);
//        });
//
//        // 4) IMPLICIT INTENT: share text with any app that can receive it
//        btnShare.setOnClickListener(v -> {
//            Intent send = new Intent(Intent.ACTION_SEND);
//            send.setType("text/plain");
//            send.putExtra(Intent.EXTRA_TEXT, "Hello from my Intent demo app!");
//            startSafely(Intent.createChooser(send, "Share via"));
//        });


    }

    // Starts an Intent, and shows a message if no app can handle it.
    private void startSafely(Intent intent) {
        try {
            Toast.makeText(this, "No app found to handle this action", Toast.LENGTH_SHORT).show();
//            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No app found to handle this action", Toast.LENGTH_SHORT).show();
        }
    }
}