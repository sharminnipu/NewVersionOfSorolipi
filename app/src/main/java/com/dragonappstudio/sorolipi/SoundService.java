/*
package com.dragonappstudio.sorolipi;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.Nullable;


*/
/**
 * Created by Nipu on 6/9/2018.
 *//*


public class SoundService   extends Service implements AudioManager.OnAudioFocusChangeListener  {
    private static final String DEBUG_TAG = "SoundService";


    static MediaPlayer mPlayer;
    private AudioManager mAudioManager;

    int in3;

    //  TelephonyManager telephonyManager;
    static    boolean  isMusicPlaying = false;
    static    boolean   isServiceRunning = false;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {


        return null;
    }


    @Override
    public void onCreate() {
        super.onCreate();


    }


    @Override
    public int onStartCommand(Intent intent, int flags, int startId)

    {
        int voice=intent.getIntExtra("sound",in3);



        mAudioManager = (AudioManager)getSystemService(Context.AUDIO_SERVICE);
        mAudioManager.requestAudioFocus(this, AudioManager.STREAM_MUSIC, AudioManager.AUDIOFOCUS_GAIN);


        try {

            if (mPlayer != null) {
                mPlayer.stop();
                mPlayer.reset();
                mPlayer.release();
                mPlayer = null;
            }
            mPlayer = new MediaPlayer();
            mPlayer=MediaPlayer.create(getApplicationContext(),voice);
            mPlayer.start();

        } catch (Exception e) {
            Log.e(DEBUG_TAG, "Player failed", e);
        }




        return START_STICKY;


    }

    private void streamErrorHandler() {
    }


    @Override
    public void onDestroy() {
        // if (prepard){
        //  Toast.makeText(getApplicationContext(),"Sound Stop",Toast.LENGTH_SHORT).show();
        mPlayer.stop();
        mPlayer.release();
        mPlayer=null;
        mAudioManager.abandonAudioFocus(this);
        // }
    }



    public static void pauseStream() {
        if (isServiceRunning) {
            if (mPlayer.isPlaying()) {
                isMusicPlaying = false;
                mPlayer.pause();
            }
        } else {
            Log.i(DEBUG_TAG, "service isn't running");
        }
    }


    public static void resumeStream() {
        if (isServiceRunning) {
            if (!mPlayer.isPlaying()) {
                isMusicPlaying = true;
                mPlayer.start();
            }
        } else {
            Log.i(DEBUG_TAG, "service isn't running");
        }
    }



    @Override
    public void onAudioFocusChange(int focusChange) {

        if(focusChange<=0) {

            pauseStream();
            //LOSS -> PAUSE
        } else {
            resumeStream();
            //GAIN -> PLAY
        }

    }


}*/

package com.dragonappstudio.sorolipi;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.Nullable;

public class SoundService extends Service implements AudioManager.OnAudioFocusChangeListener {

    private static final String DEBUG_TAG = "SoundService";

    private static MediaPlayer mPlayer;
    private AudioManager mAudioManager;

    private int in3;
    public static boolean isMusicPlaying = false;
    public static boolean isServiceRunning = false;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        mAudioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        isServiceRunning = true;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        int voice = intent.getIntExtra("sound", in3);

        // Request audio focus
        int result = mAudioManager.requestAudioFocus(this, AudioManager.STREAM_MUSIC, AudioManager.AUDIOFOCUS_GAIN);
        if (result != AudioManager.AUDIOFOCUS_REQUEST_GRANTED) {
            Log.w(DEBUG_TAG, "Audio focus not granted");
        }

        // Stop and release existing player if exists
        if (mPlayer != null) {
            if (mPlayer.isPlaying()) mPlayer.stop();
            mPlayer.reset();
            mPlayer.release();
            mPlayer = null;
        }

        try {
            mPlayer = MediaPlayer.create(getApplicationContext(), voice);
            if (mPlayer != null) {
                mPlayer.setLooping(true);
                mPlayer.start();
                isMusicPlaying = true;
            }
        } catch (Exception e) {
            Log.e(DEBUG_TAG, "Player failed", e);
        }

        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        // Safe null-check before stopping
        if (mPlayer != null) {
            try {
                if (mPlayer.isPlaying()) mPlayer.stop();
                mPlayer.release();
            } catch (IllegalStateException e) {
                Log.e(DEBUG_TAG, "Error stopping MediaPlayer", e);
            } finally {
                mPlayer = null;
            }
        }

        if (mAudioManager != null) {
            mAudioManager.abandonAudioFocus(this);
        }

        isServiceRunning = false;
        isMusicPlaying = false;
    }

    public static void pauseStream() {
        if (isServiceRunning && mPlayer != null && mPlayer.isPlaying()) {
            isMusicPlaying = false;
            mPlayer.pause();
        }
    }

    public static void resumeStream() {
        if (isServiceRunning && mPlayer != null && !mPlayer.isPlaying()) {
            isMusicPlaying = true;
            mPlayer.start();
        }
    }

    @Override
    public void onAudioFocusChange(int focusChange) {
        if (focusChange <= 0) {
            pauseStream();
        } else {
            resumeStream();
        }
    }
}

