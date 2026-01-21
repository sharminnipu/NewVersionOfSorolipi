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

public class SongkhaSeven extends AppCompatActivity {


    Button next_eight,prevoius_eight,home_eight,close_eight,repeat_eight;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    Animation zoom_ani_sonkha_eight;
    ImageView objectTwenty_nine,objectThirty,oobjectThirty_one,objectThirty_two,objectThirty_three,
            objectThirty_four,objectThirty_five,objectThirty_six;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_seven);



        zoom_ani_sonkha_eight = AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectTwenty_nine=(ImageView)findViewById(R.id.object_twenty_eight);
        objectTwenty_nine.startAnimation(zoom_ani_sonkha_eight);
        objectThirty=(ImageView)findViewById(R.id.object_twenty_nine);
        objectThirty.startAnimation(zoom_ani_sonkha_eight);
        oobjectThirty_one=(ImageView)findViewById(R.id.object_thirty);
        oobjectThirty_one.startAnimation(zoom_ani_sonkha_eight);
        objectThirty_two=(ImageView)findViewById(R.id.object_thirty_one);
        objectThirty_two.startAnimation(zoom_ani_sonkha_eight);
        objectThirty_three=(ImageView)findViewById(R.id.object_thirty_two);
        objectThirty_three.startAnimation(zoom_ani_sonkha_eight);
        objectThirty_four=(ImageView)findViewById(R.id.object_thirty_three);
        objectThirty_four.startAnimation(zoom_ani_sonkha_eight);
        objectThirty_five=(ImageView)findViewById(R.id.object_thirty_four);
        objectThirty_five.startAnimation(zoom_ani_sonkha_eight);
        objectThirty_six=(ImageView)findViewById(R.id.object_thirty_five);
        objectThirty_six.startAnimation(zoom_ani_sonkha_eight);


        repeat_eight=(Button)findViewById(R.id.repeat_songkha_eight);
        repeat_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaSeven.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_h);
                startService(one_sound);
            }
        });




        Intent one_sound=new Intent(SongkhaSeven.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_h);
        startService(one_sound);



        home_eight=(Button)findViewById(R.id.songkha_seven_home);
        home_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaSeven.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaSeven.this,SoundService.class));

            }
        });


        close_eight=(Button)findViewById(R.id.songkha_seven_close);
        close_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaSeven.this, SonkhaShikkha.class);
                startActivity(two_sound);


                stopService(new Intent(SongkhaSeven.this,SoundService.class));

            }
        });



        next_eight=(Button)findViewById(R.id.songkha_seven_next);
        next_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaSeven.this, SongkhaEight.class);
                startActivity(two_sound);

            }
        });

        prevoius_eight=(Button)findViewById(R.id.songkha_seven_previous);
        prevoius_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaSeven.this, SongkhaSix.class);
                startActivity(two_sound);


            }
        });

    }

}
