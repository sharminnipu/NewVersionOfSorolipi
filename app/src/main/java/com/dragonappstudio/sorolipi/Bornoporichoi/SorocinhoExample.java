package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.CountDownTimer;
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

public class SorocinhoExample extends AppCompatActivity {


    Button soro_exam_Home,soro_exam_Close,repeat_soro_example;

    ImageView Soroborno_exam_Board;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    Button soro_Button_aa,soro_Button_bb,soro_Button_cc,soro_Button_dd,soro_Button_ee,soro_Button_ff,soro_Button_gg,
            soro_Button_hh,soro_Button_ii,soro_Button_jj;

    int  Sorochinho_exam_BG[]={R.drawable.soro_exam_a,R.drawable.soro_exam_b,R.drawable.soro_exam_c,R.drawable.soro_exam_d,R.drawable.soro_exam_e,
            R.drawable.soro_exam_f,R.drawable.soro_exam_g,R.drawable.soro_exam_h, R.drawable.soro_exam_i,R.drawable.soro_exam_j};


    int sorochinho_exam_sound[]={R.raw.soro_exam_sound_a,R.raw.soro_exam_sound_b,R.raw.soro_exam_sound_c,R.raw.soro_exam_sound_d,R.raw.soro_exam_sound_e,R.raw.soro_exam_sound_f,R.raw.soro_exam_sound_g,
            R.raw.soro_exam_sound_h,R.raw.soro_exam_sound_i,R.raw.soro_exam_sound_j};

    Animation zoom_soroExample_ani;

    CountDownTimer countDownTimer_four;
    boolean isRunning=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sorocinho_example);


        zoom_soroExample_ani = AnimationUtils.loadAnimation(this, R.anim.bounce);
        Soroborno_exam_Board = (ImageView)findViewById(R.id.sorocinho_exam_board);

        repeat_soro_example=(Button)findViewById(R.id.repeat_sorochinho_example);
      /*  repeat_soro_example.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[0]);
                startService(service_sound);

            }
        }); */




        soro_exam_Home = (Button)findViewById(R.id.soro_exam_home);
        soro_exam_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(SorocinhoExample.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(SorocinhoExample.this,SoundService.class));
            }
        });

        soro_exam_Close = (Button)findViewById(R.id.soro_exam_close);
        soro_exam_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
             //   Intent alphabet = new Intent(SorocinhoExample.this, Borno_porichoi.class);
             //   startActivity(alphabet);

                finish();
                stopService(new Intent(SorocinhoExample.this,SoundService.class));
            }
        });

        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.sorochinho_exam_sound);
        startService(service_sound);




        soro_Button_aa=(Button)findViewById(R.id.soro_button_aa);
        soro_Button_aa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[0]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[0]);
                startService(service_sound);

                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[0]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_bb=(Button)findViewById(R.id.soro_button_bb);
        soro_Button_bb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[1]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[1]);
                startService(service_sound);


                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[1]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_cc=(Button)findViewById(R.id.soro_button_cc);
        soro_Button_cc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[2]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[2]);
                startService(service_sound);

                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[2]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_dd=(Button)findViewById(R.id.soro_button_dd);
        soro_Button_dd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[3]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[3]);
                startService(service_sound);

                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[3]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_ee=(Button)findViewById(R.id.soro_button_ee);
        soro_Button_ee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[4]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[4]);
                startService(service_sound);


                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[4]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_ff=(Button)findViewById(R.id.soro_button_ff);
        soro_Button_ff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[5]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[5]);
                startService(service_sound);

                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[5]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_gg=(Button)findViewById(R.id.soro_button_gg);
        soro_Button_gg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[6]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[6]);
                startService(service_sound);

                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[6]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_hh=(Button)findViewById(R.id.soro_button_hh);
        soro_Button_hh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[7]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[7]);
                startService(service_sound);

                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[7]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_ii=(Button)findViewById(R.id.soro_button_ii);
        soro_Button_ii.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[8]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this,SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[8]);
                startService(service_sound);

                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[8]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_jj=(Button)findViewById(R.id.soro_button_jj);
        soro_Button_jj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_exam_Board.setImageResource(Sorochinho_exam_BG[9]);
                Soroborno_exam_Board.startAnimation(zoom_soroExample_ani);
                Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_exam_sound[9]);
                startService(service_sound);

                repeat_soro_example.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(SorocinhoExample.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_exam_sound[9]);
                        startService(service_sound);

                    }
                });

            }
        });
    }

}
