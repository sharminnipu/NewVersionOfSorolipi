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


public class GK_mach extends AppCompatActivity {

    ImageView Mach_Name,Mach_Image;
    Button Next,Previous,mach_Home,mach_Close,mach_repeat;

    int  Mach_name[]={R.drawable.mach_a,R.drawable.mach_b,R.drawable.mach_c,R.drawable.mach_d,R.drawable.mach_e,R.drawable.mach_f,R.drawable.mach_g,
            R.drawable.mach_h,R.drawable.mach_i,R.drawable.mach_j};

    int Mach_image[]={R.drawable.mach_obj_a,R.drawable.mach_obj_b,R.drawable.mach_obj_c,R.drawable.mach_obj_d,R.drawable.mach_obj_e,
            R.drawable.mach_obj_f,R.drawable.mach_obj_g,R.drawable.mach_obj_h,R.drawable.mach_obj_i,R.drawable.mach_obj_j};

    int mach_sound[]={R.raw.mach_sound_a,R.raw.mach_sound_b,R.raw.mach_sound_c,R.raw.mach_sound_d,R.raw.mach_sound_e,R.raw.mach_sound_f,R.raw.mach_sound_g,
            R.raw.mach_sound_h,R.raw.mach_sound_i,R.raw.mach_sound_j};


    int i=0;

   // InterstitialAd mInterstitialAd;

    Animation zoom_mach;

    AlertDialog.Builder alertDialogBuilder;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gk_mach);

        //mInterstitialAd = new InterstitialAd(this);



        alertDialogBuilder = new AlertDialog.Builder(this);
        zoom_mach = AnimationUtils.loadAnimation(this, R.anim.bounce);


        Mach_Name = (ImageView)findViewById(R.id.mach_name);
        Mach_Image = (ImageView)findViewById(R.id.mach_image);
        mach_repeat=(Button)findViewById(R.id.mach_repeat) ;
        mach_repeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent service_sound=new Intent(GK_mach.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.mach_sound_a);
                startService(service_sound);

            }
        });
        Next = (Button)findViewById(R.id.mach_next);
        Previous = (Button)findViewById(R.id.mach_previous);

        Mach_Name.setImageResource(Mach_name[i]);
        Mach_Image.setImageResource(Mach_image[i]);
        Mach_Image.startAnimation(zoom_mach);
        Intent service_sound=new Intent(GK_mach.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.macher_nam);
        startService(service_sound);

        Previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (i > 0) {
                    i--;
                    Mach_Name.setImageResource(Mach_name[i]);
                    Mach_Image.setImageResource(Mach_image[i]);
                    Mach_Image.startAnimation(zoom_mach);
                    Intent service_sound=new Intent(GK_mach.this, SoundService.class);
                    service_sound.putExtra("sound",mach_sound[i]);
                    startService(service_sound);


                    mach_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            Intent service_sound=new Intent(GK_mach.this, SoundService.class);
                            service_sound.putExtra("sound",mach_sound[i]);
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

        Next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (i < Mach_name.length - 1) {
                    i++;

                    Mach_Name.setImageResource(Mach_name[i]);
                    Mach_Image.setImageResource(Mach_image[i]);
                    Mach_Image.startAnimation(zoom_mach);
                    Intent service_sound=new Intent(GK_mach.this, SoundService.class);
                    service_sound.putExtra("sound",mach_sound[i]);
                    startService(service_sound);


                    mach_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            Intent service_sound=new Intent(GK_mach.this, SoundService.class);
                            service_sound.putExtra("sound",mach_sound[i]);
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

                                            startActivity(new Intent(GK_mach.this,MainActivity.class));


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

        mach_Home = (Button)findViewById(R.id.mach_home);
        mach_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_mach.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_mach.this,SoundService.class));


            }
        });

        mach_Close = (Button)findViewById(R.id.mach_close);
        mach_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_mach.this, GKActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_mach.this,SoundService.class));
            }
        });
    }



    }

