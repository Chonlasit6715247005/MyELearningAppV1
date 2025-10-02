package com.example.myelearningapp; // <--- แก้เป็น package ของคุณ

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import com.github.chrisbanes.photoview.PhotoView; // <-- import ที่จำเป็น
import com.google.android.material.appbar.CollapsingToolbarLayout;

import java.util.List;
import java.util.Objects;

public class ComponentDetailActivity extends AppCompatActivity {

    // --- แก้ไขประเภทของตัวแปรจาก ImageView เป็น PhotoView ---
    private PhotoView ivSymbol, ivCircuit;
    // ----------------------------------------------------

    private TextView tvDescription, tvParameters;
    private CollapsingToolbarLayout collapsingToolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_component_detail);

        // --- 1. เชื่อม View ---
        Toolbar toolbar = findViewById(R.id.toolbar_detail);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        // การเชื่อม View ID ยังคงเหมือนเดิม
        collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        ivSymbol = findViewById(R.id.iv_component_symbol);
        ivCircuit = findViewById(R.id.iv_example_circuit);
        tvDescription = findViewById(R.id.tv_description);
        tvParameters = findViewById(R.id.tv_parameters);


        // --- 2. รับชื่ออุปกรณ์ที่ส่งมา ---
        String componentName = getIntent().getStringExtra("COMPONENT_NAME");
        if (componentName == null) {
            Toast.makeText(this, "Error: Component not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // --- 3. ค้นหาข้อมูลอุปกรณ์จากชื่อ ---
        Component component = findComponentByName(componentName);

        // --- 4. นำข้อมูลไปแสดงผล และ บันทึกการเข้าชม ---
        if (component != null) {
            populateUI(component);

            // บันทึกว่าผู้ใช้ได้ดูอุปกรณ์ชิ้นนี้แล้ว
            ViewTracker viewTracker = new ViewTracker(this);
            viewTracker.setComponentViewed(component.getName());

        } else {
            Toast.makeText(this, "Error: Could not load component data", Toast.LENGTH_SHORT).show();
        }
    }

    private Component findComponentByName(String name) {
        List<Component> allComponents = DataSource.getAllComponents();
        for (Component c : allComponents) {
            if (c.getName().equals(name)) {
                return c;
            }
        }
        return null;
    }

    private void populateUI(Component component) {
        collapsingToolbar.setTitle(component.getName());
        tvDescription.setText(component.getLongDescription());
        tvParameters.setText(component.getParameters());

        // เมธอด setImageResource() ยังคงทำงานได้กับ PhotoView
        if (component.getSymbolImageResId() != 0) {
            ivSymbol.setImageResource(component.getSymbolImageResId());
        }
        if (component.getCircuitImageResId() != 0) {
            ivCircuit.setImageResource(component.getCircuitImageResId());
        }
    }
}