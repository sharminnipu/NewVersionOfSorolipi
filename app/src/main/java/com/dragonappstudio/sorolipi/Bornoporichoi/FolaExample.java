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

public class FolaExample extends AppCompatActivity {


    Button fola_exam_Home,fola_exam_Close,repeat_fola_exam;

    ImageView fola_exam_Board;

    Button fola_Button_aa,fola_Button_bb,fola_Button_cc,fola_Button_dd,fola_Button_ee,fola_Button_ff,fola_Button_gg,fola_Button_hh;

    int  fola_exam_BG[]={R.drawable.fola_exam_a,R.drawable.fola_exam_b,R.drawable.fola_exam_c,R.drawable.fola_exam_d,R.drawable.fola_exam_e,
            R.drawable.fola_exam_f,R.drawable.fola_exam_g,R.drawable.fola_exam_h};

    int fola_exam_sound[]={R.raw.fola_exam_sound_a,R.raw.fola_exam_sound_b,R.raw.fola_exam_sound_c,R.raw.fola_exam_sound_d,R.raw.fola_exam_sound_e,R.raw.fola_exam_sound_f,R.raw.fola_exam_sound_g,
            R.raw.fola_exam_sound_h};

    Animation zoom_fola_exam_ani;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fola_example);


        zoom_fola_exam_ani = AnimationUtils.loadAnimation(this, R.anim.bounce);

        repeat_fola_exam=(Button)findViewById(R.id.fola_exam_repeat);



        fola_exam_Home = (Button)findViewById(R.id.fola_exam_home);
        fola_exam_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(FolaExample.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(FolaExample.this,SoundService.class));
            }
        });

        fola_exam_Close = (Button)findViewById(R.id.fola_exam_close);
        fola_exam_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              //  Intent alphabet = new Intent(FolaExample.this, Borno_porichoi.class);
               // startActivity(alphabet);
                finish();
                stopService(new Intent(FolaExample.this,SoundService.class));
            }
        });

        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.fola_exam_sound);
        startService(service_sound);

        fola_exam_Board = (ImageView)findViewById(R.id.fola_exam_board);

        fola_Button_aa=(Button)findViewById(R.id.fola_button_aa);
        fola_Button_aa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_exam_Board.setImageResource(fola_exam_BG[0]);
                fola_exam_Board.startAnimation(zoom_fola_exam_ani);
                repeat_fola_exam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                        service_sound.putExtra("sound",fola_exam_sound[0]);
                        startService(service_sound);

                    }
                });
                Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                service_sound.putExtra("sound",fola_exam_sound[0]);
                startService(service_sound);

            }
        });

        fola_Button_bb=(Button)findViewById(R.id.fola_button_bb);
        fola_Button_bb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_exam_Board.setImageResource(fola_exam_BG[1]);
                Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                service_sound.putExtra("sound",fola_exam_sound[1]);
                startService(service_sound);

                fola_exam_Board.startAnimation(zoom_fola_exam_ani);
                repeat_fola_exam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                        service_sound.putExtra("sound",fola_exam_sound[1]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_cc=(Button)findViewById(R.id.fola_button_cc);
        fola_Button_cc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_exam_Board.setImageResource(fola_exam_BG[2]);
                Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                service_sound.putExtra("sound",fola_exam_sound[2]);
                startService(service_sound);

                fola_exam_Board.startAnimation(zoom_fola_exam_ani);
                repeat_fola_exam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                        service_sound.putExtra("sound",fola_exam_sound[2]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_dd=(Button)findViewById(R.id.fola_button_dd);
        fola_Button_dd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_exam_Board.setImageResource(fola_exam_BG[3]);
                Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                service_sound.putExtra("sound",fola_exam_sound[3]);
                startService(service_sound);


                fola_exam_Board.startAnimation(zoom_fola_exam_ani);
                repeat_fola_exam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                        service_sound.putExtra("sound",fola_exam_sound[3]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_ee=(Button)findViewById(R.id.fola_button_ee);
        fola_Button_ee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_exam_Board.setImageResource(fola_exam_BG[4]);
                Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                service_sound.putExtra("sound",fola_exam_sound[4]);
                startService(service_sound);

                fola_exam_Board.startAnimation(zoom_fola_exam_ani);
                repeat_fola_exam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                        service_sound.putExtra("sound",fola_exam_sound[4]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_ff=(Button)findViewById(R.id.fola_button_ff);
        fola_Button_ff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_exam_Board.setImageResource(fola_exam_BG[5]);
                Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                service_sound.putExtra("sound",fola_exam_sound[5]);
                startService(service_sound);

                fola_exam_Board.startAnimation(zoom_fola_exam_ani);
                repeat_fola_exam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                        service_sound.putExtra("sound",fola_exam_sound[5]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_gg=(Button)findViewById(R.id.fola_button_gg);
        fola_Button_gg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_exam_Board.setImageResource(fola_exam_BG[6]);
                Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                service_sound.putExtra("sound",fola_exam_sound[6]);
                startService(service_sound);

                fola_exam_Board.startAnimation(zoom_fola_exam_ani);
                repeat_fola_exam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                        service_sound.putExtra("sound",fola_exam_sound[6]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_hh=(Button)findViewById(R.id.fola_button_hh);
        fola_Button_hh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_exam_Board.setImageResource(fola_exam_BG[7]);
                Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                service_sound.putExtra("sound",fola_exam_sound[7]);
                startService(service_sound);

                fola_exam_Board.startAnimation(zoom_fola_exam_ani);
                repeat_fola_exam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(FolaExample.this, SoundService.class);
                        service_sound.putExtra("sound",fola_exam_sound[7]);
                        startService(service_sound);

                    }
                });

            }
        });
    }

}

