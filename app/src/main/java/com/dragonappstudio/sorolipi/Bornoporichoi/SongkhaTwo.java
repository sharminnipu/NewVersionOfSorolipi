package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.Intent;
import android.media.MediaPlayer;
import androidx.appcompat.app.AlertDialog;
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

public class SongkhaTwo extends AppCompatActivity {

    Button next_three,prevoius_three,home_three,close_three,repeat_three;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    Animation zoom_ani_sonkha_two;
    ImageView objectFour,objectFive,objectSix;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_two);


        zoom_ani_sonkha_two = AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectFour=(ImageView) findViewById(R.id.object_three);
        objectFour.startAnimation(zoom_ani_sonkha_two);
        objectFive=(ImageView) findViewById(R.id.object_four);
        objectFive.startAnimation(zoom_ani_sonkha_two);
        objectSix=(ImageView) findViewById(R.id.object_five);
        objectSix.startAnimation(zoom_ani_sonkha_two);

        repeat_three=(Button)findViewById(R.id.repeat_songkha_three);
        repeat_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaTwo.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_c);
                startService(one_sound);
            }
        });

        Intent one_sound=new Intent(SongkhaTwo.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_c);
        startService(one_sound);

        home_three=(Button)findViewById(R.id.songkha_two_home);
        home_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaTwo.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaTwo.this,SoundService.class));

            }
        });


        close_three=(Button)findViewById(R.id.songkha_two_close);
        close_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaTwo.this, SonkhaShikkha.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaTwo.this,SoundService.class));

            }
        });



        next_three=(Button)findViewById(R.id.songkha_two_next);
        next_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaTwo.this, SongkhaThree.class);
                startActivity(two_sound);

            }
        });

        prevoius_three=(Button)findViewById(R.id.songkha_two_previous);
        prevoius_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaTwo.this, SongkhaOne.class);
                 startActivity(two_sound);


            }
        });

    }


}
