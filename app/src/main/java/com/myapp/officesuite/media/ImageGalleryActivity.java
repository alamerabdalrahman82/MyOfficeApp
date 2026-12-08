package com.myapp.officesuite.media;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.myapp.officesuite.R;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * ImageGalleryActivity - معرض الصور المدمج
 * عرض شبكي، عرض شرائح، تكبير بالإيماءات، أدوات تحرير الصور
 */
public class ImageGalleryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private List<File> imageList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_gallery);

        recyclerView = findViewById(R.id.recycler_view_images);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));

        // تحميل الصور من التخزين الخارجي
        loadImages();
    }

    private void loadImages() {
        File storageDir = android.os.Environment.getExternalStoragePublicDirectory(
                android.os.Environment.DIRECTORY_PICTURES);
        if (storageDir.exists()) {
            File[] files = storageDir.listFiles((dir, name) -> {
                String lower = name.toLowerCase();
                return lower.endsWith(".jpg") || lower.endsWith(".jpeg") ||
                        lower.endsWith(".png") || lower.endsWith(".webp") ||
                        lower.endsWith(".gif") || lower.endsWith(".svg");
            });
            if (files != null) {
                for (File file : files) {
                    imageList.add(file);
                }
            }
        }

        // إعداد المحول (Adapter) لعرض الصور
        // يتطلب تخطيط RecyclerView مخصص
    }
}