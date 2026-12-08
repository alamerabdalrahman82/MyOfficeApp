package com.myapp.officesuite.filemanager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.myapp.officesuite.R;
import java.util.List;

/**
 * FileAdapter - محول RecyclerView لعرض قائمة الملفات في مدير الملفات
 * يعرض اسم الملف، حجمه، ونوعه (ملف أو مجلد)
 */
public class FileAdapter extends RecyclerView.Adapter<FileAdapter.ViewHolder> {

    private final FileManagerActivity activity;
    private final List<FileManagerActivity.FileItem> items;

    public FileAdapter(FileManagerActivity activity, List<FileManagerActivity.FileItem> items) {
        this.activity = activity;
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_file, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FileManagerActivity.FileItem item = items.get(position);
        holder.nameTextView.setText(item.getName());
        holder.sizeTextView.setText(formatSize(item.getSize()));
        holder.typeTextView.setText(item.isDirectory() ? "مجلد" : "ملف");

        holder.itemView.setOnClickListener(v -> {
            if (item.isDirectory()) {
                activity.loadDirectory(item.getFile());
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    private String formatSize(long bytes) {
        if (bytes < 1024) return bytes + " بايت";
        if (bytes < 1024 * 1024) return String.format("%.2f كيلوبايت", bytes / 1024.0);
        if (bytes < 1024L * 1024 * 1024) return String.format("%.2f ميجابايت", bytes / (1024.0 * 1024));
        return String.format("%.2f جيجابايت", bytes / (1024.0 * 1024 * 1024));
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public final TextView nameTextView;
        public final TextView sizeTextView;
        public final TextView typeTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.file_name);
            sizeTextView = itemView.findViewById(R.id.file_size);
            typeTextView = itemView.findViewById(R.id.file_type);
        }
    }
}