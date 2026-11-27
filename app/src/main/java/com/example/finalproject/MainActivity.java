package com.example.finalproject;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    String correctUsername = "amir";
    String correctPassword = "1234";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);
        Button login = findViewById(R.id.login);

        login.setOnClickListener(v -> {

            String user = username.getText().toString();
            String pass = password.getText().toString();

            if (user.equals(correctUsername) && pass.equals(correctPassword)) {

                Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
                intent.putExtra("user", user);
                startActivity(intent);

            } else {

                Toast.makeText(MainActivity.this,
                        "Wrong username or password",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}