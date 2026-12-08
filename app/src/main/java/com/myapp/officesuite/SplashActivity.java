package com.myapp.officesuite;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.myapp.officesuite.utils.PermissionUtils;

/**
 * SplashActivity - شاشة الترحيب الأولية
 * عرض شعار التطبيق والتحقق من الأذونات قبل الانتقال للشاشة الرئيسية
 */
public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 2000; // 2 ثانية

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // طلب الأذونات الأساسية عند التشغيل الأول
        PermissionUtils.requestPermissions(this,
                PermissionUtils.CRITICAL_PERMISSIONS,
                1001);

        // الانتقال للشاشة الرئيسية بعد انتهاء مدة الشاشة الترحيبية
        new Handler().postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }, SPLASH_DURATION);
    }
}