package com.myapp.officesuite.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * FileUtils - أداة عمليات الملفات والمجلدات
 * نسخ، نقل، حذف، ضغط، وفك ضغط الملفات
 */
public class FileUtils {

    /**
     * الحصول على مسار دليل التخزين الخارجي العام
     */
    public static File getExternalStorageDirectory() {
        return Environment.getExternalStorageDirectory();
    }

    /**
     * الحصول على نوع MIME للملف بناءً على امتداده
     */
    public static String getMimeType(File file) {
        String extension = MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(file).toString());
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension);
    }

    /**
     * نسخ ملف من مصدر إلى وجهة
     */
    public static boolean copyFile(File source, File dest) throws IOException {
        try (FileChannel sourceChannel = new FileInputStream(source).getChannel();
             FileChannel destChannel = new FileOutputStream(dest).getChannel()) {
            destChannel.transferFrom(sourceChannel, 0, sourceChannel.size());
            return true;
        }
    }

    /**
     * نقل ملف من مصدر إلى وجهة
     */
    public static boolean moveFile(File source, File dest) throws IOException {
        if (copyFile(source, dest)) {
            return source.delete();
        }
        return false;
    }

    /**
     * حذف ملف أو مجلد بشكل متكرر
     */
    public static boolean deleteFile(File file) {
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteFile(child);
                }
            }
        }
        return file.delete();
    }

    /**
     * إنشاء اسم ملف فريد بناءً على التاريخ والوقت
     */
    public static String generateUniqueFileName(String prefix, String extension) {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        return prefix + "_" + timeStamp + "." + extension;
    }

    /**
     * التحقق من وجود مساحة تخزين كافية
     */
    public static boolean hasEnoughStorage(File file, long requiredBytes) {
        return file.getUsableSpace() >= requiredBytes;
    }
}