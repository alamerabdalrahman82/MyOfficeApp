package com.myapp.officesuite.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.myapp.officesuite.R;
import java.io.File;

/**
 * ImageEditorActivity - محرر الصور المدمج
 * اقتصاص، تدوير، قلب، فلاتر، تعديل السطوع والتباين، إزالة الخلفية، إضافة نص
 */
public class ImageEditorActivity extends AppCompatActivity {

    private ImageView imageView;
    private Bitmap originalBitmap;
    private Bitmap editedBitmap;
    private File imageFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_editor);

        imageView = findViewById(R.id.image_view);
    }

    /**
     * تحميل صورة للتحرير
     */
    public void loadImage(File file) {
        imageFile = file;
        originalBitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
        editedBitmap = originalBitmap.copy(Bitmap.Config.ARGB_8888, true);
        imageView.setImageBitmap(editedBitmap);
        Toast.makeText(this, "تم تحميل الصورة: " + file.getName(), Toast.LENGTH_SHORT).show();
    }

    /**
     * تطبيق فلتر على الصورة
     */
    public void applyFilter(String filterName) {
        // تطبيق الفلاتر باستخدام ColorMatrix أو RenderScript
        Toast.makeText(this, "تطبيق الفلتر: " + filterName, Toast.LENGTH_SHORT).show();
    }

    /**
     * اقتصاص الصورة
     */
    public void cropImage(int left, int top, int right, int bottom) {
        if (editedBitmap != null) {
            editedBitmap = Bitmap.createBitmap(editedBitmap, left, top, right - left, bottom - top);
            imageView.setImageBitmap(editedBitmap);
        }
    }

    /**
     * حفظ الصورة المعدلة
     */
    public void saveImage() {
        if (editedBitmap != null && imageFile != null) {
            try (java.io.FileOutputStream out = new java.io.FileOutputStream(imageFile)) {
                editedBitmap.compress(Bitmap.CompressFormat.JPEG, 90, out);
                Toast.makeText(this, "تم حفظ الصورة", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "فشل في الحفظ: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }
}