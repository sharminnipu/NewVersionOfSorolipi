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


public class GK_pakhi extends AppCompatActivity {


    ImageView Pakhi_Name, Pakhi_Image;
    Button Next, Previous, pakhi_Home, pakhi_Close,pakhi_repeat;

    int Pakhi_name[] = {R.drawable.pakhi_a, R.drawable.pakhi_b, R.drawable.pakhi_c, R.drawable.pakhi_d, R.drawable.pakhi_e, R.drawable.pakhi_f, R.drawable.pakhi_g,
            R.drawable.pakhi_h, R.drawable.pakhi_i, R.drawable.pakhi_j};

    int Pakhi_image[] = {R.drawable.pakhi_obj_a, R.drawable.pakhi_obj_b, R.drawable.pakhi_obj_c, R.drawable.pakhi_obj_d, R.drawable.pakhi_obj_e,
            R.drawable.pakhi_obj_f, R.drawable.pakhi_obj_g, R.drawable.pakhi_obj_h, R.drawable.pakhi_obj_i, R.drawable.pakhi_obj_j};

    int pakhi_sound[] = {R.raw.pakhi_sound_a, R.raw.pakhi_sound_b, R.raw.pakhi_sound_c, R.raw.pakhi_sound_d, R.raw.pakhi_sound_e, R.raw.pakhi_sound_f, R.raw.pakhi_sound_g,
            R.raw.pakhi_sound_h, R.raw.pakhi_sound_i, R.raw.pakhi_sound_j};
int i=0;

Animation zoom_pakhi;

    AlertDialog.Builder alertDialogBuilder;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gk_pakhi);


        alertDialogBuilder = new AlertDialog.Builder(this);

        zoom_pakhi = AnimationUtils.loadAnimation(this, R.anim.bounce);

        Pakhi_Name = (ImageView) findViewById(R.id.pakhi_name);
        Pakhi_Image = (ImageView) findViewById(R.id.pakhi_image);
        Next = (Button) findViewById(R.id.pakhi_next);
        Previous = (Button) findViewById(R.id.pakhi_previous);
        pakhi_repeat=(Button)findViewById(R.id.pakhi_repeat);
        pakhi_repeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent service_sound = new Intent(GK_pakhi.this, SoundService.class);
                service_sound.putExtra("sound", R.raw.pakhi_sound_a);
                startService(service_sound);

            }
        });

        Pakhi_Name.setImageResource(Pakhi_name[i]);
        Pakhi_Image.setImageResource(Pakhi_image[i]);
        Pakhi_Image.startAnimation(zoom_pakhi);
        Intent service_sound = new Intent(GK_pakhi.this, SoundService.class);
        service_sound.putExtra("sound", R.raw.pakhir_nam);
        startService(service_sound);

        Previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (i > 0) {
                    i--;
                    Pakhi_Name.setImageResource(Pakhi_name[i]);
                    Pakhi_Image.setImageResource(Pakhi_image[i]);
                    Pakhi_Image.startAnimation(zoom_pakhi);
                    Intent service_sound = new Intent(GK_pakhi.this, SoundService.class);
                    service_sound.putExtra("sound", pakhi_sound[i]);
                    startService(service_sound);


                    pakhi_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent service_sound = new Intent(GK_pakhi.this, SoundService.class);
                            service_sound.putExtra("sound", pakhi_sound[i]);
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

                if (i < Pakhi_name.length - 1) {
                    i++;

                    Pakhi_Name.setImageResource(Pakhi_name[i]);
                    Pakhi_Image.setImageResource(Pakhi_image[i]);
                    Pakhi_Image.startAnimation(zoom_pakhi);
                    Intent service_sound = new Intent(GK_pakhi.this, SoundService.class);
                    service_sound.putExtra("sound", pakhi_sound[i]);
                    startService(service_sound);


                    pakhi_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent service_sound = new Intent(GK_pakhi.this, SoundService.class);
                            service_sound.putExtra("sound", pakhi_sound[i]);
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

                                            startActivity(new Intent(GK_pakhi.this,MainActivity.class));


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

        pakhi_Home = (Button) findViewById(R.id.pakhi_home);
        pakhi_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_pakhi.this, MainActivity.class);
                startActivity(alphabet);

                    stopService(new Intent(GK_pakhi.this,SoundService.class));


            }
        });

        pakhi_Close = (Button) findViewById(R.id.pakhi_close);
        pakhi_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_pakhi.this, GKActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_pakhi.this, SoundService.class));
            }
        });
    }


}