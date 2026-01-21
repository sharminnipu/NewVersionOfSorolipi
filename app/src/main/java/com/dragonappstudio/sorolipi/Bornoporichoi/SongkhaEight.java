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

public class SongkhaEight extends AppCompatActivity {


    Button next_nine,prevoius_nine,home_nine,close_nine,repeat_nine;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    Animation zoom_ani_sonkha_nine;
    ImageView objectThirty_seven,objectThirty_eight,oobjectThirty_nine,objectforty,objectforty_one,
            objectforty_two,objectforty_three,objectforty_four,objectforty_five;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_eight);



        zoom_ani_sonkha_nine= AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectThirty_seven=(ImageView)findViewById(R.id.object_thirty_six);
        objectThirty_seven.startAnimation(zoom_ani_sonkha_nine);
        objectThirty_eight=(ImageView)findViewById(R.id.object_thirty_seven);
        objectThirty_eight.startAnimation(zoom_ani_sonkha_nine);
        oobjectThirty_nine=(ImageView)findViewById(R.id.object_thirty_eight);
        oobjectThirty_nine.startAnimation(zoom_ani_sonkha_nine);
        objectforty=(ImageView)findViewById(R.id.object_thirty_nine);
        objectforty.startAnimation(zoom_ani_sonkha_nine);
        objectforty_one=(ImageView)findViewById(R.id.object_forty);
        objectforty_one.startAnimation(zoom_ani_sonkha_nine);
        objectforty_two=(ImageView)findViewById(R.id.object_forty_one);
        objectforty_two.startAnimation(zoom_ani_sonkha_nine);
        objectforty_three=(ImageView)findViewById(R.id.object_forty_two);
        objectforty_three.startAnimation(zoom_ani_sonkha_nine);
        objectforty_four=(ImageView)findViewById(R.id.object_forty_three);
        objectforty_four.startAnimation(zoom_ani_sonkha_nine);
        objectforty_five=(ImageView)findViewById(R.id.object_forty_four);
        objectforty_five.startAnimation(zoom_ani_sonkha_nine);


        repeat_nine=(Button)findViewById(R.id.repeat_songkha_nine);
        repeat_nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaEight.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_i);
                startService(one_sound);
            }
        });






        Intent one_sound=new Intent(SongkhaEight.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_i);
        startService(one_sound);



        home_nine=(Button)findViewById(R.id.songkha_eight_home);
        home_nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaEight.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaEight.this,SoundService.class));

            }
        });


        close_nine=(Button)findViewById(R.id.songkha_eight_close);
        close_nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaEight.this, SonkhaShikkha.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaEight.this,SoundService.class));

            }
        });



        next_nine=(Button)findViewById(R.id.songkha_eight_next);
        next_nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaEight.this, SongkhaNine.class);
                startActivity(two_sound);

            }
        });

        prevoius_nine=(Button)findViewById(R.id.songkha_eight_previous);
        prevoius_nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaEight.this, SongkhaSeven.class);
                startActivity(two_sound);


            }
        });

    }

}
