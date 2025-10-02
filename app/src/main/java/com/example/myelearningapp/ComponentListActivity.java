package com.example.myelearningapp; // <--- แก้เป็น package ของคุณ

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ComponentListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ComponentAdapter adapter;
    private List<Component> allComponents;
    private List<Component> filteredComponents;
    private String categoryName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_component_list);

        // 1. ตั้งค่า Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar_component_list);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // 2. รับชื่อหมวดหมู่ที่ส่งมาจาก MainActivity
        categoryName = getIntent().getStringExtra("CATEGORY_NAME");
        getSupportActionBar().setTitle(categoryName);

        // 3. เตรียมข้อมูล
        allComponents = DataSource.getAllComponents();
        filteredComponents = new ArrayList<>();

        // 4. กรองข้อมูลเฉพาะหมวดหมู่ที่เลือก
        for (Component component : allComponents) {
            if (component.getCategory().equals(categoryName)) {
                filteredComponents.add(component);
            }
        }

        // 5. ตั้งค่า RecyclerView
        recyclerView = findViewById(R.id.recycler_view_components);
        // สร้าง Adapter และแสดงผลครั้งแรก
        adapter = new ComponentAdapter(this, filteredComponents);
        recyclerView.setAdapter(adapter);
    }

    /**
     * เมธอด onResume() จะถูกเรียกทุกครั้งที่หน้านี้กลับมาแสดงผล
     * (เช่น เมื่อผู้ใช้กด Back จากหน้า ComponentDetailActivity)
     */
    @Override
    protected void onResume() {
        super.onResume();
        // เราต้องสร้าง Adapter ใหม่เพื่อบังคับให้มันโหลดข้อมูลจาก SharedPreferences อีกครั้ง
        // เพื่ออัปเดตสถานะการดู (ติ๊กถูก) ให้เป็นล่าสุด
        if (adapter != null) {
            adapter = new ComponentAdapter(this, filteredComponents);
            recyclerView.setAdapter(adapter);
        }
    }
}