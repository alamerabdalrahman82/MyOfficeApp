package com.myapp.officesuite.settings;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.myapp.officesuite.R;

/**
 * DeveloperSettingsActivity - الإعدادات المخفية للمستخدمين المتقدمين
 * الوصول إليها عبر الضغط على رقم الإصدار 7 مرات في شاشة حول التطبيق
 */
public class DeveloperSettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_developer_settings);
        // إعدادات التصحيح، السجلات، الذاكرة، الميزات التجريبية، إلخ.
    }
}