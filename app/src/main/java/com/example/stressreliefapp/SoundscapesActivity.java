package com.example.stressreliefapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SoundscapesActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayerRain, mediaPlayerOcean, mediaPlayerForest, mediaPlayerBells;
    private Button rainSoundButton, oceanSoundButton, forestSoundButton, bellsSoundButton, mixSoundsButton;
    private SeekBar volumeSeekBar;
    private ImageView backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soundscapes); // Use your actual layout name here

        // Initialize buttons and SeekBar
        rainSoundButton = findViewById(R.id.rainSoundButton);
        oceanSoundButton = findViewById(R.id.oceanSoundButton);
        forestSoundButton = findViewById(R.id.forestSoundButton);
        bellsSoundButton = findViewById(R.id.bellsSoundButton);
        mixSoundsButton = findViewById(R.id.mixSoundsButton);
        volumeSeekBar = findViewById(R.id.volumeSeekBar);
        backButton = findViewById(R.id.backButton);

        // Initialize MediaPlayer for each sound (replace with actual sound files)
        mediaPlayerRain = MediaPlayer.create(this, R.raw.forest);  // Example sound file for rain
        mediaPlayerOcean = MediaPlayer.create(this, R.raw.ocean); // Example sound file for ocean waves
        mediaPlayerForest = MediaPlayer.create(this, R.raw.rain); // Example sound file for forest sounds
        mediaPlayerBells = MediaPlayer.create(this, R.raw.bellmusic); // Example sound file for bells

        // Set up listeners for each button
        rainSoundButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSound(mediaPlayerRain, "Rain Sound");
            }
        });

        oceanSoundButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSound(mediaPlayerOcean, "Ocean Waves");
            }
        });

        forestSoundButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSound(mediaPlayerForest, "Forest Sound");
            }
        });

        bellsSoundButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playSound(mediaPlayerBells, "Buddhism Chants");
            }
        });

        // Set up Mix Sounds button (optional functionality for mixing sounds)
        mixSoundsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Example logic for mixing sounds (play all sounds together)
                playSound(mediaPlayerRain, "Mixing Sounds: Rain, Ocean, Forest, Bells");
                playSound(mediaPlayerOcean, "");
                playSound(mediaPlayerForest, "");
                playSound(mediaPlayerBells, "");
            }
        });

        // Set up volume control using SeekBar
        volumeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                setVolume(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Set up the back button to navigate to the home screen
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to the main activity (Home)
                Intent intent = new Intent(SoundscapesActivity.this, MainActivity.class); // Adjust MainActivity as needed
                startActivity(intent);
                finish();  // Optional: To prevent coming back to this activity when pressing back
            }
        });
    }

    // Method to play a sound and show a Toast message
    private void playSound(MediaPlayer mediaPlayer, String soundName) {
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.stop();
            mediaPlayer.prepareAsync(); // To re-prepare the player after stop
        }
        mediaPlayer.start();
        Toast.makeText(SoundscapesActivity.this, "Playing: " + soundName, Toast.LENGTH_SHORT).show();
    }

    // Method to set the volume based on SeekBar progress
    private void setVolume(int progress) {
        float volume = progress / 100f;  // Convert 0-100 to 0.0-1.0
        mediaPlayerRain.setVolume(volume, volume);
        mediaPlayerOcean.setVolume(volume, volume);
        mediaPlayerForest.setVolume(volume, volume);
        mediaPlayerBells.setVolume(volume, volume);
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Release the MediaPlayer when the activity stops
        if (mediaPlayerRain != null) mediaPlayerRain.release();
        if (mediaPlayerOcean != null) mediaPlayerOcean.release();
        if (mediaPlayerForest != null) mediaPlayerForest.release();
        if (mediaPlayerBells != null) mediaPlayerBells.release();
    }
}
