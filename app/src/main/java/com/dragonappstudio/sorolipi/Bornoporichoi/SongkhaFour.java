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

public class SongkhaFour extends AppCompatActivity {

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    Button next_five,prevoius_five,home_five,close_five,repeat_five;

    Animation zoom_ani_sonkha_four;
    ImageView objectEleven,objectTwelve,objectthirdteen,objectfourteen,getObjectFifteen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_four);

        zoom_ani_sonkha_four = AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectEleven=(ImageView)findViewById(R.id.object_ten);
        objectEleven.startAnimation(zoom_ani_sonkha_four);
        objectTwelve=(ImageView)findViewById(R.id.object_eleven);
        objectTwelve.startAnimation(zoom_ani_sonkha_four);
        objectthirdteen=(ImageView)findViewById(R.id.object_twelve);
        objectthirdteen.startAnimation(zoom_ani_sonkha_four);
        objectfourteen=(ImageView)findViewById(R.id.object_thirteen);
        objectfourteen.startAnimation(zoom_ani_sonkha_four);
        getObjectFifteen=(ImageView)findViewById(R.id.object_fourteen);
        getObjectFifteen.startAnimation(zoom_ani_sonkha_four);


        repeat_five=(Button)findViewById(R.id.repeat_songkha_five);
        repeat_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaFour.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_e);
                startService(one_sound);
            }
        });

        Intent one_sound=new Intent(SongkhaFour.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_e);
        startService(one_sound);




        home_five=(Button)findViewById(R.id.songkha_four_home);
        home_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaFour.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaFour.this,SoundService.class));

            }
        });


        close_five=(Button)findViewById(R.id.songkha_four_close);
        close_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaFour.this, SonkhaShikkha.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaFour.this,SoundService.class));

            }
        });



        next_five=(Button)findViewById(R.id.songkha_four_next);
        next_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaFour.this, SongkhaFive.class);
                startActivity(two_sound);

            }
        });

        prevoius_five=(Button)findViewById(R.id.songkha_four_previous);
        prevoius_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaFour.this, SongkhaThree.class);
                startActivity(two_sound);


            }
        });

    }

}
