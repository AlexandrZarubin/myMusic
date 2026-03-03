package com.example.mymusic;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;

import androidx.annotation.Nullable;

public class MusicService extends Service {

    public static final String ACTION_PLAY = "ACTION_PLAY";
    public static final String ACTION_PAUSE = "ACTION_PAUSE";
    public static final String ACTION_STOP = "ACTION_STOP";

    private MediaPlayer mediaPlayer;
    private boolean isPaused = false;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        if (intent != null) {
            String action = intent.getAction();

            if (ACTION_PLAY.equals(action)) {
                playMusic();
            } else if (ACTION_PAUSE.equals(action)) {
                pauseMusic();
            } else if (ACTION_STOP.equals(action)) {
                stopMusic();
            }
        }

        return START_NOT_STICKY;
    }

    private void playMusic() {

        if (mediaPlayer != null) {
            if (isPaused) {
                mediaPlayer.start();
                isPaused = false;
            }
            return;
        }

        mediaPlayer = MediaPlayer.create(this, R.raw.struct1);
        mediaPlayer.setLooping(true);
        mediaPlayer.start();

        isPaused = false;
    }

    private void pauseMusic() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            isPaused = true;
        }
    }

    private void stopMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            //mediaPlayer.release();
            mediaPlayer = null;
            isPaused = false;
        }
        stopSelf();
    }

    @Override
    public void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }
}