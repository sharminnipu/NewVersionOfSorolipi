package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.Intent;
import android.media.MediaPlayer;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;


import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;



public class SonkhaShikkha extends AppCompatActivity {

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    Button one_btn,two_btn,three_btn,four_btn,five_btn,six_btn,seven_btn,eight_btn,nine_btn,ten_btn;

    Button songkha_Home,songkha_Close;


    Button close_chora,repeat_chora;

    //InterstitialAd mInterstitialAd;

    Button one_next,two_next,three_next,four_next,five_next,six_next,seven_next,eight_next,nine_next,ten_next,chora_btn;

    int songkha_sound[]={R.raw.number_a,R.raw.number_b,R.raw.number_c,R.raw.number_d,R.raw.number_e,
            R.raw.number_f,R.raw.number_g,R.raw.number_h,R.raw.number_i,R.raw.number_j};

    int songkha_count=0;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sonkha_shikkha);

      //  mInterstitialAd = new InterstitialAd(this);




        songkha_Home = (Button)findViewById(R.id.songkha_home);
        songkha_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(SonkhaShikkha.this, MainActivity.class);
                startActivity(alphabet);
            }
        });

        songkha_Close = (Button)findViewById(R.id.songkha_close);
        songkha_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                Intent alphabet = new Intent(SonkhaShikkha.this, Borno_porichoi.class);
                startActivity(alphabet);
                stopService(new Intent(SonkhaShikkha.this,SoundService.class));
            }
        });


        one_btn=(Button)findViewById(R.id.one);
        one_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_layout = new Intent(SonkhaShikkha.this, SongkhaStrat.class);
                startActivity(one_layout);
               // setContentView(R.layout.songkha_one);

            }
        });

        two_btn=(Button)findViewById(R.id.two);
        two_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent one_layout = new Intent(SonkhaShikkha.this, SongkhaOne.class);
                startActivity(one_layout);
            }
        });
        three_btn=(Button)findViewById(R.id.three);
        three_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaTwo.class);
                startActivity(one_layout);

            }
        });

        four_btn=(Button)findViewById(R.id.four);
        four_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaThree.class);
                startActivity(one_layout);

            }
        });
        five_btn=(Button)findViewById(R.id.five);
        five_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                        Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaFour.class);
                        startActivity(one_layout);

            }
        });
        six_btn=(Button)findViewById(R.id.six);
        six_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaFive.class);
                startActivity(one_layout);

                        }
        });

        seven_btn=(Button)findViewById(R.id.seven);
        seven_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                        Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaSix.class);
                        startActivity(one_layout);
            }
        });
        eight_btn=(Button)findViewById(R.id.eight);
        eight_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaSeven.class);
                startActivity(one_layout);
            }
        });
        nine_btn=(Button)findViewById(R.id.nine);
        nine_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaEight.class);
                startActivity(one_layout);

            }
        });
        ten_btn=(Button)findViewById(R.id.ten);
        ten_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaNine.class);
                startActivity(one_layout);

            }
        });

        chora_btn=(Button)findViewById(R.id.chora_btn);
        chora_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent one_layout=new Intent(SonkhaShikkha.this, SongkhaChora.class);
                startActivity(one_layout);
            }
        });
    }


}

