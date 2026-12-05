package com.example.trymart;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Splash Screen Activity
 * Displays App Logo and Name, then navigates to LoginActivity after a delay.
 */
public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY_MS = 2000; // 2 Seconds delay

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Delayed Handler for navigation
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Explicit Intent to navigate from Splash to Login
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Close Splash Activity so user cannot return to it via Back button
        }, SPLASH_DELAY_MS);
    }
}