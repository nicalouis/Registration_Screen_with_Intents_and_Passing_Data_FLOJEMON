package com.example.lifecycle_counter_flojemon;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {
    public static final String EXTRA_NAME = "com.example.lifecycle_counter_and_event_registration_screen_flojemon.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.example.lifecycle_counter_and_event_registration_screen_flojemon.EXTRA_EMAIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_linear);

        EditText nameInput = findViewById(R.id.nameInput);
        EditText emailInput = findViewById(R.id.emailInput);
        TextView statusText = findViewById(R.id.statusText);
        Button registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            if (name.isEmpty()) {
                statusText.setText("Enter your full name first.");
                return;
            }
            if (email.isEmpty()) {
                statusText.setText("Enter your student email first.");
                return;
            }
            Intent intent = new Intent(MainActivity2.this,
                    RegistrationDetailsActivity.class);
            // intent.putExtra(EXTRA_NAME, name);
            // intent.putExtra(EXTRA_EMAIL, email);
            startActivity(intent);
        });
    }
}