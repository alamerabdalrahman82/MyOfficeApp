package com.myapp.officesuite;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.myapp.officesuite.camera.CameraActivity;
import com.myapp.officesuite.filemanager.FileManagerActivity;
import com.myapp.officesuite.office.WordEditorActivity;
import com.myapp.officesuite.office.ExcelEditorActivity;
import com.myapp.officesuite.office.PowerPointEditorActivity;
import com.myapp.officesuite.office.PDFEditorActivity;
import com.myapp.officesuite.media.VideoPlayerActivity;
import com.myapp.officesuite.media.ImageGalleryActivity;
import com.myapp.officesuite.settings.SettingsActivity;

/**
 * MainActivity - الشاشة الرئيسية للتطبيق
 * تحتوي على شريط تنقل سفلي وقائمة جانبية للوصول لجميع وحدات التطبيق
 */
public class MainActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener,
                   BottomNavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        bottomNavigationView = findViewById(R.id.bottom_nav);

        navigationView.setNavigationItemSelectedListener(this);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);

        // عرض الشاشة الافتراضية (الرئيسية) عند التشغيل
        if (savedInstanceState == null) {
            bottomNavigationView.setSelectedItemId(R.id.tab_home);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.tab_home) {
            // عرض الصفحة الرئيسية
            return true;
        } else if (id == R.id.tab_camera) {
            startActivity(new Intent(this, CameraActivity.class));
            return true;
        } else if (id == R.id.tab_files) {
            startActivity(new Intent(this, FileManagerActivity.class));
            return true;
        } else if (id == R.id.tab_office) {
            // يمكن عرض قائمة فرعية لأنواع المستندات
            return true;
        } else if (id == R.id.tab_media) {
            startActivity(new Intent(this, VideoPlayerActivity.class));
            return true;
        } else if (id == R.id.tab_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        } else if (id == R.id.menu_word_editor) {
            startActivity(new Intent(this, WordEditorActivity.class));
            return true;
        } else if (id == R.id.menu_excel_editor) {
            startActivity(new Intent(this, ExcelEditorActivity.class));
            return true;
        } else if (id == R.id.menu_powerpoint_editor) {
            startActivity(new Intent(this, PowerPointEditorActivity.class));
            return true;
        } else if (id == R.id.menu_pdf_editor) {
            startActivity(new Intent(this, PDFEditorActivity.class));
            return true;
        } else if (id == R.id.menu_video_player) {
            startActivity(new Intent(this, VideoPlayerActivity.class));
            return true;
        } else if (id == R.id.menu_image_gallery) {
            startActivity(new Intent(this, ImageGalleryActivity.class));
            return true;
        } else if (id == R.id.menu_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}