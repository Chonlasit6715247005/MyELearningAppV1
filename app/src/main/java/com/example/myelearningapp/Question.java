package com.example.myelearningapp; // <--- แก้เป็น package ของคุณ

import java.util.List;

public class Question {
    private String questionText;
    private List<String> options; // รายการตัวเลือก (เช่น 4 ตัวเลือก)
    private int correctAnswerIndex; // ตำแหน่งของคำตอบที่ถูกต้องใน List (0, 1, 2, or 3)

    public Question(String questionText, List<String> options, int correctAnswerIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    // Getters
    public String getQuestionText() {
        return questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }
}