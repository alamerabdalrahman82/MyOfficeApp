package com.myapp.officesuite.utils;

import android.graphics.Bitmap;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.input.ImageInput;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognizerOptions;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * OCRUtils - أداة التعرف الضوئي على الحروف (OCR)
 * استخدام ML Kit لاستخراج النص من الصور محليًا بدون إنترنت
 * يدعم اللغتين العربية والإنجليزية
 */
public class OCRUtils {

    private final TextRecognizer arabicRecognizer;
    private final TextRecognizer englishRecognizer;
    private final ExecutorService executor = Executors.newFixedThreadPool(2);

    public OCRUtils() {
        // التعرف على النص العربي
        this.arabicRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
        // التعرف على النص اللاتيني (الإنجليزية)
        this.englishRecognizer = TextRecognition.getClient(com.google.mlkit.vision.text.latin.TextRecognizerOptions.DEFAULT_OPTIONS);
    }

    /**
     * استخراج النص من صورة باستخدام التعرف الضوئي على الحروف
     * @param bitmap الصورة المراد تحليلها
     * @param language اللغة: "ar" للعربية، "en" للإنجليزية
     * @param callback نتيجة الاستخراج
     */
    public void recognizeText(Bitmap bitmap, String language, OnOcrResult callback) {
        executor.execute(() -> {
            try {
                TextRecognizer recognizer = "ar".equals(language) ? arabicRecognizer : englishRecognizer;
                Text text = recognizer.process(ImageInput.fromBitmap(bitmap)).getResult();
                String extractedText = text != null ? text.getText() : "";
                callback.onSuccess(extractedText);
            } catch (Exception e) {
                callback.onError(e.getMessage());
            }
        });
    }

    /**
     * واجهة استدعاء لنتيجة OCR
     */
    public interface OnOcrResult {
        void onSuccess(String text);
        void onError(String error);
    }

    public void shutdown() {
        executor.shutdown();
    }
}