package com.example.foodapp.Activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;

import com.example.foodapp.databinding.ActivityIntroBinding;

public class IntroActivity extends BaseActivity {
    private static final String TAG = "IntroActivity";
    private ActivityIntroBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Inflating binding");
        binding = ActivityIntroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        Log.d(TAG, "onCreate: Content view set");

        setVariable();
        
        try {
            getWindow().setStatusBarColor(Color.parseColor("#FFE4B5"));
        } catch (Exception e) {
            Log.e(TAG, "Error setting status bar color", e);
        }
    }

    private void setVariable() {
        binding.loginbtn.setOnClickListener(v -> {
            startActivity(new Intent(IntroActivity.this, LoginActivity.class));
        });
        binding.Signupbtn.setOnClickListener(v -> {
            startActivity(new Intent(IntroActivity.this, SingupActivity.class));
        });
    }
}
