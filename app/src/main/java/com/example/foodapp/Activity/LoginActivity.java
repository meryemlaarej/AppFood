package com.example.foodapp.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.example.foodapp.databinding.ActivityLoginBinding;

public class LoginActivity extends BaseActivity {
    private static final String TAG = "LoginActivity";
    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setVariable();
    }

    private void setVariable() {
        binding.loginbtn.setOnClickListener(v -> {
            String email = binding.userEdt.getText().toString();
            String password = binding.passEdt.getText().toString();

            if (!email.isEmpty() && !password.isEmpty()) {

                mAuth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener(LoginActivity.this, task -> {
                            if (task.isSuccessful()) {
                                Log.i(TAG, "Login successful");
                                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                            } else {
                                Log.i(TAG, "Login failed: " + task.getException());
                                Toast.makeText(LoginActivity.this,
                                        "Authentication failed",
                                        Toast.LENGTH_SHORT).show();
                            }
                        });

            } else {
                Toast.makeText(LoginActivity.this,
                        "Please fill username and password",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}