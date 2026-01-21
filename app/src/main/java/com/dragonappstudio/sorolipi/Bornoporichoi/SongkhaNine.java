package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.DialogInterface;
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
import android.widget.Toast;

import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;

public class SongkhaNine extends AppCompatActivity {

    Button next_ten,prevoius_ten,home_ten,close_ten,repeat_ten;

    AlertDialog.Builder alertDialogBuilder;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    Animation zoom_ani_sonkha_ten;
    ImageView objectforty_six,objectforty_seven,objectforty_eight,objectforty_nine,objectfifty,
            objectfifty_one,objectfifty_two,objectfifty_three,objectfifty_four,objectfifty_five;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_songkha_nine);


        alertDialogBuilder = new AlertDialog.Builder(this);

        zoom_ani_sonkha_ten= AnimationUtils.loadAnimation(this, R.anim.bounce);

        objectforty_six=(ImageView)findViewById(R.id.object_forty_five);
        objectforty_six.startAnimation(zoom_ani_sonkha_ten);
        objectforty_seven=(ImageView)findViewById(R.id.object_forty_six);
        objectforty_seven.startAnimation(zoom_ani_sonkha_ten);
        objectforty_eight=(ImageView)findViewById(R.id.object_forty_seven);
        objectforty_eight.startAnimation(zoom_ani_sonkha_ten);
        objectforty_nine=(ImageView)findViewById(R.id.object_forty_eight);
        objectforty_nine.startAnimation(zoom_ani_sonkha_ten);
        objectfifty=(ImageView)findViewById(R.id.object_forty_nine);
        objectfifty.startAnimation(zoom_ani_sonkha_ten);
        objectfifty_one =(ImageView)findViewById(R.id.object_fifty);
        objectfifty_one.startAnimation(zoom_ani_sonkha_ten);
        objectfifty_two=(ImageView)findViewById(R.id.object_fifty_one);
        objectfifty_two.startAnimation(zoom_ani_sonkha_ten);
        objectfifty_three=(ImageView)findViewById(R.id.object_fifty_two);
        objectfifty_three.startAnimation(zoom_ani_sonkha_ten);
        objectfifty_four =(ImageView)findViewById(R.id.object_fifty_three);
        objectfifty_four.startAnimation(zoom_ani_sonkha_ten);
        objectfifty_five =(ImageView)findViewById(R.id.object_fifty_four);
        objectfifty_five.startAnimation(zoom_ani_sonkha_ten);


        repeat_ten=(Button)findViewById(R.id.repeat_songkha_ten);
        repeat_ten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_sound=new Intent(SongkhaNine.this, SoundService.class);
                one_sound.putExtra("sound",R.raw.number_j);
                startService(one_sound);
            }
        });



        Intent one_sound=new Intent(SongkhaNine.this, SoundService.class);
        one_sound.putExtra("sound",R.raw.number_j);
        startService(one_sound);



        home_ten=(Button)findViewById(R.id.songkha_nine_home);
        home_ten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaNine.this, MainActivity.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaNine.this,SoundService.class));

            }
        });


        close_ten=(Button)findViewById(R.id.songkha_nine_close);
        close_ten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaNine.this, SonkhaShikkha.class);
                startActivity(two_sound);
                stopService(new Intent(SongkhaNine.this,SoundService.class));

            }
        });



        next_ten=(Button)findViewById(R.id.songkha_nine_next);
        next_ten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alertDialogBuilder.setTitle("এখানেই শেষ । ধন্যবাদ সাথে থাকার জন্য!!");
                alertDialogBuilder
                        .setMessage("শুরুর পাতাই যেতে হ্যাঁ ক্লিক করুন!")
                        .setCancelable(false)
                        .setPositiveButton("হ্যাঁ",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {

                                        // startActivity(Soroborno.this,);

                                        startActivity(new Intent(SongkhaNine.this,MainActivity.class));
                                        stopService(new Intent(SongkhaNine.this,SoundService.class));


                                    }
                                })

                        .setNegativeButton("না", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {

                                dialog.cancel();
                            }
                        });
                AlertDialog alertDialog = alertDialogBuilder.create();
                alertDialog.show();

            }
        });

        prevoius_ten=(Button)findViewById(R.id.songkha_nine_previous);
        prevoius_ten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent two_sound=new Intent(SongkhaNine.this, SongkhaEight.class);
                startActivity(two_sound);


            }
        });

    }

}

