package com.example.trymart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

/**
 * Profile Screen Activity
 * Displays user account details and provides a Logout function.
 */
public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileEmail;
    private MaterialButton btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        btnLogout = findViewById(R.id.btnLogout);

        // Receive email from Intent
        String email = getIntent().getStringExtra("USER_EMAIL");
        if (email != null && !email.isEmpty()) {
            tvProfileEmail.setText(email);
        }

        // Logout Action
        btnLogout.setOnClickListener(v -> performLogout());
    }

    private void performLogout() {
        Toast.makeText(this, getString(R.string.msg_logout_success), Toast.LENGTH_SHORT).show();

        // Navigate back to LoginActivity and clear activity backstack
        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}