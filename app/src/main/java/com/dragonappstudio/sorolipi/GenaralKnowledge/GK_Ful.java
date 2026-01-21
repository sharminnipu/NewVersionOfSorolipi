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


public class GK_Ful extends AppCompatActivity {

    AlertDialog.Builder alertDialogBuilder;
    ImageView Ful_Name,Ful_Image;
    Button Next,Previous,ful_Home,ful_Close,ful_repeat;

    int  Ful_name[]={R.drawable.ful_a,R.drawable.ful_b,R.drawable.ful_c,R.drawable.ful_d,R.drawable.ful_e,R.drawable.ful_f,R.drawable.ful_g,
            R.drawable.ful_h,R.drawable.ful_i,R.drawable.ful_j};

    int Ful_image[]={R.drawable.ful_obj_a,R.drawable.ful_obj_b,R.drawable.ful_obj_c,R.drawable.ful_obj_d,R.drawable.ful_obj_e,
            R.drawable.ful_obj_f,R.drawable.ful_obj_g,R.drawable.ful_obj_h,R.drawable.ful_obj_i,R.drawable.ful_obj_j};

    int ful_sound[]={R.raw.ful_sound_a,R.raw.ful_sound_b,R.raw.ful_sound_c,R.raw.ful_sound_d,R.raw.ful_sound_e,R.raw.ful_sound_f,R.raw.ful_sound_g,
            R.raw.ful_sound_h,R.raw.ful_sound_i,R.raw.ful_sound_j};


    int i=0;

    Animation zoom_ful;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gk__ful);



        alertDialogBuilder = new AlertDialog.Builder(this);
        zoom_ful = AnimationUtils.loadAnimation(this, R.anim.bounce);

        Ful_Name = (ImageView)findViewById(R.id.ful_name);
        Ful_Image = (ImageView)findViewById(R.id.ful_image);
        Ful_Image.startAnimation(zoom_ful);
        ful_repeat=(Button)findViewById(R.id.ful_repeat);
        ful_repeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent service_sound=new Intent(GK_Ful.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.ful_sound_a);
                startService(service_sound);
            }
        });

        Ful_Name.setImageResource(Ful_name[i]);
        Ful_Image.setImageResource(Ful_image[i]);
        Intent service_sound=new Intent(GK_Ful.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.fuler_nam);
        startService(service_sound);

        Next = (Button)findViewById(R.id.ful_next);
        Next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (i < Ful_name.length - 1) {
                    i++;
                    Ful_Name.setImageResource(Ful_name[i]);
                    Ful_Image.setImageResource(Ful_image[i]);
                    Ful_Image.startAnimation(zoom_ful);
                    Intent service_sound = new Intent(GK_Ful.this, SoundService.class);
                    service_sound.putExtra("sound", ful_sound[i]);
                    startService(service_sound);


                    ful_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent service_sound=new Intent(GK_Ful.this, SoundService.class);
                            service_sound.putExtra("sound",ful_sound[i]);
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

                                            startActivity(new Intent(GK_Ful.this,MainActivity.class));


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
        Previous = (Button)findViewById(R.id.ful_previous);
        Previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (i > 0) {
                    i--;
                    Ful_Name.setImageResource(Ful_name[i]);
                    Ful_Image.setImageResource(Ful_image[i]);
                    Ful_Image.startAnimation(zoom_ful);
                    Intent service_sound = new Intent(GK_Ful.this, SoundService.class);
                    service_sound.putExtra("sound", ful_sound[i]);
                    startService(service_sound);

                    ful_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent service_sound=new Intent(GK_Ful.this, SoundService.class);
                            service_sound.putExtra("sound",ful_sound[i]);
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

        ful_Home = (Button)findViewById(R.id.ful_home);
        ful_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_Ful.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_Ful.this,SoundService.class));
            }
        });


        ful_Close = (Button)findViewById(R.id.ful_close);
        ful_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_Ful.this, GKActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_Ful.this,SoundService.class));
            }
        });



    }


}
