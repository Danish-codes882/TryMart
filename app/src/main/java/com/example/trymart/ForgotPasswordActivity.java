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
 * Forgot Password Activity
 * Accepts user's email address and initiates simulated password recovery.
 */
public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText etEmail;
    private MaterialButton btnSendRecovery;
    private TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        etEmail = findViewById(R.id.etForgotEmail);
        btnSendRecovery = findViewById(R.id.btnSendRecovery);
        tvBackToLogin = findViewById(R.id.tvBackToLoginFromForgot);

        // Send Recovery Code Action
        btnSendRecovery.setOnClickListener(v -> sendRecoveryCode());

        // Back to Login Link Action
        tvBackToLogin.setOnClickListener(v -> finish());
    }

    private void sendRecoveryCode() {
        String email = etEmail.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            etEmail.setError(getString(R.string.err_empty_field));
            etEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError(getString(R.string.err_invalid_email));
            etEmail.requestFocus();
            return;
        }

        // Recovery Email Simulated
        Toast.makeText(this, getString(R.string.msg_recovery_sent), Toast.LENGTH_SHORT).show();

        // Navigate to ResetPasswordActivity
        Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
        intent.putExtra("RECOVERY_EMAIL", email);
        startActivity(intent);
        finish();
    }
}