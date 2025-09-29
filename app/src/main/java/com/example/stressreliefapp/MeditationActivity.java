package com.example.stressreliefapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MeditationActivity extends AppCompatActivity {

    private TextView poseTitle;
    private ImageView poseImage;
    private TextView poseDescription;
    private Button nextButton;
    private ImageView backButton;

    private int currentPoseIndex = 0;
    private String[] poseTitles = {
            "Downward Dog", "Lotus Pose", "Tree Pose", "Child’s Pose", "Big Toe Pose"
    };
    private int[] poseImages = {
            R.drawable.downwardog, R.drawable.lotuspose, R.drawable.treepose, R.drawable.balasana, R.drawable.backtoepose
    };
    private String[] poseDescriptions = {
            "The Downward Dog is a basic yoga pose that stretches your body and strengthens your arms and legs. One of yoga's most widely recognized poses, Adho Mukha Svanasana strengthens the core and improves circulation, while providing a delicious, full-body stretch.",
            "The Lotus Pose is a seated posture in yoga that calms the mind and promotes meditation. Padmasana creates an essential foundation for meditation practice, while stretching the front of the thighs and ankles.",
            "Tree Pose helps improve balance, focus, and stability. It's great for centering your mind. A classic standing posture, Vrksasana establishes strength and balance, and helps you feel centered, steady, and grounded.",
            "Child’s Pose is a resting pose that gently stretches the back and helps relax the body. Take a break. Balasana is a restful pose that can be sequenced between more challenging asanas.",
            "Padangusthasana, also known as the Big Toe Pose, is a highly beneficial yoga asana that offers a wide range of advantages for both the body and mind. This folding pose is suitable for practitioners of all levels, making it an accessible and valuable addition to any yoga practice."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meditation);

        // Initialize views
        poseTitle = findViewById(R.id.poseTitle);
        poseImage = findViewById(R.id.poseImage);
        poseDescription = findViewById(R.id.poseDescription);
        nextButton = findViewById(R.id.nextButton);
        backButton = findViewById(R.id.backButton);

        // Display the first pose by default
        displayPose(currentPoseIndex);

        // Set up next button click listener
        nextButton.setOnClickListener(v -> {
            // Move to the next pose
            currentPoseIndex++;
            if (currentPoseIndex >= poseTitles.length) {
                currentPoseIndex = 0; // Go back to the first pose when the end is reached
            }
            displayPose(currentPoseIndex);
        });

        // Set up back button click listener
        backButton.setOnClickListener(v -> finish()); // Finish the activity and return to the main page
    }

    // Method to display a pose
    private void displayPose(int index) {
        poseTitle.setText(poseTitles[index]);
        poseImage.setImageResource(poseImages[index]);
        poseDescription.setText(poseDescriptions[index]);
    }
}
