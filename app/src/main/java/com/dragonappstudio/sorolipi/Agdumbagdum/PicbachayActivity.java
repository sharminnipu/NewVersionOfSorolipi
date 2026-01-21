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
import com.dragonappstudio.sorolipi.Model.PicbachayQuestion;
import com.dragonappstudio.sorolipi.MyBounceInterpolator;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;

public class PicbachayActivity extends AppCompatActivity {


    ImageView picOne,picTwo,picThree,picQuestion;
    int pic_count=0;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    private PicbachayQuestion mQuestionPic = new PicbachayQuestion();
    private int mQuestionPicNumber = mQuestionPic.picQuestion.length;

    private  int mPicAnswer;

    Animation zoom_pic,myAnim_pic;

    AlertDialog.Builder alertDialogBuilder;

    ImageView picNext;
     Button   picPrevious,picHome,picClose,picRepeat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_picbachay);
        alertDialogBuilder = new AlertDialog.Builder(this);


        zoom_pic = AnimationUtils.loadAnimation(this, R.anim.bounce);

        Intent service_sound=new Intent(PicbachayActivity.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.picbachay);
        startService(service_sound);

        picNext=(ImageView) findViewById(R.id.pic_next);
        picPrevious=(Button)findViewById(R.id.pic_previous);
        picHome=(Button) findViewById(R.id.pic_home);
        picHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(PicbachayActivity.this, MainActivity.class));
                stopService(new Intent(PicbachayActivity.this,SoundService.class));
            }
        });
        picClose=(Button)findViewById(R.id.pic_close);
        picClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(PicbachayActivity.this, Agdumbagdum.class));
                stopService(new Intent(PicbachayActivity.this,SoundService.class));
            }
        });

        picRepeat=(Button)findViewById(R.id.pic_repeat);
        picRepeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent service_sound=new Intent(PicbachayActivity.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.picbachay);
                startService(service_sound);

            }
        });

        picQuestion=(ImageView)findViewById(R.id.image_option);

        myAnim_pic= AnimationUtils.loadAnimation(this, R.anim.bounce);
        MyBounceInterpolator interpolator = new MyBounceInterpolator(0.2, 20);
        myAnim_pic.setInterpolator(interpolator);

        picOne=(ImageView)findViewById(R.id.pic_choice_one);
        picTwo=(ImageView)findViewById(R.id.pic_choice_two);
        picThree=(ImageView)findViewById(R.id.pic_choice_three);

        updatePicQuestion(pic_count);


        picNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (pic_count<mQuestionPicNumber-1) {
                    pic_count++;
                    updatePicQuestion(pic_count);
                }  else {
                    alertDialogBuilder.setTitle("এখানেই শেষ । ধন্যবাদ সাথে থাকার জন্য!!");
                    alertDialogBuilder
                            .setMessage("শুরুর পাতাই যেতে হ্যাঁ ক্লিক করুন!")
                            .setCancelable(false)
                            .setPositiveButton("হ্যাঁ",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {

                                            // startActivity(Soroborno.this,);

                                            startActivity(new Intent(PicbachayActivity.this,MainActivity.class));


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


                picRepeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(PicbachayActivity.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.picbachay);
                        startService(service_sound);

                    }
                });

            }
        });

        picPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (pic_count>0) {
                    pic_count--;
                    updatePicQuestion(pic_count);
                }
                else {
                    alertDialogBuilder.setTitle("এখানে থেকেই শুরু ধন্যবাদ!!");
                    alertDialogBuilder
                            .setMessage("");


                    AlertDialog alertDialog = alertDialogBuilder.create();
                    alertDialog.show();
                }

                picRepeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(PicbachayActivity.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.picbachay);
                        startService(service_sound);

                    }
                });
            }
        });




        picOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (picOne.getId() ==mPicAnswer) {

                    picOne.startAnimation(myAnim_pic);

                    Intent service_sound = new Intent(PicbachayActivity.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.darun);
                    startService(service_sound);
                }
                else {

                    Intent service_sound = new Intent(PicbachayActivity.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.holona);
                    startService(service_sound);

                }
            }
        });


        picTwo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (picTwo.getId() ==mPicAnswer) {
                    picTwo.startAnimation(myAnim_pic);

                    Intent service_sound = new Intent(PicbachayActivity.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.ovinondon);
                    startService(service_sound);
                } else {

                    Intent service_sound = new Intent(PicbachayActivity.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.holona);
                    startService(service_sound);

                }
            }
        });


        picThree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (picThree.getId() ==mPicAnswer) {

                    picThree.startAnimation(myAnim_pic);

                    Intent service_sound = new Intent(PicbachayActivity.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.chomotkar);
                    startService(service_sound);
                } else {

                    Intent service_sound = new Intent(PicbachayActivity.this, SoundService.class);
                    service_sound.putExtra("sound", R.raw.holona);
                    startService(service_sound);

                }
            }
        });

    }




    private void updatePicQuestion(int i) {

        //  question.setText(oddEvenQuiz.getQuestion(i));
        //  question.startAnimation(blankAnim2);

        picQuestion.setImageResource(mQuestionPic.getPicQuestion(i));
        picQuestion.startAnimation(zoom_pic);


        picOne.setImageResource(mQuestionPic.getPicCoice1(i));
        picTwo.setImageResource(mQuestionPic.getPicCoice2(i));
        picThree.setImageResource(mQuestionPic.getPicCoice3(i));


        mPicAnswer = mQuestionPic.getPicanswer(i);


    }

}
