package com.example.trymart;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

/**
 * Login Screen Activity
 * Handles user authentication with input validation and navigation to Dashboard, Register, or Forgot Password screens.
 */
public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private MaterialButton btnLogin;
    private TextView tvForgotPassword, tvGoToRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize UI Views
        etEmail = findViewById(R.id.etLoginEmail);
        etPassword = findViewById(R.id.etLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvGoToRegister = findViewById(R.id.tvGoToRegister);

        // Login Button Click Handler
        btnLogin.setOnClickListener(v -> performLogin());

        // Navigate to Register Activity
        tvGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        // Navigate to Forgot Password Activity
        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Validates input fields and performs simulated login logic.
     */
    private void performLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Input Validation
        if (TextUtils.isEmpty(email)) {
            etEmail.setError(getString(R.string.err_empty_field));
            etEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError(getString(R.string.err_empty_field));
            etPassword.requestFocus();
            return;
        }

        // Simulated Local Auth Success
        Toast.makeText(this, getString(R.string.msg_login_success), Toast.LENGTH_SHORT).show();

        // Explicit Intent to Navigate to Dashboard Activity
        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
        intent.putExtra("USER_EMAIL", email);
        startActivity(intent);
        finish(); // Finish LoginActivity
    }
}