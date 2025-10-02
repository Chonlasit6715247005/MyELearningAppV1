package com.example.myelearningapp; // <--- แก้เป็น package ของคุณ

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
import java.util.Set;

public class ComponentAdapter extends RecyclerView.Adapter<ComponentAdapter.ComponentViewHolder> {

    private final Context context;
    private final List<Component> componentList;
    private final Set<String> viewedComponents;

    public ComponentAdapter(Context context, List<Component> componentList) {
        this.context = context;
        this.componentList = componentList;

        // สร้าง ViewTracker และดึงข้อมูลที่ดูแล้วมาเก็บไว้ "ครั้งเดียว" ตอนสร้าง Adapter
        // เพื่อประสิทธิภาพที่ดี
        ViewTracker viewTracker = new ViewTracker(context);
        this.viewedComponents = viewTracker.getViewedComponents();
    }

    @NonNull
    @Override
    public ComponentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_component, parent, false);
        return new ComponentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComponentViewHolder holder, int position) {
        // ดึงข้อมูลอุปกรณ์ ณ ตำแหน่งปัจจุบัน
        Component component = componentList.get(position);

        // ตั้งค่าข้อความ
        holder.tvName.setText(component.getName());
        holder.tvDescription.setText(component.getShortDescription());

        // --- Logic หลักในการแสดง/ซ่อนเครื่องหมายติ๊กถูก ---
        // ตรวจสอบว่าชื่อของอุปกรณ์นี้ อยู่ใน Set ของอุปกรณ์ที่เคยดูแล้วหรือไม่
        if (viewedComponents.contains(component.getName())) {
            // ถ้าเคยดูแล้ว, ให้แสดงไอคอนติ๊กถูก
            holder.ivCheck.setVisibility(View.VISIBLE);
        } else {
            // ถ้ายังไม่เคยดู, ให้ซ่อนไอคอนติ๊กถูก
            holder.ivCheck.setVisibility(View.GONE);
        }
        // ---------------------------------------------------

        // ตั้งค่า OnClickListener เพื่อไปยังหน้ารายละเอียด
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ComponentDetailActivity.class);
            intent.putExtra("COMPONENT_NAME", component.getName());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return componentList.size();
    }

    public static class ComponentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDescription;
        ImageView ivCheck; // ตัวแปรสำหรับ ImageView ติ๊กถูก

        public ComponentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_component_name);
            tvDescription = itemView.findViewById(R.id.tv_component_description);
            ivCheck = itemView.findViewById(R.id.iv_viewed_check); // เชื่อม View
        }
    }
}