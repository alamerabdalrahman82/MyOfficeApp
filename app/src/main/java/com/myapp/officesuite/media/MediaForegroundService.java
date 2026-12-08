package com.myapp.officesuite.media;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.media3.session.MediaSessionService;

/**
 * MediaForegroundService - خدمة خلفية لتشغيل الوسائط
 * يسمح بتشغيل الفيديو والصوت في الخلفية مع قفل الشاشة
 */
public class MediaForegroundService extends MediaSessionService {
    @Override
    public void onCreate() {
        super.onCreate();
        // تشغيل الخدمة في المقدمة مع إشعار التحكم في الوسائط
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_STICKY;
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}