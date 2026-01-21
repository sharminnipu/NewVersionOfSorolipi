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

public class SongkhaStrat extends AppCompatActivity {

    Button songkha_one_close,songkha_home_one,one_next,one_previous,repeat_sonkha_one;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    ImageView object_img;

    Animation zoom_ani_sonkha;

    AlertDialog.Builder alertDialogBuilder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_strat);




        alertDialogBuilder = new AlertDialog.Builder(this);

        zoom_ani_sonkha = AnimationUtils.loadAnimation(this, R.anim.bounce);


        one_next=(Button)findViewById(R.id.songkha_next);
        one_previous=(Button)findViewById(R.id.songkha_previous);
        repeat_sonkha_one=(Button)findViewById(R.id.repeat_songkha_one);
        repeat_sonkha_one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent service_sound=new Intent(SongkhaStrat.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.number_a);
                startService(service_sound);
            }
        });
        songkha_one_close=(Button)findViewById(R.id.songkha_close_one);
        songkha_home_one=(Button)findViewById(R.id.songkha_home_one);
        songkha_home_one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_layout=new Intent(SongkhaStrat.this, MainActivity.class);
                startActivity(one_layout);
                stopService(new Intent(SongkhaStrat.this,SoundService.class));

            }
        });
        songkha_one_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_layout=new Intent(SongkhaStrat.this, SonkhaShikkha.class);
                startActivity(one_layout);
                // setContentView(R.layout.activity_sonkha_shikkha);
                stopService(new Intent(SongkhaStrat.this,SoundService.class));
            }
        });

        object_img=(ImageView)findViewById(R.id.imageView);
        object_img.startAnimation(zoom_ani_sonkha);
        one_next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent one_layout=new Intent(SongkhaStrat.this, SongkhaOne.class);
                startActivity(one_layout);
                stopService(new Intent(SongkhaStrat.this,SoundService.class));
            }
        });

        one_previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                alertDialogBuilder.setTitle("এখানে থেকেই শুরু ধন্যবাদ!!");
                alertDialogBuilder
                        .setMessage("");


                AlertDialog alertDialog = alertDialogBuilder.create();
                alertDialog.show();

            }
        });
        Intent service_sound=new Intent(SongkhaStrat.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.number_a);
        startService(service_sound);
    }

}
