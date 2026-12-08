package com.myapp.officesuite.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * BootReceiver - مستقبل تشغيل النظام عند الإقلاع
 * تنفيذ مهام ابتدائية عند تشغيل الجهاز
 */
public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            // يمكن بدء خدمات خلفية هنا عند الحاجة
        }
    }
}