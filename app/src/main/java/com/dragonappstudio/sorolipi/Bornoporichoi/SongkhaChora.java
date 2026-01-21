package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.Intent;
import android.media.MediaPlayer;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;

public class SongkhaChora extends AppCompatActivity {

    Button  close_chora,repeat_chora,home_chora;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_chora);


        home_chora=(Button)findViewById(R.id.songkha_chora_home);
        home_chora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopService(new Intent(SongkhaChora.this,SoundService.class));
                startActivity(new Intent(SongkhaChora.this,MainActivity.class));

            }
        });


        close_chora=(Button)findViewById(R.id.chora_close);
        close_chora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                stopService(new Intent(SongkhaChora.this,SoundService.class));
                startActivity(new Intent(SongkhaChora.this,SonkhaShikkha.class));
            }
        });

        repeat_chora=(Button)findViewById(R.id.repeat_chora);
        repeat_chora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent service_sound=new Intent(SongkhaChora.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.chora_sonkha);
                startService(service_sound);
            }
        });
        Intent service_sound=new Intent(SongkhaChora.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.chora_sonkha);
        startService(service_sound);
    }

}
