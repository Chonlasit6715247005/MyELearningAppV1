package com.example.myelearningapp; // <--- แก้เป็น package ของคุณ

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class QuizActivity extends AppCompatActivity {

    // --- Views ---
    private TextView tvQuestionCounter, tvQuestion;
    private RadioGroup radioGroupOptions;
    private RadioButton rbOption1, rbOption2, rbOption3, rbOption4;
    private Button btnNextQuestion;
    private Toolbar toolbar;

    // --- Quiz Logic Variables ---
    private List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private boolean answered = false; // สถานะว่าข้อปัจจุบันตอบไปแล้วหรือยัง

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // 1. เชื่อม View ทั้งหมด
        initViews();

        // 2. รับประเภทของ Quiz และโหลดคำถาม
        loadQuestions();

        // 3. แสดงคำถามข้อแรก
        showNextQuestion();

        // 4. ตั้งค่า Listener ให้กับปุ่ม "Next"
        btnNextQuestion.setOnClickListener(v -> {
            if (!answered) {
                // ถ้ายังไม่ได้ตอบ ให้ตรวจคำตอบ
                if (radioGroupOptions.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
                } else {
                    checkAnswer();
                }
            } else {
                // ถ้าตอบแล้ว ให้ไปข้อถัดไป
                showNextQuestion();
            }
        });
    }

    private void initViews() {
        toolbar = findViewById(R.id.toolbar_quiz);
        tvQuestionCounter = findViewById(R.id.tv_question_counter);
        tvQuestion = findViewById(R.id.tv_question);
        radioGroupOptions = findViewById(R.id.radio_group_options);
        rbOption1 = findViewById(R.id.radio_option1);
        rbOption2 = findViewById(R.id.radio_option2);
        rbOption3 = findViewById(R.id.radio_option3);
        rbOption4 = findViewById(R.id.radio_option4);
        btnNextQuestion = findViewById(R.id.btn_next_question);
    }

    private void loadQuestions() {
        String quizType = getIntent().getStringExtra("QUIZ_TYPE");
        toolbar.setTitle(quizType); // ตั้งชื่อ Toolbar ตามประเภท Quiz

        if (quizType != null && quizType.equals("Post-test")) {
            questionList = DataSource.getPostTestQuestions();
        } else {
            questionList = DataSource.getPreTestQuestions();
        }

        // สุ่มลำดับของคำถามเพื่อให้ทำแต่ละครั้งไม่เหมือนเดิม
        Collections.shuffle(questionList);
    }

    private void showNextQuestion() {
        if (currentQuestionIndex < questionList.size()) {
            // ถ้ายังมีคำถามเหลือ
            resetOptionsUI(); // รีเซ็ตสีก่อนแสดงคำถามใหม่
            Question currentQuestion = questionList.get(currentQuestionIndex);

            // ตั้งค่าข้อความคำถามและตัวนับ
            tvQuestion.setText(currentQuestion.getQuestionText());
            tvQuestionCounter.setText(String.format(Locale.US, "Question %d/%d", (currentQuestionIndex + 1), questionList.size()));

            // ตั้งค่าตัวเลือก
            rbOption1.setText(currentQuestion.getOptions().get(0));
            rbOption2.setText(currentQuestion.getOptions().get(1));
            rbOption3.setText(currentQuestion.getOptions().get(2));
            rbOption4.setText(currentQuestion.getOptions().get(3));

            answered = false;
            btnNextQuestion.setText("Confirm"); // เปลี่ยนปุ่มเป็น "Confirm"
        } else {
            // ถ้าทำครบทุกข้อแล้ว
            finishQuiz();
        }
    }

    private void resetOptionsUI() {
        radioGroupOptions.clearCheck();

        // ทำให้ปุ่มกดได้อีกครั้ง
        for (int i = 0; i < radioGroupOptions.getChildCount(); i++) {
            radioGroupOptions.getChildAt(i).setEnabled(true);
        }

        // เปลี่ยนพื้นหลังกลับเป็นปกติ
        rbOption1.setBackgroundResource(R.drawable.radio_button_selector);
        rbOption2.setBackgroundResource(R.drawable.radio_button_selector);
        rbOption3.setBackgroundResource(R.drawable.radio_button_selector);
        rbOption4.setBackgroundResource(R.drawable.radio_button_selector);
    }

    private void checkAnswer() {
        answered = true;

        // ทำให้ปุ่มกดไม่ได้อีก
        for (int i = 0; i < radioGroupOptions.getChildCount(); i++) {
            radioGroupOptions.getChildAt(i).setEnabled(false);
        }

        RadioButton selectedRadioButton = findViewById(radioGroupOptions.getCheckedRadioButtonId());
        int selectedAnswerIndex = radioGroupOptions.indexOfChild(selectedRadioButton);

        Question currentQuestion = questionList.get(currentQuestionIndex);

        if (selectedAnswerIndex == currentQuestion.getCorrectAnswerIndex()) {
            // ถ้าตอบถูก
            score++;
            selectedRadioButton.setBackgroundColor(Color.GREEN);
        } else {
            // ถ้าตอบผิด
            selectedRadioButton.setBackgroundColor(Color.RED);
            // ให้แสดงคำตอบที่ถูกด้วย
            RadioButton correctRadioButton = (RadioButton) radioGroupOptions.getChildAt(currentQuestion.getCorrectAnswerIndex());
            correctRadioButton.setBackgroundColor(Color.GREEN);
        }

        currentQuestionIndex++;
        btnNextQuestion.setText("Next"); // เปลี่ยนปุ่มเป็น "Next"
    }


    private void finishQuiz() {
        // สร้าง Intent เพื่อเปิด ResultActivity
        Intent resultIntent = new Intent(QuizActivity.this, ResultActivity.class);

        // แนบข้อมูลที่จำเป็นไปด้วย
        resultIntent.putExtra("USER_SCORE", score);
        resultIntent.putExtra("TOTAL_QUESTIONS", questionList.size());

        // ส่งประเภทของ Quiz ไปด้วย (เราดึงมาจาก Toolbar ได้เลย)
        resultIntent.putExtra("QUIZ_TYPE", toolbar.getTitle().toString());

        // เริ่ม Activity ใหม่
        startActivity(resultIntent);

        // ปิดหน้า QuizActivity เพื่อไม่ให้ผู้ใช้กด back กลับมาได้
        finish();
    }
}