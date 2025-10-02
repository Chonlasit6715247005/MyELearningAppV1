package com.example.myelearningapp; // <--- แก้เป็น package ของคุณ

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    // --- Views ---
    private RecyclerView recyclerView;
    private EditText searchEditText;
    private MaterialButton btnPreTest, btnPostTest;

    // --- Adapters ---
    private CategoryAdapter categoryAdapter;
    private ComponentAdapter searchResultAdapter;

    // --- Data Lists ---
    private List<Category> categoryList;
    private List<Component> allComponentsList;
    private ArrayList<Component> filteredList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ทำการตั้งค่าทุกอย่างตามลำดับ
        loadData();
        initViews();
        setupCategoryRecyclerView();
        setupSearch();
        setupButtonListeners();
    }

    /**
     * เมธอด onResume() จะถูกเรียกทุกครั้งที่หน้าจอนี้กลับมาแสดงผล
     * เหมาะสำหรับอัปเดต UI ที่อาจมีการเปลี่ยนแปลงจากหน้าอื่น
     */
    @Override
    protected void onResume() {
        super.onResume();
        // ตรวจสอบสถานะของปุ่ม Post-test ทุกครั้งที่ผู้ใช้กลับมาที่หน้านี้
        checkPostTestStatus();
    }

    /**
     * โหลดข้อมูลที่จำเป็นทั้งหมดจาก DataSource มาเตรียมไว้
     */
    private void loadData() {
        // โหลดรายการอุปกรณ์ทั้งหมดสำหรับใช้ในการค้นหาและนับจำนวน
        allComponentsList = DataSource.getAllComponents();

        // สร้างรายการหมวดหมู่สำหรับแสดงผล
        allComponentsList = DataSource.getAllComponents();
        categoryList = new ArrayList<>();
        categoryList.add(new Category("Transistors", R.drawable.ic_transistor));
        categoryList.add(new Category("Diodes", R.drawable.ic_diode));
        categoryList.add(new Category("Resistors", R.drawable.ic_resistor));
        categoryList.add(new Category("Capacitors", R.drawable.ic_capacitor));
        categoryList.add(new Category("Inductors", R.drawable.ic_inductor));
        categoryList.add(new Category("ICs", R.drawable.ic_integrated_circuit));
        categoryList.add(new Category("Sensors", R.drawable.ic_sensor));
        categoryList.add(new Category("Switches", R.drawable.ic_switch));
    }

    /**
     * เชื่อมตัวแปรในโค้ดกับ View ID ในไฟล์ layout XML
     */
    private void initViews() {
        searchEditText = findViewById(R.id.et_search);
        recyclerView = findViewById(R.id.recycler_view_categories);
        btnPreTest = findViewById(R.id.btn_pre_test);
        btnPostTest = findViewById(R.id.btn_post_test);
    }

    /**
     * ตั้งค่า RecyclerView ให้แสดงผลรายการหมวดหมู่ (Category)
     */
    private void setupCategoryRecyclerView() {
        categoryAdapter = new CategoryAdapter(this, categoryList);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(categoryAdapter);
    }

    /**
     * ตั้งค่า TextWatcher เพื่อดักจับการพิมพ์ในช่องค้นหาและเตรียม Adapter สำหรับแสดงผล
     */
    private void setupSearch() {
        filteredList = new ArrayList<>();
        searchResultAdapter = new ComponentAdapter(this, filteredList);

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    /**
     * ตั้งค่า OnClickListener ให้กับปุ่ม Pre-test และ Post-test
     */
    private void setupButtonListeners() {
        btnPreTest.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            intent.putExtra("QUIZ_TYPE", "Pre-test");
            startActivity(intent);
        });

        btnPostTest.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            intent.putExtra("QUIZ_TYPE", "Post-test");
            startActivity(intent);
        });
    }

    /**
     * เมธอดหลักสำหรับกรองข้อมูลเมื่อผู้ใช้พิมพ์ในช่องค้นหา
     * และสลับการแสดงผลระหว่างหมวดหมู่กับผลการค้นหา
     *
     * @param text ข้อความจากช่องค้นหา
     */
    private void filter(String text) {
        if (text.isEmpty()) {
            // ถ้าช่องค้นหาว่าง, แสดงหมวดหมู่
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
            recyclerView.setAdapter(categoryAdapter);
        } else {
            // ถ้ามีข้อความ, แสดงผลการค้นหา
            filteredList.clear();
            for (Component item : allComponentsList) {
                if (item.getName().toLowerCase().contains(text.toLowerCase())) {
                    filteredList.add(item);
                }
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(searchResultAdapter);
            searchResultAdapter.notifyDataSetChanged();
        }
    }

    /**
     * ตรวจสอบสถานะการเข้าชมเนื้อหาและอัปเดตปุ่ม Post-test
     * ทำงานแบบไดนามิกตามจำนวนอุปกรณ์ทั้งหมดใน DataSource
     */
    private void checkPostTestStatus() {
        ViewTracker viewTracker = new ViewTracker(this);

        int totalComponents = allComponentsList.size();
        int viewedCount = viewTracker.getViewedComponents().size();

        // ใช้เมธอด hasViewedAll() จาก ViewTracker เพื่อเช็คว่าดูครบทุกชิ้นหรือยัง
        if (viewTracker.hasViewedAll(totalComponents)) {
            // ถ้าดูครบ, ปลดล็อคปุ่ม
            btnPostTest.setEnabled(true);
            btnPostTest.setText("✅ Post-test");
        } else {
            // ถ้ายังไม่ครบ, ล็อคปุ่มและแสดงความคืบหน้า
            btnPostTest.setEnabled(false);
            String progressText = String.format(Locale.US, "🔒 Post-test (%d/%d)", viewedCount, totalComponents);
            btnPostTest.setText(progressText);
        }
    }
}