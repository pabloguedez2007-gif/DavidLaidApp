package com.example.davidlaidmotivation;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;
import java.util.Random;

public class VolumeAccessibilityService extends AccessibilityService {

    private static final long DOUBLE_PRESS_WINDOW_MS = 500;
    private static final String[] VIDEO_URLS = {
        "https://www.youtube.com/watch?v=dQw4w9WgXcQ",
        "https://www.youtube.com/watch?v=9bZkp7q19f0",
        "https://www.youtube.com/watch?v=kJQP7kiw5Fk"
    };

    private long lastVolumeUpPressTime = 0;
    private final Random random = new Random();

    @Override
    protected boolean onKeyEvent(KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN && event.getKeyCode() == KeyEvent.KEYCODE_VOLUME_UP) {
            long now = System.currentTimeMillis();
            if (now - lastVolumeUpPressTime <= DOUBLE_PRESS_WINDOW_MS) {
                lastVolumeUpPressTime = 0;
                openRandomVideo();
                return true;
            }
            lastVolumeUpPressTime = now;
        }
        return super.onKeyEvent(event);
    }

    private void openRandomVideo() {
        String url = VIDEO_URLS[random.nextInt(VIDEO_URLS.length)];
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override
    public void onInterrupt() {
    }
}
