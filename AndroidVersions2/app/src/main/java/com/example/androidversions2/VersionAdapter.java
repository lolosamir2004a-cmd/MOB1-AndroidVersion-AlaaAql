package com.example.androidversions2;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidversions2.databinding.ItemVersionBinding;

import java.util.List;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.VersionViewHolder> {

    private final Context context;
    private List<AndroidVersion> versionList;

    public VersionAdapter(Context context, List<AndroidVersion> versionList) {
        this.context = context;
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemVersionBinding binding = ItemVersionBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new VersionViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion currentVersion = versionList.get(position);

        holder.binding.ivVersionLogo.setImageResource(currentVersion.getImageResId());
        holder.binding.ivVersionLogo.setContentDescription(currentVersion.getCodeName());
        holder.binding.tvCodeName.setText(currentVersion.getCodeName());
        holder.binding.tvVersionNumber.setText(currentVersion.getVersion());

        // تناوب ألوان الصفوف: زوجي وفردي
        if (position % 2 == 0) {
            holder.binding.cardVersion.setCardBackgroundColor(Color.parseColor("#F5F3FF"));
        } else {
            holder.binding.cardVersion.setCardBackgroundColor(Color.parseColor("#D7DBEBFF"));
        }

        // التعامل مع النقر على البطاقة
        holder.itemView.setOnClickListener(v -> {
            String message = "You selected: " + currentVersion.getCodeName()
                    + " (" + currentVersion.getVersion() + ")";
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    // دالة مساعدة لتحديث القائمة عند استخدام زر الفرز لاحقاً
    public void updateList(List<AndroidVersion> newList) {
        this.versionList = newList;
        notifyDataSetChanged();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {
        final ItemVersionBinding binding;

        public VersionViewHolder(ItemVersionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}