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

public class SongkhaThree extends AppCompatActivity {

    Button next_four,prevoius_four,home_four,close_four,repeat_four;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    Animation zoom_ani_sonkha_three;
    ImageView objectSeven,objectEight,objectNine,objectTen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_three);



        zoom_ani_sonkha_three = AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectSeven=(ImageView)findViewById(R.id.object_six);
        objectSeven.startAnimation(zoom_ani_sonkha_three);
        objectEight=(ImageView)findViewById(R.id.object_seven);
        objectEight.startAnimation(zoom_ani_sonkha_three);
        objectNine=(ImageView)findViewById(R.id.object_eight);
        objectNine.startAnimation(zoom_ani_sonkha_three);
        objectTen=(ImageView)findViewById(R.id.object_nine);
        objectTen.startAnimation(zoom_ani_sonkha_three);

        repeat_four=(Button)findViewById(R.id.repeat_songkha_four);
        repeat_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaThree.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_d);
                startService(one_sound);
            }
        });


        Intent one_sound=new Intent(SongkhaThree.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_d);
        startService(one_sound);



        home_four=(Button)findViewById(R.id.songkha_three_home);
        home_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaThree.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaThree.this,SoundService.class));

            }
        });


        close_four=(Button)findViewById(R.id.songkha_three_close);
        close_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaThree.this, SonkhaShikkha.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaThree.this,SoundService.class));

            }
        });



        next_four=(Button)findViewById(R.id.songkha_three_next);
        next_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaThree.this, SongkhaFour.class);
                startActivity(two_sound);

            }
        });

        prevoius_four=(Button)findViewById(R.id.songkha_three_previous);
        prevoius_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaThree.this, SongkhaTwo.class);
                startActivity(two_sound);


            }
        });

    }


}




