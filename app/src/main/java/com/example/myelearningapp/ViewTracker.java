package com.example.myelearningapp; // <--- แก้เป็น package ของคุณ

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class ViewTracker {

    private static final String PREFS_NAME = "ViewTrackerPrefs";
    private static final String VIEWED_COMPONENTS_KEY = "viewedComponents";

    private SharedPreferences sharedPreferences;

    public ViewTracker(Context context) {
        // สร้างหรือเปิดไฟล์ SharedPreferences ที่ชื่อว่า "ViewTrackerPrefs"
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    /**
     * บันทึกว่าผู้ใช้ได้ดูอุปกรณ์ชิ้นนี้แล้ว โดยใช้ Set เพื่อไม่ให้มีข้อมูลซ้ำ
     * @param componentName ชื่อของอุปกรณ์ที่ดู
     */
    public void setComponentViewed(String componentName) {
        // 1. ดึงข้อมูล Set ของเก่าที่เคยบันทึกไว้ออกมา
        Set<String> viewedComponents = getViewedComponents();
        // 2. เพิ่มชื่ออุปกรณ์ใหม่เข้าไปใน Set
        viewedComponents.add(componentName);

        // 3. เริ่มโหมดแก้ไข SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();
        // 4. ใส่ Set ที่อัปเดตแล้วกลับเข้าไป
        editor.putStringSet(VIEWED_COMPONENTS_KEY, viewedComponents);
        // 5. บันทึกการเปลี่ยนแปลง
        editor.apply();
    }

    /**
     * ดึงรายชื่ออุปกรณ์ทั้งหมดที่เคยดูแล้วจาก SharedPreferences
     * @return Set ของชื่ออุปกรณ์ที่เคยดู
     */
    public Set<String> getViewedComponents() {
        // ดึงข้อมูล Set จาก key "viewedComponents"
        // ถ้าไม่เคยมีข้อมูลนี้อยู่เลย ให้คืนค่าเป็น HashSet ว่างๆ เพื่อป้องกัน NullPointerException
        return new HashSet<>(sharedPreferences.getStringSet(VIEWED_COMPONENTS_KEY, new HashSet<>()));
    }

    /**
     * ตรวจสอบว่าผู้ใช้ดูอุปกรณ์ครบทุกชิ้นแล้วหรือยัง
     * @param totalComponents จำนวนอุปกรณ์ทั้งหมดที่มีในแอป
     * @return true ถ้าจำนวนที่ดูแล้ว >= จำนวนทั้งหมด, false ถ้ายัง
     */
    public boolean hasViewedAll(int totalComponents) {
        return getViewedComponents().size() >= totalComponents;
    }

    /**
     * (เผื่อไว้ในอนาคต) เมธอดสำหรับล้างข้อมูลการดูทั้งหมด (เช่น เริ่มเรียนใหม่)
     */
    public void resetViewedComponents() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(VIEWED_COMPONENTS_KEY);
        editor.apply();
    }
}