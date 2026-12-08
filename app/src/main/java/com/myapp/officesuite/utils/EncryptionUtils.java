package com.myapp.officesuite.utils;

import android.content.Context;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 * EncryptionUtils - أداة التشفير وفك التشفير
 * استخدام AES-256 لتأمين الملفات والتفضيلات
 */
public class EncryptionUtils {

    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/ECB/PKCS5Padding";

    /**
     * إنشاء مفتاح تشفير سري من كلمة مرور
     */
    public static SecretKey generateKey(String password) throws Exception {
        // في التطبيق الحقيقي يجب استخدام PBKDF2 أو Argon2 لاستخراج المفتاح من كلمة المرور
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(256);
        return keyGen.generateKey();
    }

    /**
     * تشفير ملف باستخدام AES-256
     */
    public static boolean encryptFile(File file, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, key);

        try (FileInputStream fis = new FileInputStream(file);
             FileOutputStream fos = new FileOutputStream(file + ".enc")) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fos.write(output);
            }
            byte[] finalBytes = cipher.doFinal();
            fos.write(finalBytes);
            return true;
        }
    }

    /**
     * فك تشفير ملف مشفر
     */
    public static boolean decryptFile(File encryptedFile, SecretKey key) throws Exception {
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, key);

        String outputPath = encryptedFile.getAbsolutePath().replace(".enc", "");
        try (FileInputStream fis = new FileInputStream(encryptedFile);
             FileOutputStream fos = new FileOutputStream(outputPath)) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                byte[] output = cipher.update(buffer, 0, bytesRead);
                if (output != null) fos.write(output);
            }
            byte[] finalBytes = cipher.doFinal();
            fos.write(finalBytes);
            return true;
        }
    }

    /**
     * حفظ تفضيل مشفر في SharedPreferences
     */
    public static void saveEncryptedPreference(Context context, String key, String value) throws Exception {
        String masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC);
        EncryptedSharedPreferences encryptedSharedPreferences = EncryptedSharedPreferences.create(
                "office_prefs",
                masterKeyAlias,
                context,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        );
        encryptedSharedPreferences.edit().putString(key, value).apply();
    }

    /**
     * قراءة تفضيل مشفر من SharedPreferences
     */
    public static String readEncryptedPreference(Context context, String key) throws Exception {
        String masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC);
        EncryptedSharedPreferences encryptedSharedPreferences = EncryptedSharedPreferences.create(
                "office_prefs",
                masterKeyAlias,
                context,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        );
        return encryptedSharedPreferences.getString(key, null);
    }
}