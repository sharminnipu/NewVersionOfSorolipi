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

public class SongkhaFive extends AppCompatActivity {

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    Button next_six,prevoius_six,home_six,close_six,repeat_six;

    Animation zoom_ani_sonkha_six;
    ImageView objectSixteen,objectSeventeen,objectEighteen,objectNineteen,objectTwenty,objectTwenty_one;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_five);



        zoom_ani_sonkha_six = AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectSixteen=(ImageView)findViewById(R.id.object_fifteen);
        objectSixteen.startAnimation(zoom_ani_sonkha_six);
        objectSeventeen=(ImageView)findViewById(R.id.object_sixteen);
        objectSeventeen.startAnimation(zoom_ani_sonkha_six);
        objectEighteen=(ImageView)findViewById(R.id.object_seventeen);
        objectEighteen.startAnimation(zoom_ani_sonkha_six);
        objectNineteen=(ImageView)findViewById(R.id.object_eighteen);
        objectNineteen.startAnimation(zoom_ani_sonkha_six);
        objectTwenty=(ImageView)findViewById(R.id.object_nineteen);
        objectTwenty.startAnimation(zoom_ani_sonkha_six);
        objectTwenty_one=(ImageView)findViewById(R.id.object_twenty);
        objectTwenty_one.startAnimation(zoom_ani_sonkha_six);


        repeat_six=(Button)findViewById(R.id.repeat_songkha_six);
        repeat_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaFive.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_f);
                startService(one_sound);
            }
        });



        Intent one_sound=new Intent(SongkhaFive.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_f);
        startService(one_sound);



        home_six=(Button)findViewById(R.id.songkha_five_home);
        home_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaFive.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaFive.this,SoundService.class));


            }
        });


        close_six=(Button)findViewById(R.id.songkha_five_close);
        close_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaFive.this, SonkhaShikkha.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaFive.this,SoundService.class));

            }
        });



        next_six=(Button)findViewById(R.id.songkha_five_next);
        next_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaFive.this, SongkhaSix.class);
                startActivity(two_sound);

            }
        });

        prevoius_six=(Button)findViewById(R.id.songkha_five_previous);
        prevoius_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaFive.this, SongkhaFour.class);
                startActivity(two_sound);


            }
        });

    }


}
