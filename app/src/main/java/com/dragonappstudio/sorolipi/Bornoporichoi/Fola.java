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

public class Fola extends AppCompatActivity {


    ImageView fola_Board;



    Button fola_Button_a,fola_Button_b,fola_Button_c,fola_Button_d,fola_Button_e,fola_Button_f,fola_Button_g,fola_Button_h;

    Button fola_Home,fola_Close,repeat_fola;

    int  fola_BG[]={R.drawable.fola_a,R.drawable.fola_b,R.drawable.fola_c,R.drawable.fola_d,R.drawable.fola_e,
            R.drawable.fola_f,R.drawable.fola_g,R.drawable.fola_h};

    int fola_sound[]={R.raw.fola_sound_a,R.raw.fola_sound_b,R.raw.fola_sound_c,R.raw.fola_sound_d,R.raw.fola_sound_e,R.raw.fola_sound_f,R.raw.fola_sound_g,
            R.raw.fola_sound_h};

    Animation zoom_fola_ani;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fola);


        zoom_fola_ani = AnimationUtils.loadAnimation(this, R.anim.bounce);

        repeat_fola=(Button)findViewById(R.id.fola_repeat);


        fola_Home = (Button)findViewById(R.id.fola_home);
        fola_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(Fola.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(Fola.this,SoundService.class));

            }
        });

        fola_Close = (Button)findViewById(R.id.fola_close);
        fola_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
                stopService(new Intent(Fola.this,SoundService.class));
            }
        });

        Intent service_sound=new Intent(Fola.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.fola_sound);
        startService(service_sound);

        fola_Board = (ImageView)findViewById(R.id.fola_board);

        fola_Button_a=(Button)findViewById(R.id.fola_button_a);
        fola_Button_a.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_Board.setImageResource(fola_BG[0]);
                fola_Board.startAnimation(zoom_fola_ani);
                repeat_fola.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Fola.this, SoundService.class);
                        service_sound.putExtra("sound",fola_sound[0]);
                        startService(service_sound);

                    }
                });
                Intent service_sound=new Intent(Fola.this, SoundService.class);
                service_sound.putExtra("sound",fola_sound[0]);
                startService(service_sound);

            }
        });

        fola_Button_b=(Button)findViewById(R.id.fola_button_b);
        fola_Button_b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_Board.setImageResource(fola_BG[1]);

                fola_Board.startAnimation(zoom_fola_ani);
                repeat_fola.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Fola.this, SoundService.class);
                        service_sound.putExtra("sound",fola_sound[1]);
                        startService(service_sound);

                    }
                });
                Intent service_sound=new Intent(Fola.this, SoundService.class);
                service_sound.putExtra("sound",fola_sound[1]);
                startService(service_sound);

            }
        });

        fola_Button_c=(Button)findViewById(R.id.fola_button_c);
        fola_Button_c.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_Board.setImageResource(fola_BG[2]);
                Intent service_sound=new Intent(Fola.this, SoundService.class);
                service_sound.putExtra("sound",fola_sound[2]);
                startService(service_sound);
                fola_Board.startAnimation(zoom_fola_ani);
                repeat_fola.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Fola.this, SoundService.class);
                        service_sound.putExtra("sound",fola_sound[2]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_d=(Button)findViewById(R.id.fola_button_d);
        fola_Button_d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_Board.setImageResource(fola_BG[3]);
                Intent service_sound=new Intent(Fola.this, SoundService.class);
                service_sound.putExtra("sound",fola_sound[3]);
                startService(service_sound);


                fola_Board.startAnimation(zoom_fola_ani);
                repeat_fola.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Fola.this, SoundService.class);
                        service_sound.putExtra("sound",fola_sound[3]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_e=(Button)findViewById(R.id.fola_button_e);
        fola_Button_e.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_Board.setImageResource(fola_BG[4]);
                Intent service_sound=new Intent(Fola.this, SoundService.class);
                service_sound.putExtra("sound",fola_sound[4]);
                startService(service_sound);


                fola_Board.startAnimation(zoom_fola_ani);
                repeat_fola.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Fola.this, SoundService.class);
                        service_sound.putExtra("sound",fola_sound[4]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_f=(Button)findViewById(R.id.fola_button_f);
        fola_Button_f.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_Board.setImageResource(fola_BG[5]);
                Intent service_sound=new Intent(Fola.this, SoundService.class);
                service_sound.putExtra("sound",fola_sound[5]);
                startService(service_sound);

                fola_Board.startAnimation(zoom_fola_ani);
                repeat_fola.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Fola.this, SoundService.class);
                        service_sound.putExtra("sound",fola_sound[5]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_g=(Button)findViewById(R.id.fola_button_g);
        fola_Button_g.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_Board.setImageResource(fola_BG[6]);
                Intent service_sound=new Intent(Fola.this, SoundService.class);
                service_sound.putExtra("sound",fola_sound[6]);
                startService(service_sound);

                fola_Board.startAnimation(zoom_fola_ani);
                repeat_fola.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Fola.this, SoundService.class);
                        service_sound.putExtra("sound",fola_sound[6]);
                        startService(service_sound);

                    }
                });

            }
        });

        fola_Button_h=(Button)findViewById(R.id.fola_button_h);
        fola_Button_h.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                fola_Board.setImageResource(fola_BG[7]);
                Intent service_sound=new Intent(Fola.this, SoundService.class);
                service_sound.putExtra("sound",fola_sound[7]);
                startService(service_sound);


                fola_Board.startAnimation(zoom_fola_ani);
                repeat_fola.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Fola.this, SoundService.class);
                        service_sound.putExtra("sound",fola_sound[7]);
                        startService(service_sound);

                    }
                });

            }
        });


    }


}