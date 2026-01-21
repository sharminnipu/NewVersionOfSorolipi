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

public class SorochinnoActivity extends AppCompatActivity {

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;
    ImageView Soroborno_Board;

    Button soro_Button_a,soro_Button_b,soro_Button_c,soro_Button_d,soro_Button_e,soro_Button_f,soro_Button_g,
            soro_Button_h,soro_Button_i,soro_Button_j;

    Button soro_Home,soro_Close,sorochinho_repeat;

    int  Sorochinho_BG[]={R.drawable.soro_a,R.drawable.soro_b,R.drawable.soro_c,R.drawable.soro_d,R.drawable.soro_e,
            R.drawable.soro_f,R.drawable.soro_g,R.drawable.soro_h, R.drawable.soro_i,R.drawable.soro_j};

    int sorochinho_sound[]={R.raw.soro_sound_a,R.raw.soro_sound_b,R.raw.soro_sound_c,R.raw.soro_sound_d,R.raw.soro_sound_e,R.raw.soro_sound_f,R.raw.soro_sound_g,
            R.raw.soro_sound_h,R.raw.soro_sound_i,R.raw.soro_sound_j};


    Animation zoom_sorochinho_ani;

    CountDownTimer countDownTimer_three;
    boolean  isRunning=false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sorochinno);


        Soroborno_Board = (ImageView)findViewById(R.id.sorocinho_board);


        sorochinho_repeat=(Button)findViewById(R.id.repeat_sorochinho);

        zoom_sorochinho_ani = AnimationUtils.loadAnimation(this, R.anim.bounce);


        soro_Home = (Button)findViewById(R.id.sorocinho_home);
        soro_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(SorochinnoActivity.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(SorochinnoActivity.this,SoundService.class));
            }
        });

        soro_Close = (Button)findViewById(R.id.sorocinho_close);
        soro_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               // Intent alphabet = new Intent(SorochinnoActivity.this, Borno_porichoi.class);
               // startActivity(alphabet);
                finish();
                stopService(new Intent(SorochinnoActivity.this,SoundService.class));
            }
        });

        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.sorochinho_sound);
        startService(service_sound);


        soro_Button_a=(Button)findViewById(R.id.soro_button_a);
        soro_Button_a.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[0]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[0]);
                startService(service_sound);

                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[0]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_b=(Button)findViewById(R.id.soro_button_b);
        soro_Button_b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[1]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[1]);
                startService(service_sound);

                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[1]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_c=(Button)findViewById(R.id.soro_button_c);
        soro_Button_c.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[2]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[2]);
                startService(service_sound);


                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[2]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_d=(Button)findViewById(R.id.soro_button_d);
        soro_Button_d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[3]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[3]);
                startService(service_sound);


                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[3]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_e=(Button)findViewById(R.id.soro_button_e);
        soro_Button_e.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[4]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[4]);
                startService(service_sound);

                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[4]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_f=(Button)findViewById(R.id.soro_button_f);
        soro_Button_f.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[5]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[5]);
                startService(service_sound);


                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[5]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_g=(Button)findViewById(R.id.soro_button_g);
        soro_Button_g.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[6]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[6]);
                startService(service_sound);

                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[6]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_h=(Button)findViewById(R.id.soro_button_h);
        soro_Button_h.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[7]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[7]);
                startService(service_sound);

                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[7]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_i=(Button)findViewById(R.id.soro_button_i);
        soro_Button_i.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[8]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[8]);
                startService(service_sound);

                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[8]);
                        startService(service_sound);

                    }
                });

            }
        });

        soro_Button_j=(Button)findViewById(R.id.soro_button_j);
        soro_Button_j.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Soroborno_Board.setImageResource(Sorochinho_BG[9]);
                Soroborno_Board.startAnimation(zoom_sorochinho_ani);
                Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                service_sound.putExtra("sound",sorochinho_sound[9]);
                startService(service_sound);

                sorochinho_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(SorochinnoActivity.this, SoundService.class);
                        service_sound.putExtra("sound",sorochinho_sound[9]);
                        startService(service_sound);

                    }
                });

            }
        });
    }


}
