package com.dragonappstudio.sorolipi.Mojarchora;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.dragonappstudio.sorolipi.CloseToMojachora;
import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;


public class MojarChoraActivity extends AppCompatActivity {


    ImageView background_img;
    Button next_Kobita, previous_Kobita, home_Koita, close_Kobita,repear_kobita;

    AlertDialog.Builder alertDialogBuilder;

   // InterstitialAd mInterstitialAd;


    pl.droidsonroids.gif.GifImageView image_chora;

    int kobitaBG[] = {R.drawable.kobita_a, R.drawable.kobita_b, R.drawable.kobita_c, R.drawable.kobita_d, R.drawable.kobita_e, R.drawable.kobita_f, R.drawable.kobita_g, R.drawable.kobita_h,
            R.drawable.kobita_i, R.drawable.kobita_j, R.drawable.kobita_k, R.drawable.kobita_l, R.drawable.kobita_m, R.drawable.kobita_n, R.drawable.kobita_o, R.drawable.kobita_p,
            R.drawable.kobita_q, R.drawable.kobita_r, R.drawable.kobita_s, R.drawable.kobita_t, R.drawable.kobita_u, R.drawable.kobita_v,
            R.drawable.kobita_w, R.drawable.kobita_x, R.drawable.kobita_y, R.drawable.kobita_z, R.drawable.kobita_za, R.drawable.kobita_zb,
            R.drawable.kobita_zc, R.drawable.kobita_zd,R.drawable.kobita_ze};

    int chora_Sound[] = {R.raw.chora_a, R.raw.chora_b, R.raw.chora_c, R.raw.chora_d, R.raw.chora_e, R.raw.chora_f, R.raw.chora_g, R.raw.chora_h, R.raw.chora_i,
            R.raw.chora_j, R.raw.chora_k, R.raw.chora_l, R.raw.chora_m, R.raw.chora_n, R.raw.chora_o, R.raw.chora_p, R.raw.chora_q, R.raw.chora_r,
            R.raw.chora_s, R.raw.chora_t, R.raw.chora_u, R.raw.chora_v, R.raw.chora_w, R.raw.chora_x, R.raw.chora_y, R.raw.chora_z, R.raw.chora_za,
            R.raw.chora_zb, R.raw.chora_zc, R.raw.chora_zd,R.raw.chora_ze};

    int k = 0;

    CountDownTimer countDownTimer_five;
    boolean isRunning=false;


  MediaPlayer  mediaPlayer;
    static    boolean  isMusicPlaying = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mojar_chora);


       // mInterstitialAd = new InterstitialAd(this);

        alertDialogBuilder = new AlertDialog.Builder(this);

        image_chora=(pl.droidsonroids.gif.GifImageView)findViewById(R.id.gifImageView_chora);
        image_chora.setBackgroundResource(R.drawable.flower_two);


        background_img = (ImageView) findViewById(R.id.chora_bg);
        home_Koita = (Button) findViewById(R.id.home_kobita);
        close_Kobita = (Button) findViewById(R.id.close_kobita);
        next_Kobita = (Button) findViewById(R.id.next_kobite);
        previous_Kobita = (Button) findViewById(R.id.previous_kobita);

        repear_kobita=(Button)findViewById(R.id.repeat_kobita);

        background_img.setImageResource(kobitaBG[k]);
        Intent service_sound = new Intent(MojarChoraActivity.this, SoundService.class);
        service_sound.putExtra("sound", R.raw.moja_chora);
        startService(service_sound);


        previous_Kobita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (k > 0) {
                    k--;
                    background_img.setImageResource(kobitaBG[k]);
                    Intent service_sound = new Intent(MojarChoraActivity.this, SoundService.class);
                    service_sound.putExtra("sound", chora_Sound[k]);
                    startService(service_sound);

                    repear_kobita.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent service_sound = new Intent(MojarChoraActivity.this, SoundService.class);
                            service_sound.putExtra("sound", chora_Sound[k]);
                            startService(service_sound);

                        }
                    });

                }

                else {
                    alertDialogBuilder.setTitle("এখানে থেকেই শুরু ধন্যবাদ!!");
                    alertDialogBuilder
                            .setMessage("");


                    AlertDialog alertDialog = alertDialogBuilder.create();
                    alertDialog.show();
                }
            }
        });

        next_Kobita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (k < kobitaBG.length - 1) {
                    k++;

                    background_img.setImageResource(kobitaBG[k]);
                    Intent service_sound = new Intent(MojarChoraActivity.this, SoundService.class);
                    service_sound.putExtra("sound", chora_Sound[k]);
                    startService(service_sound);

                    repear_kobita.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent service_sound = new Intent(MojarChoraActivity.this, SoundService.class);
                            service_sound.putExtra("sound", chora_Sound[k]);
                            startService(service_sound);

                        }
                    });
                }


                else {
                    alertDialogBuilder.setTitle("এখানেই শেষ । ধন্যবাদ সাথে থাকার জন্য!!");
                    alertDialogBuilder
                            .setMessage("শুরুর পাতাই যেতে হ্যাঁ ক্লিক করুন!")
                            .setCancelable(false)
                            .setPositiveButton("হ্যাঁ",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {

                                            // startActivity(Soroborno.this,);

                                            startActivity(new Intent(MojarChoraActivity.this,MainActivity.class));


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




        countDownTimer_five= new CountDownTimer(9000,1000) {
            @Override
            public void onTick(long l) {

                isRunning=true;


            }

            @Override
            public void onFinish() {
                isRunning=false;

                Intent service_sound=new Intent(MojarChoraActivity.this, SoundService.class);
                service_sound.putExtra("sound",chora_Sound[k]);
                startService(service_sound);
               // ban_letter.startAnimation(zoom_ani);

                repear_kobita.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound = new Intent(MojarChoraActivity.this, SoundService.class);
                        service_sound.putExtra("sound", chora_Sound[k]);
                        startService(service_sound);

                    }
                });


            }
        }.start();


        home_Koita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stopService(new Intent(MojarChoraActivity.this, SoundService.class));

                Intent flower = new Intent(MojarChoraActivity.this, CloseToMojachora.class);
                flower.putExtra("close","mojaClose");
                startActivity(flower);

                if (countDownTimer_five!=null){
                    countDownTimer_five.cancel();
                }
            }
        });

        close_Kobita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (countDownTimer_five!=null){
                    countDownTimer_five.cancel();
                }
                stopService(new Intent(MojarChoraActivity.this, SoundService.class));

                Intent flower = new Intent(MojarChoraActivity.this, CloseToMojachora.class);
                flower.putExtra("close","mojaClose");
                startActivity(flower);
            }
        });


    }



  /*  private void showInterstitial() {
        if (mInterstitialAd.isLoaded()) {
            mInterstitialAd.show();
        }
    }*/

    /*@Override
    public void onBackPressed() {

     //   startActivity(new Intent(MojarChoraActivity.this, MainActivity.class));
     //   stopService(new Intent(MojarChoraActivity.this, SoundService.class));

    }*/
}