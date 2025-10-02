package com.example.myelearningapp;



import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private Context context;
    private List<Category> categoryList;

    // Constructor
    public CategoryAdapter(Context context, List<Category> categoryList) {
        this.context = context;
        this.categoryList = categoryList;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // สร้าง View จาก Layout item_category.xml
        View view = LayoutInflater.from(context).inflate(R.layout.item_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        // นำข้อมูลจาก List มาใส่ใน View ของแต่ละ item
        Category category = categoryList.get(position);
        holder.tvCategoryName.setText(category.getName());
        holder.ivCategoryIcon.setImageResource(category.getIconResourceId());

        // --- ส่วนที่แก้ไขและสำคัญที่สุด ---
        // จัดการการคลิกที่ item แต่ละอัน
        holder.itemView.setOnClickListener(v -> {
            // 1. สร้าง Intent เพื่อระบุว่าจะเปิดหน้า ComponentListActivity
            Intent intent = new Intent(context, ComponentListActivity.class);

            // 2. แนบข้อมูล (ชื่อหมวดหมู่) ไปกับ Intent
            //    ใช้ Key "CATEGORY_NAME" เพื่อให้ Activity ปลายทางดึงข้อมูลไปใช้ได้
            intent.putExtra("CATEGORY_NAME", category.getName());

            // 3. เริ่มเปิด Activity ใหม่
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        // คืนค่าจำนวน item ทั้งหมดใน List
        if (categoryList != null) {
            return categoryList.size();
        }
        return 0;
    }

    // ViewHolder ทำหน้าที่เก็บ View ของแต่ละ item ใน RecyclerView
    public static class CategoryViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCategoryIcon;
        TextView tvCategoryName;

        public CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCategoryIcon = itemView.findViewById(R.id.iv_category_icon);
            tvCategoryName = itemView.findViewById(R.id.tv_category_name);
        }
    }
}