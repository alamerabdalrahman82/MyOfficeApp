package com.myapp.officesuite.camera;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.myapp.officesuite.R;
import com.myapp.officesuite.utils.OCRUtils;

import java.io.File;
import java.io.FileOutputStream;

/**
 * CameraActivity - وحدة الكاميرا الذكية (Offline AI Camera)
 * التقاط الصور، استخراج النص (OCR)، وتحويل الصور إلى مستندات
 * تعمل بالكامل بدون اتصال بالإنترنت باستخدام ML Kit
 */
public class CameraActivity extends AppCompatActivity {

    private static final int REQUEST_CAMERA_PERMISSION = 1002;
    private static final int REQUEST_IMAGE_CAPTURE = 1003;

    private ImageView imagePreview;
    private TextView ocrResultText;
    private Button btnCapture, btnOcr, btnSavePdf, btnSaveTxt;
    private OCRUtils ocrUtils;
    private Bitmap capturedImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera);

        imagePreview = findViewById(R.id.image_preview);
        ocrResultText = findViewById(R.id.ocr_result);
        btnCapture = findViewById(R.id.btn_capture);
        btnOcr = findViewById(R.id.btn_ocr);
        btnSavePdf = findViewById(R.id.btn_save_pdf);
        btnSaveTxt = findViewById(R.id.btn_save_txt);

        ocrUtils = new OCRUtils();

        // التحقق من إذن الكاميرا
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    REQUEST_CAMERA_PERMISSION);
        }

        btnCapture.setOnClickListener(v -> openCamera());
        btnOcr.setOnClickListener(v -> performOcr());
        btnSavePdf.setOnClickListener(v -> saveAsPdf());
        btnSaveTxt.setOnClickListener(v -> saveAsTxt());
    }

    private void openCamera() {
        // في التطبيق الحقيقي يتم استخدام CameraX أو Camera2 API
        // هنا نموذج أولي لالتقاط الصورة
        Toast.makeText(this, "جاري فتح الكاميرا...", Toast.LENGTH_SHORT).show();
    }

    private void performOcr() {
        if (capturedImage == null) {
            Toast.makeText(this, "يرجى التقاط صورة أولاً", Toast.LENGTH_SHORT).show();
            return;
        }

        ocrUtils.recognizeText(capturedImage, "ar", new OCRUtils.OnOcrResult() {
            @Override
            public void onSuccess(String text) {
                ocrResultText.setText(text);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(CameraActivity.this, "فشل في استخراج النص: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveAsPdf() {
        // تحويل الصورة إلى PDF باستخدام PDFBox Android
        Toast.makeText(this, "جاري الحفظ كملف PDF...", Toast.LENGTH_SHORT).show();
    }

    private void saveAsTxt() {
        // حفظ النص المستخرج كملف نصي
        Toast.makeText(this, "جاري الحفظ كملف نصي...", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "تم منح إذن الكاميرا", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "إذن الكاميرا مطلوب لتشغيل هذه الميزة", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (ocrUtils != null) {
            ocrUtils.shutdown();
        }
    }
}