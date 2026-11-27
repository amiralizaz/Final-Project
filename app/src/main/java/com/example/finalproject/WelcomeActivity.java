package com.example.finalproject;

import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        String user = getIntent().getStringExtra("user");

        TextView welcomeText = findViewById(R.id.welcomeText);

        welcomeText.setText("Welcome " + user);

        Toast.makeText(this, "Username: " + user, Toast.LENGTH_SHORT).show();
    }
}
