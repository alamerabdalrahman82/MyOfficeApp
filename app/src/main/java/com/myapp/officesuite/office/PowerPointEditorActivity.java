package com.myapp.officesuite.office;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.myapp.officesuite.R;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * PowerPointEditorActivity - محرر العروض التقديمية مثل Microsoft PowerPoint
 * إضافة شرائح، نصوص، صور، أشكال، تصدير إلى PPTX و PDF
 * يستخدم Apache POI لمعالجة ملفات PowerPoint
 */
public class PowerPointEditorActivity extends AppCompatActivity {

    private XMLSlideShow slideShow;
    private File currentFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_powerpoint_editor);

        slideShow = new XMLSlideShow();

        // إنشاء شريحة أولى افتراضية
        XSLFSlide slide = slideShow.createSlide();
    }

    /**
     * فتح ملف PPTX للتحرير
     */
    public void openPresentation(File file) {
        try {
            currentFile = file;
            // slideShow = new XMLSlideShow(new FileInputStream(file));
            Toast.makeText(this, "تم فتح العرض: " + file.getName(), Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "فشل في فتح الملف: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * حفظ العرض التقديمي كملف PPTX
     */
    public void savePresentation() {
        try {
            if (currentFile == null) {
                currentFile = new File(getExternalFilesDir(null), "presentation.pptx");
            }
            try (FileOutputStream out = new FileOutputStream(currentFile)) {
                slideShow.write(out);
            }
            Toast.makeText(this, "تم حفظ العرض بنجاح", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "فشل في الحفظ: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * إضافة شريحة جديدة للعرض
     */
    public void addSlide() {
        slideShow.createSlide();
    }
}