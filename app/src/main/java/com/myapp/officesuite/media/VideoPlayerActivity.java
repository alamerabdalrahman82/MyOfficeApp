package com.myapp.officesuite.media;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import com.myapp.officesuite.R;
import java.io.File;

/**
 * VideoPlayerActivity - مشغل الفيديو الاحترافي المدمج
 * مبني على ExoPlayer / Media3
 * دعم MP4, MKV, AVI, MOV, FLV, WEBM, 3GP
 * مزايا: سرعة التشغيل، الترجمة، PiP، قفل الشاشة، التكبير بالإيماءات
 */
public class VideoPlayerActivity extends AppCompatActivity {

    private ExoPlayer player;
    private PlayerView playerView;
    private File currentVideoFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        playerView = findViewById(R.id.player_view);

        // تهيئة ExoPlayer
        player = new ExoPlayer.Builder(this).build();
        playerView.setPlayer(player);
    }

    /**
     * تشغيل ملف فيديو
     */
    public void playVideo(File videoFile) {
        currentVideoFile = videoFile;
        MediaItem mediaItem = MediaItem.fromUri(videoFile.toURI().toString());
        player.setMediaItem(mediaItem);
        player.prepare();
        player.play();
        Toast.makeText(this, "جاري تشغيل: " + videoFile.getName(), Toast.LENGTH_SHORT).show();
    }

    /**
     * ضبط سرعة التشغيل
     */
    public void setPlaybackSpeed(float speed) {
        if (player != null) {
            player.setPlaybackSpeed(speed);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) {
            player.release();
        }
    }
}