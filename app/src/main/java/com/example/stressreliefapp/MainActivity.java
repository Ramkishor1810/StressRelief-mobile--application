package com.example.stressreliefapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button meditationButton = findViewById(R.id.meditationButton);
        Button breathingButton = findViewById(R.id.breathingButton);
        Button soundscapesButton = findViewById(R.id.soundscapesButton);
        Button relaxingGamesButton = findViewById(R.id.relaxingGamesButton);

        relaxingGamesButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RelaxingGamesActivity.class);
            startActivity(intent);
        });


        // Meditation Button updated to navigate to Yoga & Meditation Tips
        meditationButton.setOnClickListener(v -> {
            // Start the YogaMeditationTipsActivity when Meditation Button is clicked
            Intent intent = new Intent(MainActivity.this, MeditationActivity.class);
            startActivity(intent);
        });

        // Breathing Button remains unchanged
        breathingButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BreathingActivity.class);
            startActivity(intent);
        });

        // Soundscapes Button remains unchanged
        soundscapesButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SoundscapesActivity.class);
            startActivity(intent);
        });
    }
}
