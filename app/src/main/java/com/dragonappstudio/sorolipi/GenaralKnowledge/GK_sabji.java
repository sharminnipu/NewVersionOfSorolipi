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


public class GK_sabji extends AppCompatActivity {



    ImageView sobji_Name,sobji_Image;
    Button sobji_Next,sobji_Previous,sobji_Home,sobji_Close,sabji_repeat;

    int  sobji_name[]={R.drawable.sobji_a,R.drawable.sobji_b,R.drawable.sobji_c,R.drawable.sobji_d,R.drawable.sobji_e,R.drawable.sobji_f,R.drawable.sobji_g,
            R.drawable.sobji_h,R.drawable.sobji_i,R.drawable.sobji_j};

    int sobji_image[]={R.drawable.sobji_obj_a,R.drawable.sobji_obj_b,R.drawable.sobji_obj_c,R.drawable.sobji_obj_d,R.drawable.sobji_obj_e,
            R.drawable.sobji_obj_f,R.drawable.sobji_obj_g,R.drawable.sobji_obj_h,R.drawable.sobji_obj_i,R.drawable.sobji_obj_j};

    int sobji_sound[]={R.raw.sobji_sound_a,R.raw.sobji_sound_b,R.raw.sobji_sound_c,R.raw.sobji_sound_d,R.raw.sobji_sound_e,R.raw.sobji_sound_f,R.raw.sobji_sound_g,
            R.raw.sobji_sound_h,R.raw.sobji_sound_i,R.raw.sobji_sound_j};


    int j=0;

    Animation zoom_sabji;

    AlertDialog.Builder alertDialogBuilder;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gk_sabji);


        alertDialogBuilder = new AlertDialog.Builder(this);

        zoom_sabji = AnimationUtils.loadAnimation(this, R.anim.bounce);

        sobji_Name = (ImageView)findViewById(R.id.sobji_name);
        sobji_Image = (ImageView)findViewById(R.id.sobji_image);
        sobji_Next = (Button)findViewById(R.id.ajob_next);
        sobji_Previous = (Button)findViewById(R.id.ajob_previous);
        sabji_repeat=(Button)findViewById(R.id.sabji_repeat);
        sabji_repeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent service_sound=new Intent(GK_sabji.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.sobji_sound_a);
                startService(service_sound);


            }
        });

        sobji_Name.setImageResource(sobji_name[j]);
        sobji_Image.setImageResource(sobji_image[j]);
        sobji_Image.startAnimation(zoom_sabji);
        Intent service_sound=new Intent(GK_sabji.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.sobjir_nam);
        startService(service_sound);

        sobji_Previous.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (j > 0) {
                    j--;
                    sobji_Name.setImageResource(sobji_name[j]);
                    sobji_Image.setImageResource(sobji_image[j]);
                    sobji_Image.startAnimation(zoom_sabji);
                    sabji_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            Intent service_sound=new Intent(GK_sabji.this, SoundService.class);
                            service_sound.putExtra("sound",sobji_sound[j]);
                            startService(service_sound);


                        }
                    });
                    Intent service_sound=new Intent(GK_sabji.this, SoundService.class);
                    service_sound.putExtra("sound",sobji_sound[j]);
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




        sobji_Next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (j < (sobji_name.length) - 1) {
                    j++;

                    sobji_Name.setImageResource(sobji_name[j]);
                    sobji_Image.setImageResource(sobji_image[j]);
                    sobji_Image.startAnimation(zoom_sabji);

                    sabji_repeat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            Intent service_sound=new Intent(GK_sabji.this, SoundService.class);
                            service_sound.putExtra("sound",sobji_sound[j]);
                            startService(service_sound);


                        }
                    });

                    Intent service_sound=new Intent(GK_sabji.this, SoundService.class);
                    service_sound.putExtra("sound",sobji_sound[j]);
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

                                            startActivity(new Intent(GK_sabji.this,MainActivity.class));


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


        sobji_Home = (Button)findViewById(R.id.sobji_home);
        sobji_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_sabji.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_sabji.this,SoundService.class));
            }
        });

        sobji_Close = (Button)findViewById(R.id.sobji_close);
        sobji_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(GK_sabji.this, GKActivity.class);
                startActivity(alphabet);
                stopService(new Intent(GK_sabji.this,SoundService.class));
            }
        });
    }



}
