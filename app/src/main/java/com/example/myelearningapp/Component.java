package com.example.myelearningapp;


public class Component {
    private String name;
    private String category;
    private String shortDescription;
    private String longDescription; // <-- เพิ่ม: คำอธิบายแบบเต็ม
    private String parameters;      // <-- เพิ่ม: คุณสมบัติหลัก
    private int symbolImageResId;   // <-- เพิ่ม: ID รูปสัญลักษณ์
    private int circuitImageResId;  // <-- เพิ่ม: ID รูปวงจรตัวอย่าง

    public Component(String name, String category, String shortDescription, String longDescription, String parameters, int symbolImageResId, int circuitImageResId) {
        this.name = name;
        this.category = category;
        this.shortDescription = shortDescription;
        this.longDescription = longDescription;
        this.parameters = parameters;
        this.symbolImageResId = symbolImageResId;
        this.circuitImageResId = circuitImageResId;
    }

    // Getters
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getShortDescription() { return shortDescription; }
    public String getLongDescription() { return longDescription; }
    public String getParameters() { return parameters; }
    public int getSymbolImageResId() { return symbolImageResId; }
    public int getCircuitImageResId() { return circuitImageResId; }
}