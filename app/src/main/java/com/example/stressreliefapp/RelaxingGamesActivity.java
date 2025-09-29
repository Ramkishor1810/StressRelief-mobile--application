package com.example.stressreliefapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class RelaxingGamesActivity extends AppCompatActivity {

    private BubblePopView bubblePopView;
    private Button resetButton;
    private ImageView backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_relaxing_games);

        bubblePopView = new BubblePopView(this);
        resetButton = findViewById(R.id.resetButton);
        backButton = findViewById(R.id.backButton);

        // Add BubblePopView to the FrameLayout
        FrameLayout bubblePopFrame = findViewById(R.id.bubblePopFrame);
        bubblePopFrame.addView(bubblePopView);

        // Reset button functionality
        resetButton.setOnClickListener(v -> bubblePopView.resetGame());

        // Back button functionality
        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(RelaxingGamesActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
