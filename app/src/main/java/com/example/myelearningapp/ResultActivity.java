package com.example.myelearningapp; // <--- แก้เป็น package ของคุณ

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    private TextView tvQuizType, tvScore;
    private Button btnFinish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // --- 1. เชื่อม Views ---
        tvQuizType = findViewById(R.id.tv_quiz_type_result);
        tvScore = findViewById(R.id.tv_score);
        btnFinish = findViewById(R.id.btn_finish);

        // --- 2. รับข้อมูลจาก Intent ---
        int score = getIntent().getIntExtra("USER_SCORE", 0);
        int totalQuestions = getIntent().getIntExtra("TOTAL_QUESTIONS", 0);
        String quizType = getIntent().getStringExtra("QUIZ_TYPE");

        // --- 3. แสดงผล ---
        tvQuizType.setText(String.format("%s Completed", quizType));
        tvScore.setText(String.format(Locale.US, "%d / %d", score, totalQuestions));

        // --- 4. ตั้งค่าปุ่ม Finish ---
        btnFinish.setOnClickListener(v -> {
            // ปิดหน้านี้แล้วกลับไปหน้าหลัก
            finish();
        });
    }

    // ป้องกันการกด back กลับไปที่หน้า Quiz
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}