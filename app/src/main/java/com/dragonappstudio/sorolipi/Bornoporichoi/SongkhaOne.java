package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.Intent;
import android.media.MediaPlayer;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;

public class SongkhaOne extends AppCompatActivity {

    Button next_two,prevoius_two,home_two,close_two,repeat_two;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    Animation zoom_ani_sonkha_one;
    ImageView objectTwo,objectThree;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_one);


        Intent one_sound=new Intent(SongkhaOne.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_b);
        startService(one_sound);

        zoom_ani_sonkha_one = AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectTwo=(ImageView)findViewById(R.id.object_one);
        objectTwo.startAnimation(zoom_ani_sonkha_one);
        objectThree=(ImageView)findViewById(R.id.object_two);
        objectThree.startAnimation(zoom_ani_sonkha_one);


        repeat_two=(Button)findViewById(R.id.repeat_songkha_two);
        repeat_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaOne.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_b);
                startService(one_sound);
            }
        });

        home_two=(Button)findViewById(R.id.songkha_one_home);
        home_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaOne.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaOne.this,SoundService.class));

            }
        });


        close_two=(Button)findViewById(R.id.songkha_one_close);
        close_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaOne.this, SonkhaShikkha.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaOne.this,SoundService.class));

            }
        });



        next_two=(Button)findViewById(R.id.songkha_next_one);
        next_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaOne.this, SongkhaTwo.class);
                startActivity(two_sound);

            }
        });

        prevoius_two=(Button)findViewById(R.id.songkha_previous_one);
        prevoius_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent two_sound=new Intent(SongkhaOne.this, SongkhaStrat.class);
                startActivity(two_sound);

            }
        });

    }

}
