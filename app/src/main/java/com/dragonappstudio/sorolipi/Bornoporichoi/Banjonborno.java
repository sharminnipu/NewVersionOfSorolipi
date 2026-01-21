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

public class Banjonborno extends AppCompatActivity {


    ImageView background_img,ban_letter;
    Button ban_next,ban_previous,ban_home,ban_close;

    AlertDialog.Builder alertDialogBuilder;

    CountDownTimer countDownTimer_one;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    int  imageBan[]={R.drawable.bg_l,R.drawable.bg_m,R.drawable.bg_n,R.drawable.bg_o,R.drawable.bg_p,R.drawable.bg_q,R.drawable.bg_r,
            R.drawable.bg_s, R.drawable.bg_t,R.drawable.bg_u,R.drawable.bg_v,
            R.drawable.bg_w,R.drawable.bg_x,R.drawable.bg_y,R.drawable.bg_z,R.drawable.bg_aa,R.drawable.bg_bb,R.drawable.bg_cc,
            R.drawable.bg_dd, R.drawable.bg_ee,R.drawable.bg_ff,R.drawable.bg_gg,R.drawable.bg_hh,R.drawable.bg_ii,R.drawable.bg_jj,
            R.drawable.bg_kk,R.drawable.bg_ll,R.drawable.bg_mm,R.drawable.bg_nn,R.drawable.bg_oo,
            R.drawable.bg_pp, R.drawable.bg_qq,R.drawable.bg_rr,R.drawable.bg_ss
            ,R.drawable.bg_tt,R.drawable.bg_uu,R.drawable.bg_vv,R.drawable.bg_ww,R.drawable.bg_xx};

    int imageLetterBan[]={R.drawable.read_l,R.drawable.read_m,R.drawable.read_n,R.drawable.read_o,
            R.drawable.read_p,R.drawable.read_q,R.drawable.read_r,R.drawable.read_s,R.drawable.read_t,R.drawable.read_u,R.drawable.read_v,
            R.drawable.read_w,R.drawable.read_x,R.drawable.read_y,R.drawable.read_z,R.drawable.read_aa,R.drawable.read_bb,
            R.drawable.read_cc,R.drawable.read_dd, R.drawable.read_ee,
            R.drawable.read_ff,R.drawable.read_gg,R.drawable.read_hh,R.drawable.read_ii,
            R.drawable.read_jj,R.drawable.read_kk,R.drawable.read_ll,R.drawable.read_mm,
            R.drawable.read_nn,R.drawable.read_oo, R.drawable.read_pp,R.drawable.read_qq,R.drawable.read_rr,R.drawable.read_ss,
            R.drawable.read_tt,R.drawable.read_uu,R.drawable.read_vv,R.drawable.read_ww,R.drawable.read_xx};


    int imageSoundBan[]={R.raw.bg_a,R.raw.bg_b,R.raw.bg_c,R.raw.bg_d,R.raw.bg_e,R.raw.bg_f,R.raw.bg_g,R.raw.bg_h,R.raw.bg_i,R.raw.bg_j,
            R.raw.bg_k,R.raw.bg_l,R.raw.bg_m,R.raw.bg_n,R.raw.bg_o,R.raw.bg_p,R.raw.bg_q,R.raw.bg_r,R.raw.bg_s,R.raw.bg_t,
            R.raw.bg_u,R.raw.bg_v,R.raw.bg_w,R.raw.bg_x,R.raw.bg_y,R.raw.bg_z,R.raw.bg_za,R.raw.bg_zb,R.raw.bg_zc,R.raw.bg_zd,
            R.raw.bg_ze,R.raw.bg_zf,R.raw.bg_zg,R.raw.bg_zh,R.raw.bg_zi,R.raw.bg_zj,R.raw.bg_zk,R.raw.bg_zl,R.raw.bg_zm};


    int count=0;

    Animation zoom_ani;
    Button repeat_banjon;
    boolean  isRunning=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_banjonborno);


        zoom_ani = AnimationUtils.loadAnimation(this, R.anim.bounce);

        alertDialogBuilder = new AlertDialog.Builder(this);

        repeat_banjon=(Button)findViewById(R.id.banjon_repeat);
      /*  repeat_banjon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent service_sound=new Intent(Banjonborno.this, SoundService.class);
                service_sound.putExtra("sound",imageSoundBan[count]);
                startService(service_sound);

            }
        });  */





        background_img =(ImageView)findViewById(R.id.banjon_main_bg);
        ban_letter =(ImageView) findViewById(R.id.banjon_letter);
        ban_next= (Button)findViewById(R.id.banjon_next);
        ban_previous = (Button)findViewById(R.id.banjon_previous);


        background_img.setImageResource(imageBan[count]);
        ban_letter.setImageResource(imageLetterBan[count]);


        Intent service_sound=new Intent(Banjonborno.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.banjon_sound);
        startService(service_sound);




        countDownTimer_one= new CountDownTimer(12000,1000) {
            @Override
            public void onTick(long l) {

                isRunning=true;


            }

            @Override
            public void onFinish() {
                isRunning=false;

                Intent service_sound=new Intent(Banjonborno.this, SoundService.class);
                service_sound.putExtra("sound",imageSoundBan[count]);
                startService(service_sound);
                ban_letter.startAnimation(zoom_ani);

                repeat_banjon.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        ban_letter.startAnimation(zoom_ani);
                        Intent service_sound=new Intent(Banjonborno.this, SoundService.class);
                        service_sound.putExtra("sound",imageSoundBan[count]);
                        startService(service_sound);

                    }
                });


            }
        }.start();

        ban_home=(Button)findViewById(R.id.banjon_home);
        ban_home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (countDownTimer_one!=null){
                    countDownTimer_one.cancel();
                }
                startActivity(new Intent(Banjonborno.this, MainActivity.class));
                stopService(new Intent(Banjonborno.this,SoundService.class));
            }
        });
        ban_close=(Button)findViewById(R.id.banjon_close);
        ban_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Banjonborno.this, Borno_porichoi.class));
                stopService(new Intent(Banjonborno.this,SoundService.class));
                if (countDownTimer_one!=null){
                    countDownTimer_one.cancel();
                }
            }
        });


        ban_previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (count > 0) {
                    count--;
                    background_img.setImageResource(imageBan[count]);
                    ban_letter.setImageResource(imageLetterBan[count]);
                    ban_letter.startAnimation(zoom_ani);

                    Intent service_sound=new Intent(Banjonborno.this, SoundService.class);
                    service_sound.putExtra("sound",imageSoundBan[count]);
                    startService(service_sound);

                    repeat_banjon.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            ban_letter.startAnimation(zoom_ani);
                            Intent service_sound=new Intent(Banjonborno.this, SoundService.class);
                            service_sound.putExtra("sound",imageSoundBan[count]);
                            startService(service_sound);

                        }
                    });


                }else {
                    alertDialogBuilder.setTitle("এখানে থেকেই শুরু ধন্যবাদ!!");
                    alertDialogBuilder
                            .setMessage("");


                    AlertDialog alertDialog = alertDialogBuilder.create();
                    alertDialog.show();
                }
            }
        });

        ban_next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (count < imageBan.length - 1) {
                    count++;

                    background_img.setImageResource(imageBan[count]);
                    ban_letter.setImageResource(imageLetterBan[count]);
                    ban_letter.startAnimation(zoom_ani);

                    Intent service_sound=new Intent(Banjonborno.this, SoundService.class);
                    service_sound.putExtra("sound",imageSoundBan[count]);
                    startService(service_sound);


                    repeat_banjon.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            ban_letter.startAnimation(zoom_ani);
                            Intent service_sound=new Intent(Banjonborno.this, SoundService.class);
                            service_sound.putExtra("sound",imageSoundBan[count]);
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

                                            startActivity(new Intent(Banjonborno.this,MainActivity.class));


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

    }


}

