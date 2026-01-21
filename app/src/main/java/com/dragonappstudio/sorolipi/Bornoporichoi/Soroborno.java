package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.CountDownTimer;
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


public class Soroborno extends AppCompatActivity {
    ImageView Background_img,Letter;
    Button Next,Previous,soroborno_Home,soroborno_Close,repeat_soro;


    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    int  imageBG[]={R.drawable.bg_a,R.drawable.bg_b,R.drawable.bg_c,R.drawable.bg_d,R.drawable.bg_e,R.drawable.bg_f,R.drawable.bg_g,R.drawable.bg_h,
            R.drawable.bg_i,R.drawable.bg_j,R.drawable.bg_k};

    int imageLetter[]={R.drawable.read_a,R.drawable.read_b,R.drawable.read_c,R.drawable.read_d,R.drawable.read_e,R.drawable.read_f,R.drawable.read_g,R.drawable.read_h,
            R.drawable.read_i,R.drawable.read_j,R.drawable.read_k};

    int sound[]={R.raw.soro_a,R.raw.soro_b,R.raw.soro_c,R.raw.soro_d,R.raw.soro_e,R.raw.soro_f,R.raw.soro_g,R.raw.soro_h,R.raw.soro_i,R.raw.soro_j,R.raw.soro_k};
    int i=0;

    Animation pulse_ani;

    CountDownTimer countDownTimer;

  //  InterstitialAd mInterstitialAd;

    boolean  isRunning=false;


    AlertDialog.Builder alertDialogBuilder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soroborno);

       // mInterstitialAd = new InterstitialAd(this);



        alertDialogBuilder = new AlertDialog.Builder(this);


        Background_img =(ImageView)findViewById(R.id.main_bg);
        Letter =(ImageView) findViewById(R.id.letter);
        Next = (Button)findViewById(R.id.next);
        Previous = (Button)findViewById(R.id.previous);
        repeat_soro=(Button)findViewById(R.id.soro_repeat);
       /* repeat_soro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent service_sound=new Intent(Soroborno.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.soroborno_sound);
                startService(service_sound);

            }
        });  */


        pulse_ani = AnimationUtils.loadAnimation(this, R.anim.bounce);


        Background_img.setImageResource(imageBG[i]);
        Letter.setImageResource(imageLetter[i]);

        Intent service_sound=new Intent(Soroborno.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.soroborno_sound);
        startService(service_sound);

       countDownTimer= new CountDownTimer(12000,1000) {
            @Override
            public void onTick(long l) {

                isRunning=true;


            }

            @Override
            public void onFinish() {
                isRunning=false;

                Intent service_sound=new Intent(Soroborno.this, SoundService.class);
                service_sound.putExtra("sound",sound[i]);
                startService(service_sound);
                Letter.startAnimation(pulse_ani);

                repeat_soro.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno.this, SoundService.class);
                        service_sound.putExtra("sound",sound[i]);
                        startService(service_sound);
                        Letter.startAnimation(pulse_ani);

                    }
                });


            }
        }.start();


        Previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (i > 0) {
                    i--;
                    Background_img.setImageResource(imageBG[i]);
                    Letter.setImageResource(imageLetter[i]);
                    Letter.startAnimation(pulse_ani);
                    Intent service_sound=new Intent(Soroborno.this, SoundService.class);
                    service_sound.putExtra("sound",sound[i]);
                    startService(service_sound);

                    repeat_soro.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Letter.startAnimation(pulse_ani);
                            Intent service_sound=new Intent(Soroborno.this, SoundService.class);
                            service_sound.putExtra("sound",sound[i]);
                            startService(service_sound);

                        }
                    });

                } else {
                    alertDialogBuilder.setTitle("এখান থেকেই শুরু ধন্যবাদ!!");
                    alertDialogBuilder
                            .setMessage("");


                    AlertDialog alertDialog = alertDialogBuilder.create();
                    alertDialog.show();
                }
            }
        });

        Next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (i < imageBG.length - 1) {
                    i++;

                    Background_img.setImageResource(imageBG[i]);
                    Letter.setImageResource(imageLetter[i]);
                    Letter.startAnimation(pulse_ani);
                    Intent service_sound = new Intent(Soroborno.this, SoundService.class);
                    service_sound.putExtra("sound", sound[i]);
                    startService(service_sound);

                    repeat_soro.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Letter.startAnimation(pulse_ani);
                            Intent service_sound=new Intent(Soroborno.this, SoundService.class);
                            service_sound.putExtra("sound",sound[i]);
                            startService(service_sound);

                        }
                    });

                }else {
                    alertDialogBuilder.setTitle("এখানেই শেষ । ধন্যবাদ সাথে থাকার জন্য!!");
                    alertDialogBuilder
                            .setMessage("শুরুর পাতাই যেতে হ্যাঁ ক্লিক করুন!")
                            .setCancelable(false)
                            .setPositiveButton("হ্যাঁ",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {

                                           // startActivity(Soroborno.this,);

                                            startActivity(new Intent(Soroborno.this,MainActivity.class));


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
            }
        });

        soroborno_Home = (Button)findViewById(R.id.soroborno_home);
        soroborno_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (countDownTimer!=null){
                    countDownTimer.cancel();
                }
                Intent alphabet = new Intent(Soroborno.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(Soroborno.this,SoundService.class));
            }
        });

        soroborno_Close = (Button)findViewById(R.id.soroborno_close);
        soroborno_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (countDownTimer!=null){
                    countDownTimer.cancel();
                }
                    Intent alphabet = new Intent(Soroborno.this, Borno_porichoi.class);
                    startActivity(alphabet);
                    stopService(new Intent(Soroborno.this, SoundService.class));

            }
        });


    }



}
