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

public class SongkhaSix extends AppCompatActivity {

    Button next_seven,prevoius_seven,home_seven,close_seven,repeat_seven;
    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    Animation zoom_ani_sonkha_seven;
    ImageView objectTwenty_two,objectTwenty_three,oobjectTwenty_four,objectTwenty_five,objectTwenty_six,objectTwenty_seven,objectTwenty_eight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_six);



        zoom_ani_sonkha_seven= AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectTwenty_two=(ImageView)findViewById(R.id.object_twenty_one);
        objectTwenty_two.startAnimation(zoom_ani_sonkha_seven);
        objectTwenty_three=(ImageView)findViewById(R.id.object_twenty_two);
        objectTwenty_three.startAnimation(zoom_ani_sonkha_seven);
        oobjectTwenty_four=(ImageView)findViewById(R.id.object_twenty_three);
        oobjectTwenty_four.startAnimation(zoom_ani_sonkha_seven);
        objectTwenty_five=(ImageView)findViewById(R.id.object_twenty_four);
        objectTwenty_five.startAnimation(zoom_ani_sonkha_seven);
        objectTwenty_six=(ImageView)findViewById(R.id.object_twenty_five);
        objectTwenty_six.startAnimation(zoom_ani_sonkha_seven);
        objectTwenty_seven=(ImageView)findViewById(R.id.object_twenty_six);
        objectTwenty_seven.startAnimation(zoom_ani_sonkha_seven);
        objectTwenty_eight=(ImageView)findViewById(R.id.object_twenty_seven);
        objectTwenty_eight.startAnimation(zoom_ani_sonkha_seven);


        repeat_seven=(Button)findViewById(R.id.repeat_songkha_seven);
        repeat_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaSix.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_g);
                startService(one_sound);
            }
        });




        Intent one_sound=new Intent(SongkhaSix.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_g);
        startService(one_sound);



        home_seven=(Button)findViewById(R.id.songkha_six_home);
        home_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaSix.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaSix.this,SoundService.class));

            }
        });


        close_seven=(Button)findViewById(R.id.songkha_six_close);
        close_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaSix.this, SonkhaShikkha.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaSix.this,SoundService.class));

            }
        });



        next_seven=(Button)findViewById(R.id.songkha_six_next);
        next_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaSix.this, SongkhaSeven.class);
                startActivity(two_sound);

            }
        });

        prevoius_seven=(Button)findViewById(R.id.songkha_six_previous);
        prevoius_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaSix.this, SongkhaFive.class);
                startActivity(two_sound);


            }
        });

    }

}



