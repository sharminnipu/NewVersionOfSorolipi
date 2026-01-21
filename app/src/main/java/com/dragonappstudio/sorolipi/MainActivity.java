package com.dragonappstudio.sorolipi;

import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDialog;
import com.dragonappstudio.sorolipi.Game.Hojoborolo;
import com.dragonappstudio.sorolipi.Game.LevelThree;
import com.dragonappstudio.sorolipi.Game.LevelTwo;
import com.dragonappstudio.sorolipi.Game.PuzzelActivity;
import com.dragonappstudio.sorolipi.Game.PuzzelTwo;


public class MainActivity extends AppCompatActivity {
    Button borno_Porichoi,agdumbagdum,gkActivity,mojarcora;

   AppCompatDialog myDailog,popupDailog,puzzelPopup;



    AlertDialog.Builder alertDialogBuilder;


    ImageView img;

    MediaPlayer mPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        myDailog=new AppCompatDialog(this);
        popupDailog=new AppCompatDialog(this);
        puzzelPopup=new AppCompatDialog(this);

        alertDialogBuilder = new AlertDialog.Builder(this);


        mPlayer=MediaPlayer.create(getApplicationContext(),R.raw.sound);
        mPlayer.setLooping(true);
        mPlayer.start();





        borno_Porichoi = (Button)findViewById(R.id.borno_porichoi);

        borno_Porichoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(MainActivity.this, Flower.class);
                alphabet.putExtra("borno","name");
                startActivity(alphabet);
            }
        });

        agdumbagdum = (Button)findViewById(R.id.agdum_bagdum);

        agdumbagdum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent alphabet = new Intent(MainActivity.this, Flower.class);
                alphabet.putExtra("borno","agdum");
                startActivity(alphabet);

            }
        });



        gkActivity = (Button)findViewById(R.id.gk);

        gkActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(MainActivity.this, Flower.class);
                alphabet.putExtra("borno","gk");
                startActivity(alphabet);
            }
        });


         mojarcora= (Button)findViewById(R.id.mojar_chora);

        mojarcora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(MainActivity.this, Flower.class);
                alphabet.putExtra("borno","chora");
                startActivity(alphabet);

            }
        });



    }

    public void ShowPopUp(final View view){

        final Button btn_hojoborolo,close_popup;
        Button btn_puzzel;
        myDailog.setContentView(R.layout.activity_popup);
        close_popup=(Button)myDailog.findViewById(R.id.close_popup);
        close_popup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,MainActivity.class));


            }
        });
       btn_hojoborolo=(Button)myDailog.findViewById(R.id.hojoborolo);
        btn_puzzel=(Button)myDailog.findViewById(R.id.puzzel);
        btn_hojoborolo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button btn_level_one;
                Button btn_level_two;
                Button btn_level_three,close_hojo;

                popupDailog.setContentView(R.layout.activity_popup_two);
                btn_level_one=(Button)popupDailog.findViewById(R.id.level_one);
                btn_level_two=(Button)popupDailog.findViewById(R.id.level_two);
                btn_level_three =(Button)popupDailog.findViewById(R.id.level_three);
                close_hojo=(Button)popupDailog.findViewById(R.id.close_popup_hojo);
                close_hojo.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        startActivity(new Intent(MainActivity.this,MainActivity.class));

                    }
                });
                btn_level_one.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent hojo=new Intent(MainActivity.this, Hojoborolo.class);
                        startActivity(hojo);
                    }
                });

                btn_level_two.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent puz=new Intent(MainActivity.this, LevelThree.class);
                        startActivity(puz);

                    }
                });

                btn_level_three.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent puz=new Intent(MainActivity.this, LevelTwo.class);
                        startActivity(puz);
                    }
                });


                popupDailog.show();



            }
        });

        btn_puzzel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button btn_one;
                Button btn_two,close_puzzel;

              //  Button btn_level_three;

                puzzelPopup.setContentView(R.layout.activity_popup_three);
                btn_one=(Button)puzzelPopup.findViewById(R.id.puzzel_level_one);
                btn_two=(Button)puzzelPopup.findViewById(R.id.puzzel_level_two);
                close_puzzel=(Button)puzzelPopup.findViewById(R.id.close_popup_puzzel);
                close_puzzel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        startActivity(new Intent(MainActivity.this,MainActivity.class));
                    }
                });
               // btn_level_three =(Button)popupDailog.findViewById(R.id.level_three);
                btn_one.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent puzzel_one=new Intent(MainActivity.this, PuzzelActivity.class);
                        startActivity(puzzel_one);
                    }
                });

                btn_two.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent puzzel_two=new Intent(MainActivity.this, PuzzelTwo.class);
                        startActivity(puzzel_two);
                    }
                });

                puzzelPopup.show();
            }
        });
        myDailog.show();

    }





    @Override
    public void onBackPressed() {
        // super.onBackPressed();
        alertDialogBuilder.setTitle("আপনি কি অ্যাপটি বন্ধ করতে চান?");
        alertDialogBuilder
                .setMessage("বের হয়ে যেতে হ্যাঁ ক্লিক করুন!")
                .setCancelable(false)
                .setPositiveButton("হ্যাঁ",
                        new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int id) {

                                mPlayer.stop();

                                moveTaskToBack(true);
                                android.os.Process.killProcess(android.os.Process.myPid());
                                System.exit(1);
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
