package com.example.luxevistaresortapp20;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Get reference to the logo ImageView
        ImageView logoImageView = findViewById(R.id.logoImageView);

        // Create a vertical translate animation (logo will move from top to bottom)
        TranslateAnimation animation = new TranslateAnimation(
                0, 0,      // No movement horizontally
                -1000, 0); // Move the logo from above the screen (start position) to its normal position (end position)
        animation.setDuration(2000); // Duration of the animation in milliseconds
        animation.setFillAfter(true); // Keeps the logo in the final position after animation ends

        // Apply the animation to the logo
        logoImageView.startAnimation(animation);

        // After animation ends, navigate to the next screen (MainActivity)
        animation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {}

            @Override
            public void onAnimationEnd(Animation animation) {
                // Start the main activity after splash screen
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Close splash activity
            }

            @Override
            public void onAnimationRepeat(Animation animation) {}
        });
    }
}
