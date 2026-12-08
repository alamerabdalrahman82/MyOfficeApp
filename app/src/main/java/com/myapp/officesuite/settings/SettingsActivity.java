package com.myapp.officesuite.settings;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.myapp.officesuite.R;
import com.myapp.officesuite.MainActivity;

/**
 * SettingsActivity - شاشة الإعدادات العامة للتطبيق
 * التحكم في اللغة، الثيم، حجم الخط، وإعدادات التخزين
 */
public class SettingsActivity extends AppCompatActivity implements SharedPreferences.OnSharedPreferenceChangeListener {

    private SharedPreferences sharedPreferences;
    private int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        sharedPreferences.registerOnSharedPreferenceChangeListener(this);

        // تطبيق الثيم المحفوظ
        boolean isDarkMode = sharedPreferences.getBoolean("pref_dark_mode", false);
        AppCompatDelegate.setDefaultNightMode(
                isDarkMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        sharedPreferences.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        if ("pref_dark_mode".equals(key)) {
            boolean isDarkMode = sharedPreferences.getBoolean(key, false);
            AppCompatDelegate.setDefaultNightMode(
                    isDarkMode ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
            recreate();
        }
    }

    /**
     * فتح الإعدادات المخفية للمطورين عند الضغط على رقم الإصدار 7 مرات
     */
    public void onVersionTextClick() {
        clickCount++;
        if (clickCount >= 7) {
            clickCount = 0;
            startActivity(new Intent(this, DeveloperSettingsActivity.class));
        }
    }
}