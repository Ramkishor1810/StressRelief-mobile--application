package com.example.stressreliefapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

import java.util.Locale;

public class BreathingActivity extends AppCompatActivity {

    private TextView breathingGuide;
    private ImageView breathingImage, backButton;
    private TextToSpeech textToSpeech;
    private Handler handler;
    private Runnable inhaleRunnable, exhaleRunnable, repeatCycleRunnable;

    // Timing constants in milliseconds
    private static final int CYCLE_DURATION = 5200; // Total duration of the GIF (5.2 seconds)
    private static final int INHALE_DURATION = 2600; // Duration for "inhale"
    private static final int INITIAL_DELAY = 400;  // Slight delay to sync voice and animation
    private static final int EXHALE_DELAY = INHALE_DURATION + INITIAL_DELAY;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breathing);

        // Initialize views
        breathingGuide = findViewById(R.id.tv_instruction);
        breathingImage = findViewById(R.id.breathing_image);
        backButton = findViewById(R.id.backButton);

        // Load GIF using Glide
        Glide.with(this)
                .asGif()
                .load(R.drawable.breathing_animation)
                .into(breathingImage);

        // Set up the back button to navigate back to the main page
        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(BreathingActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // Finish the current activity to remove it from the back stack
        });

        // Initialize Text-to-Speech
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                textToSpeech.setLanguage(Locale.US); // Set language to US English
            }
        });

        // Create a handler for the breathing cycle
        handler = new Handler();

        // Runnable for saying "inhale"
        inhaleRunnable = () -> {
            if (textToSpeech != null) {
                textToSpeech.speak("inhale", TextToSpeech.QUEUE_FLUSH, null, null);
            }
        };

        // Runnable for saying "exhale"
        exhaleRunnable = () -> {
            if (textToSpeech != null) {
                textToSpeech.speak("exhale", TextToSpeech.QUEUE_FLUSH, null, null);
            }
        };

        // Runnable to repeat the cycle
        repeatCycleRunnable = new Runnable() {
            @Override
            public void run() {
                // Schedule "inhale" immediately after a slight delay
                handler.postDelayed(inhaleRunnable, INITIAL_DELAY);  // Ensure "inhale" plays first

                // Schedule "exhale" after the inhale duration
                handler.postDelayed(exhaleRunnable, EXHALE_DELAY);

                // Repeat the cycle after the total duration
                handler.postDelayed(this, CYCLE_DURATION + INITIAL_DELAY);
            }
        };

        // Start the first cycle
        handler.post(repeatCycleRunnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Shutdown Text-to-Speech
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }

        // Remove callbacks to avoid memory leaks
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }
}
