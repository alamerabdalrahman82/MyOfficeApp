package com.myapp.officesuite.utils;

import android.app.Application;
import android.content.Context;
import android.os.StrictMode;
import androidx.multidex.MultiDex;

/**
 * OfficeApplication - فئة التطبيق الرئيسية
 * تهيئة الإعدادات العالمية للتطبيق عند التشغيل
 */
public class OfficeApplication extends Application {

    private static Context context;

    @Override
    public void onCreate() {
        super.onCreate();
        context = getApplicationContext();

        // تفعيل MultiDex للتطبيقات الكبيرة التي تتجاوز 65536 طريقة
        MultiDex.install(this);

        // تفعيل StrictMode في وضع التصحيح للكشف عن تسريبات الذاكرة وعمليات القرص على الخيط الرئيسي
        if (BuildConfig.DEBUG) {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder()
                    .detectAll()
                    .penaltyLog()
                    .build());
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder()
                    .detectAll()
                    .penaltyLog()
                    .build());
        }
    }

    /**
     * إرجاع سياق التطبيق العام
     */
    public static Context getAppContext() {
        return context;
    }
}