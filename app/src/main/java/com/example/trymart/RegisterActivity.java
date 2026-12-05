package com.example.trymart;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

/**
 * Register Screen Activity
 * Validates user input (Name, Email, Password, Confirm Password) and registers a new account locally.
 */
public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword, etConfirmPassword;
    private MaterialButton btnRegister;
    private TextView tvGoToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize UI Views
        etName = findViewById(R.id.etRegName);
        etEmail = findViewById(R.id.etRegEmail);
        etPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etRegConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvGoToLogin = findViewById(R.id.tvGoToLogin);

        // Register Button Listener
        btnRegister.setOnClickListener(v -> performRegistration());

        // Back to Login Listener
        tvGoToLogin.setOnClickListener(v -> finish());
    }

    /**
     * Validates input fields and registers account.
     */
    private void performRegistration() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // 1. Check Empty Name
        if (TextUtils.isEmpty(name)) {
            etName.setError(getString(R.string.err_empty_field));
            etName.requestFocus();
            return;
        }

        // 2. Check Empty & Valid Email Format
        if (TextUtils.isEmpty(email)) {
            etEmail.setError(getString(R.string.err_empty_field));
            etEmail.requestFocus();
            return;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(getString(R.string.err_invalid_email));
            etEmail.requestFocus();
            return;
        }

        // 3. Check Password Length
        if (TextUtils.isEmpty(password)) {
            etPassword.setError(getString(R.string.err_empty_field));
            etPassword.requestFocus();
            return;
        } else if (password.length() < 6) {
            etPassword.setError(getString(R.string.err_password_short));
            etPassword.requestFocus();
            return;
        }

        // 4. Check Password Matching
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError(getString(R.string.err_password_mismatch));
            etConfirmPassword.requestFocus();
            return;
        }

        // Registration Successful
        Toast.makeText(this, getString(R.string.msg_register_success), Toast.LENGTH_SHORT).show();

        // Navigate back to LoginActivity
        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}