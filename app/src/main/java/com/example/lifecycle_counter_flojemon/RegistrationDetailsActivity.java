package com.example.lifecycle_counter_flojemon;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegistrationDetailsActivity extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_details);

        TextView detailsNameText = findViewById(R.id.detailsNameText);
        TextView detailsEmailText = findViewById(R.id.detailsEmailText);
        Button shareButton = findViewById(R.id.shareButton);

        String name = getIntent().getStringExtra(MainActivity2.EXTRA_NAME);
        String email = getIntent().getStringExtra(MainActivity2.EXTRA_EMAIL);

        if (name == null) {
            name = "Name not provided";
        }
        if (email == null) {
            email = "Email not provided";
        }

        detailsNameText.setText("Registered: " + name);
        detailsEmailText.setText(email);

        String shareName = name;
        shareButton.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Registered: " + shareName);
            try {
                startActivity(Intent.createChooser(shareIntent, "Share registration"));
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "No app available to share.",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}