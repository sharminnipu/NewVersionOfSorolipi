package com.dragonappstudio.sorolipi.GenaralKnowledge;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;




public class Gk_prani extends AppCompatActivity {


    ImageView Prani_Name,Prani_Image;
    Button Next,Previous,prani_Home,prani_Close,prani_repeat;

    int  Prani_name[]={R.drawable.prani_a,R.drawable.prani_b,R.drawable.prani_c,R.drawable.prani_d,R.drawable.prani_e,R.drawable.prani_f,R.drawable.prani_g,
            R.drawable.prani_h,R.drawable.prani_i,R.drawable.prani_j};

    int Prani_image[]={R.drawable.prani_obj_a,R.drawable.prani_obj_b,R.drawable.prani_obj_c,R.drawable.prani_obj_d,R.drawable.prani_obj_e,
            R.drawable.prani_obj_f,R.drawable.prani_obj_g,R.drawable.prani_obj_h,R.drawable.prani_obj_i,R.drawable.prani_obj_j};

    int prani_sound[]={R.raw.prani_sound_a,R.raw.prani_sound_b,R.raw.prani_sound_c,R.raw.prani_sound_d,R.raw.prani_sound_e,R.raw.prani_sound_f,R.raw.prani_sound_g,
            R.raw.prani_sound_h,R.raw.prani_sound_i,R.raw.prani_sound_j};


    int i=0;
    Animation zoom_prani;
   // InterstitialAd mInterstitialAd;
    AlertDialog.Builder alertDialogBuilder;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gk_prani);

      //  mInterstitialAd = new InterstitialAd(this);




        alertDialogBuilder = new AlertDialog.Builder(this);

        zoom_prani = AnimationUtils.loadAnimation(this, R.anim.bounce);

        Prani_Name = (ImageView)findViewById(R.id.prani_name);
        Prani_Image = (ImageView)findViewById(R.id.prani_image);
        Next = (Button)findViewById(R.id.prani_next);
        Previous = (Button)findViewById(R.id.prani_previous);
        prani_repeat=(Button)findViewById(R.id.prani_repeat);
        prani_repeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent service_sound=new Intent(Gk_prani.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.prani_sound_a);
                startService(service_sound);

            }
        });

        Prani_Name.setImageResource(Prani_name[i]);
        Prani_Image.setImageResource(Prani_image[i]);
        Prani_Image.startAnimation(zoom_prani);
        Intent service_sound=new Intent(Gk_prani.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.pranir_nam);
        startService(service_sound);

        Previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (i > 0) {
                    i--;
                    Prani_Name.setImageResource(Prani_name[i]);
                    Prani_Image.setImageResource(Prani_image[i]);
                    Prani_Image.startAnimation(zoom_prani);
                    prani_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            Intent service_sound=new Intent(Gk_prani.this, SoundService.class);
                            service_sound.putExtra("sound",prani_sound[i]);
                            startService(service_sound);

                        }
                    });
                    Intent service_sound=new Intent(Gk_prani.this, SoundService.class);
                    service_sound.putExtra("sound",prani_sound[i]);
                    startService(service_sound);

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

        Next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (i < Prani_name.length - 1) {
                    i++;

                    Prani_Name.setImageResource(Prani_name[i]);
                    Prani_Image.setImageResource(Prani_image[i]);
                    Prani_Image.startAnimation(zoom_prani);
                    prani_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            Intent service_sound=new Intent(Gk_prani.this, SoundService.class);
                            service_sound.putExtra("sound",prani_sound[i]);
                            startService(service_sound);

                        }
                    });
                    Intent service_sound=new Intent(Gk_prani.this, SoundService.class);
                    service_sound.putExtra("sound",prani_sound[i]);
                    startService(service_sound);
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

                                            startActivity(new Intent(Gk_prani.this,MainActivity.class));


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

        prani_Home = (Button)findViewById(R.id.prani_home);
        prani_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(Gk_prani.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(Gk_prani.this,SoundService.class));

            }
        });

        prani_Close = (Button)findViewById(R.id.prani_close);
        prani_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(Gk_prani.this, GKActivity.class);
                startActivity(alphabet);
                stopService(new Intent(Gk_prani.this,SoundService.class));


            }
        });


    }




}

