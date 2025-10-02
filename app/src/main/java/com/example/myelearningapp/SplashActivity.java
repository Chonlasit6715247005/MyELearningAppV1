package com.example.myelearningapp;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2000; // 2000 มิลลิวินาที = 2 วินาที

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // ใช้ Handler เพื่อหน่วงเวลา
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // สร้าง Intent เพื่อไปยัง MainActivity
            Intent mainIntent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(mainIntent);

            // ปิด SplashActivity เพื่อไม่ให้ผู้ใช้กด back กลับมาได้
            finish();
        }, SPLASH_DELAY);
    }
}