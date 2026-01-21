package com.dragonappstudio.sorolipi.Agdumbagdum;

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

import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.Model.BornobachayQuestion;

import com.dragonappstudio.sorolipi.MyBounceInterpolator;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;



public class Bornobachay extends AppCompatActivity {

    ImageView bornoOne,bornoTwo,bornoThree,bornoFour;

    int borno_count=0;

    Animation myAnim_borno;

    AlertDialog.Builder alertDialogBuilder;

   // InterstitialAd mInterstitialAd;


    private BornobachayQuestion mQuestionBorno = new BornobachayQuestion();
    private int mQuestionBornoNumber = mQuestionBorno.mBornoQuestion.length;

    private  int mBornoAnswer;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    Button bornoNext,repeat_btn,bornoPrevious,bornoHome,bornoClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bornobachay);

     //   mInterstitialAd = new InterstitialAd(this);

        alertDialogBuilder = new AlertDialog.Builder(this);

        myAnim_borno= AnimationUtils.loadAnimation(this, R.anim.bounce);


        MyBounceInterpolator interpolator = new MyBounceInterpolator(0.2, 20);
        myAnim_borno.setInterpolator(interpolator);

        Intent service_sound=new Intent(Bornobachay.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.bornobachay);
        startService(service_sound);

        bornoNext=(Button)findViewById(R.id.borno_next);
        bornoPrevious=(Button)findViewById(R.id.borno_previous);
        bornoPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (borno_count>0) {
                    borno_count--;
                    updatepairQuestion(borno_count);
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

       // mInterstitialAd = new InterstitialAd(this);

        bornoHome=(Button)findViewById(R.id.bachy_home);
        bornoHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Bornobachay.this, MainActivity.class));
                stopService(new Intent(Bornobachay.this,SoundService.class));
            }
        });
        bornoClose=(Button)findViewById(R.id.bachy_close);
        bornoClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // set the ad unit ID
               // mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));



                // Load ads into Interstitial Ads
                //mInterstitialAd.loadAd(adRequest1);

                startActivity(new Intent(Bornobachay.this,Agdumbagdum.class));
                stopService(new Intent(Bornobachay.this,SoundService.class));
            }
        });
        repeat_btn=(Button)findViewById(R.id.repeat);


        bornoOne=(ImageView)findViewById(R.id.borno_option_one);
        bornoTwo=(ImageView)findViewById(R.id.borno_option_two);
        bornoThree =(ImageView)findViewById(R.id.borno_option_three);
        bornoFour=(ImageView)findViewById(R.id.borno_option_four);

        updatepairQuestion(borno_count);

        bornoNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (borno_count<mQuestionBornoNumber-1) {
                    borno_count++;
                    updatepairQuestion(borno_count);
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

                                            startActivity(new Intent(Bornobachay.this,MainActivity.class));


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




        bornoOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (bornoOne.getId() ==mBornoAnswer) {

                    bornoOne.startAnimation(myAnim_borno);

                    Intent service_sound = new Intent(Bornobachay.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.darun);
                    startService(service_sound);
                }else {
                    Intent service_sound = new Intent(Bornobachay.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.holona);
                    startService(service_sound);
                }
            }
        });


        bornoTwo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (bornoTwo.getId() ==mBornoAnswer) {
                    bornoTwo.startAnimation(myAnim_borno);

                    Intent service_sound = new Intent(Bornobachay.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.ovinondon);
                    startService(service_sound);
                }else {
                    Intent service_sound = new Intent(Bornobachay.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.holona);
                    startService(service_sound);
                }
            }
        });


        bornoThree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (bornoThree.getId() ==mBornoAnswer) {

                    bornoThree.startAnimation(myAnim_borno);

                    Intent service_sound = new Intent(Bornobachay.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.chomotkar);
                    startService(service_sound);
                }else {
                    Intent service_sound = new Intent(Bornobachay.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.holona);
                    startService(service_sound);
                }
            }
        });
        bornoFour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (bornoFour.getId() ==mBornoAnswer) {

                    bornoFour.startAnimation(myAnim_borno);

                    Intent service_sound = new Intent(Bornobachay.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.khubsundor);
                    startService(service_sound);
                }else {
                    Intent service_sound = new Intent(Bornobachay.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.holona);
                    startService(service_sound);
                }
            }
        });




    }







    private void updatepairQuestion(int i) {



        Intent service_sound=new Intent(Bornobachay.this, SoundService.class);
        service_sound.putExtra("sound",mQuestionBorno.getBornoQuestion(i));
        startService(service_sound);

        repeat_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent service_sound=new Intent(Bornobachay.this, SoundService.class);
                service_sound.putExtra("sound",mQuestionBorno.getBornoQuestion(borno_count));
                startService(service_sound);

            }
        });



        bornoOne.setImageResource(mQuestionBorno.getBornoCoice1(i));
        bornoOne.startAnimation(myAnim_borno);
        bornoTwo.setImageResource(mQuestionBorno.getBornoCoice2(i));
        bornoTwo.startAnimation(myAnim_borno);
        bornoThree.setImageResource(mQuestionBorno.getBornoCoice3(i));
        bornoThree.startAnimation(myAnim_borno);
        bornoFour.setImageResource(mQuestionBorno.getBornoCoice4(i));
        bornoFour.startAnimation(myAnim_borno);




        mBornoAnswer = mQuestionBorno.getBornoanswer(i);


    }


}
