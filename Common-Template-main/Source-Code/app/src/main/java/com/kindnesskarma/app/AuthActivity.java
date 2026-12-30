package com.kindnesskarma.app;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.kindnesskarma.app.data.KarmaManager;

public class AuthActivity extends AppCompatActivity {

    private boolean isSignUpMode = false;
    private TextView tvHeader;
    private TextView tvSub;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private MaterialButton btnEmailAuth;
    private MaterialButton btnToggleMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        tvHeader = findViewById(R.id.tv_auth_header);
        tvSub = findViewById(R.id.tv_auth_sub);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        btnEmailAuth = findViewById(R.id.btn_email_auth);
        btnToggleMode = findViewById(R.id.btn_toggle_mode);

        btnToggleMode.setOnClickListener(v -> {
            isSignUpMode = !isSignUpMode;
            tvHeader.setText(isSignUpMode ? "Create Account" : "Welcome Back");
            tvSub.setText(isSignUpMode
                    ? "Join KindnessKarma and start earning karma"
                    : "Sign in to track your kindness & karma");
            btnEmailAuth.setText(isSignUpMode ? "Sign Up with Email" : "Sign In with Email");
            btnToggleMode.setText(isSignUpMode
                    ? "Already have an account? Sign In"
                    : "Don't have an account? Create one");
        });

        btnEmailAuth.setOnClickListener(v -> handleEmailAuth());
        findViewById(R.id.btn_google_auth).setOnClickListener(v -> handleGoogleAuth());
        findViewById(R.id.btn_phone_auth).setOnClickListener(v -> showPhoneOtpDialog());
    }

    private void handleEmailAuth() {
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString() : "";

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email address");
            return;
        }
        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            return;
        }
        completeAuth(email);
    }

    private void handleGoogleAuth() {
        new AlertDialog.Builder(this)
                .setTitle("Google Sign-In")
                .setMessage("Continue as KindnessKarma Google User?")
                .setPositiveButton("Continue", (d, w) -> completeAuth("google.user@gmail.com"))
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showPhoneOtpDialog() {
        EditText etPhone = new EditText(this);
        etPhone.setHint("+1 555 010 9988");
        etPhone.setInputType(InputType.TYPE_CLASS_PHONE);
        etPhone.setPadding(48, 32, 48, 16);

        new AlertDialog.Builder(this)
                .setTitle("Phone Authentication")
                .setMessage("Enter your phone number to receive a verification code.")
                .setView(etPhone)
                .setPositiveButton("Send OTP", (d, w) -> {
                    String phone = etPhone.getText().toString().trim();
                    if (phone.length() < 7) {
                        Toast.makeText(this, "Enter a valid phone number", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    showVerifyOtpDialog(phone);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showVerifyOtpDialog(String phone) {
        EditText etOtp = new EditText(this);
        etOtp.setHint("6-digit OTP (e.g. 123456)");
        etOtp.setInputType(InputType.TYPE_CLASS_NUMBER);
        etOtp.setPadding(48, 32, 48, 16);

        new AlertDialog.Builder(this)
                .setTitle("Verify Code")
                .setMessage("Enter the 6-digit code sent to " + phone)
                .setView(etOtp)
                .setPositiveButton("Verify", (d, w) -> {
                    String code = etOtp.getText().toString().trim();
                    if (code.length() < 4) {
                        Toast.makeText(this, "Invalid OTP code", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    completeAuth(phone);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void completeAuth(String identity) {
        KarmaManager.getInstance(this).setLoggedIn(true, identity);
        Toast.makeText(this, "Signed in as " + identity, Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
