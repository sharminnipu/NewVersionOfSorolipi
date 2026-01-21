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


public class GK_fol extends AppCompatActivity {

    AlertDialog.Builder alertDialogBuilder;
    ImageView Fol_Name,Fol_Image;
    Button Next,Previous,fol_Home,fol_Close,fol_repeat;

    int  Fol_name[]={R.drawable.fol_a,R.drawable.fol_b,R.drawable.fol_c,R.drawable.fol_d,R.drawable.fol_e,R.drawable.fol_f,R.drawable.fol_g,
            R.drawable.fol_h,R.drawable.fol_i,R.drawable.fol_j};

    int Fol_image[]={R.drawable.fol_obj_a,R.drawable.fol_obj_b,R.drawable.fol_obj_c,R.drawable.fol_obj_d,R.drawable.fol_obj_e,
            R.drawable.fol_obj_f,R.drawable.fol_obj_g,R.drawable.fol_obj_h,R.drawable.fol_obj_i,R.drawable.fol_obj_j};

    int fol_sound[]={R.raw.fol_sound_a,R.raw.fol_sound_b,R.raw.fol_sound_c,R.raw.fol_sound_d,R.raw.fol_sound_e,R.raw.fol_sound_f,R.raw.fol_sound_g,
            R.raw.fol_sound_h,R.raw.fol_sound_i,R.raw.fol_sound_j};
    int i=0;

    Animation zoom_fol;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gk_fol);

        zoom_fol = AnimationUtils.loadAnimation(this, R.anim.bounce);
        alertDialogBuilder = new AlertDialog.Builder(this);
        fol_repeat=(Button)findViewById(R.id.fol_repeat);
        fol_repeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent service_sound=new Intent(GK_fol.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.fol_sound_a);
                startService(service_sound);

            }
        });

        Fol_Name = (ImageView)findViewById(R.id.fol_name);
        Fol_Image = (ImageView)findViewById(R.id.fol_image);

        Fol_Name.setImageResource(Fol_name[i]);
        Fol_Image.setImageResource(Fol_image[i]);
        Fol_Image.startAnimation(zoom_fol);
        Intent service_sound=new Intent(GK_fol.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.foler_nam);
        startService(service_sound);



        fol_Home = (Button)findViewById(R.id.fol_home);
        fol_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_fol.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_fol.this,SoundService.class));
            }
        });


        fol_Close = (Button)findViewById(R.id.fol_close);
        fol_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_fol.this, GKActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_fol.this,SoundService.class));
            }
        });


        Next = (Button)findViewById(R.id.fol_next);
        Next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if (i < Fol_name.length - 1) {
                    i++;

                    Fol_Name.setImageResource(Fol_name[i]);
                    Fol_Image.setImageResource(Fol_image[i]);
                    Fol_Image.startAnimation(zoom_fol);
                    Intent service_sound=new Intent(GK_fol.this, SoundService.class);
                    service_sound.putExtra("sound",fol_sound[i]);
                    startService(service_sound);

                    fol_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent service_sound=new Intent(GK_fol.this, SoundService.class);
                            service_sound.putExtra("sound",fol_sound[i]);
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

                                            startActivity(new Intent(GK_fol.this,MainActivity.class));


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
        Previous = (Button)findViewById(R.id.fol_previous);
        Previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (i > 0) {
                    i--;
                    Fol_Name.setImageResource(Fol_name[i]);
                    Fol_Image.setImageResource(Fol_image[i]);
                    Fol_Image.startAnimation(zoom_fol);
                    Intent service_sound=new Intent(GK_fol.this, SoundService.class);
                    service_sound.putExtra("sound",fol_sound[i]);
                    startService(service_sound);


                    fol_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent service_sound=new Intent(GK_fol.this, SoundService.class);
                            service_sound.putExtra("sound",fol_sound[i]);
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





    }


}
