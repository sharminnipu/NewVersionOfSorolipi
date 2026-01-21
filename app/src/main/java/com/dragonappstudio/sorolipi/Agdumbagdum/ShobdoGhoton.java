package com.dragonappstudio.sorolipi.Agdumbagdum;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.CountDownTimer;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;


import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.Model.QuestionLibrary;

import com.dragonappstudio.sorolipi.MyBounceInterpolator;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;



public class ShobdoGhoton extends AppCompatActivity {

    private ImageView shobdo_option1, shobdo_option2, shobdo_option3,shobdo_choice1, shobdo_choice2, shobdo_choice3;

    Button shobNext,shobPrevious,repeat_shob,home_shob,close_shob;

    int count=0;
   Animation myAnim_sobdho,fadeOut_shobdho;
   RelativeLayout relativeLayout_shobdho;
    private QuestionLibrary mQuestionLibrary = new QuestionLibrary();
    private int mQuestionNumber = mQuestionLibrary.mOption.length;


    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;


    CountDownTimer countDownTimer_shob;

    boolean  isRunning=false;

   // InterstitialAd mInterstitialAd;

    public int soundSob[][]={{R.raw.s_a,R.raw.s_aa,R.raw.s_aaa},{R.raw.s_b,R.raw.s_bb,R.raw.s_bbb},{R.raw.s_c,R.raw.s_cc,R.raw.s_ccc},
            {R.raw.s_d,R.raw.s_dd,R.raw.s_ddd}, {R.raw.s_e,R.raw.s_ee,R.raw.s_eee}, {R.raw.s_f,R.raw.s_fff,R.raw.s_ff},
            {R.raw.s_g,R.raw.s_gg,R.raw.s_ggg},{R.raw.s_h,R.raw.s_hh,R.raw.s_hhh}, {R.raw.s_i,R.raw.s_ii,R.raw.s_iii},
            {R.raw.s_j,R.raw.s_jj,R.raw.s_jjj},{R.raw.s_k,R.raw.s_kk,R.raw.s_kkk}, {R.raw.s_l,R.raw.s_ll,R.raw.s_lll},
            {R.raw.s_m,R.raw.s_mm,R.raw.s_mmm},{R.raw.s_n,R.raw.s_nn,R.raw.s_nnn}, {R.raw.s_o,R.raw.s_oo,R.raw.s_ooo},
            {R.raw.s_p,R.raw.s_pp,R.raw.s_ppp},{R.raw.s_q,R.raw.s_qq,R.raw.s_qqq}, {R.raw.s_r,R.raw.s_rr,R.raw.s_rrr},
            {R.raw.s_t,R.raw.s_tt,R.raw.s_ttt},{R.raw.s_u,R.raw.s_uu,R.raw.s_uuu},
            {R.raw.s_w,R.raw.s_ww,R.raw.s_www},{R.raw.s_x,R.raw.s_xx,R.raw.s_xxx}, {R.raw.s_y,R.raw.s_yy,R.raw.s_yyy},
            {R.raw.s_z,R.raw.s_zz,R.raw.s_zzz},{R.raw.s_za,R.raw.s_zaa,R.raw.s_zaaa}, {R.raw.s_zb,R.raw.s_zbb,R.raw.s_zbbb},
            {R.raw.s_zc,R.raw.s_zcc,R.raw.s_zccc}, {R.raw.s_zd,R.raw.s_zdd,R.raw.s_zddd},{R.raw.s_ze,R.raw.s_zee,R.raw.s_zeee}};




    public int soundFullSob[]={R.raw.akash,R.raw.singho,R.raw.janala,R.raw.langol,R.raw.daktar,
            R.raw.shikkhok,R.raw.belun,R.raw.robot,R.raw.kathal,R.raw.valluk,R.raw.morog,R.raw.shiyal,R.raw.gajor,R.raw.pipra,R.raw.sebika,
            R.raw.fanush,R.raw.dolna,R.raw.bokul,R.raw.doyel,R.raw.goyna,R.raw.chagol,R.raw.palok,R.raw.agun,R.raw.potrika,R.raw.choshma,
            R.raw.rabar,R.raw.prokiti,R.raw.jongol,R.raw.shapla};


    public int mAnswers[][]={  {R.drawable.s_o_one,R.drawable.s_o_two,R.drawable.s_o_three},
            {R.drawable.s_o_four,R.drawable.s_o_five,R.drawable.s_o_six},
            {R.drawable.s_o_seven,R.drawable.s_o_eight,R.drawable.s_o_nine},
            {R.drawable.s_o_ten,R.drawable.s_o_eleven,R.drawable.s_o_twelve},
            {R.drawable.s_o_thridteen,R.drawable.s_o_fourteen,R.drawable.s_o_fifteen},
            {R.drawable.s_o_sixteen,R.drawable.s_o_seventeen,R.drawable.s_o_eighteen},
            {R.drawable.s_o_nineteen,R.drawable.s_o_twenty,R.drawable.s_o_twenty_one},
            {R.drawable.s_o_twenty_two,R.drawable.s_o_twenty_three,R.drawable.s_o_twenty_four},
            {R.drawable.s_o_twenty_five,R.drawable.s_o_twenty_six,R.drawable.s_o_twenty_seven},
            {R.drawable.s_o_twenty_eight,R.drawable.s_o_twenty_nine, R.drawable.s_o_thirty},

            {R.drawable.s_o_thirty_one,R.drawable.s_o_thirty_two,R.drawable.s_o_thirty_three},
            {R.drawable.s_o_thirty_four,R.drawable.s_o_thirty_five,R.drawable.s_o_thirty_six},
            {R.drawable.s_o_thirty_seven,R.drawable.s_o_thirty_eight,R.drawable.s_o_thirty_nine},
            {R.drawable.s_o_forty,R.drawable.s_o_forty_one,R.drawable.s_o_forty_two},
            {R.drawable.s_o_forty_three,R.drawable.s_o_forty_four,R.drawable.s_o_forty_five},
            {R.drawable.s_o_forty_six,R.drawable.s_o_forty_seven,R.drawable.s_o_forty_eight},
            {R.drawable.s_o_forty_nine,R.drawable.s_o_fifty,R.drawable.s_o_fifty_one},
            {R.drawable.s_o_fifty_two,R.drawable.s_o_fifty_three,R.drawable.s_o_fifty_four},
            {R.drawable.s_o_fifty_five,R.drawable.s_o_fifty_six,R.drawable.s_o_fifty_seven},
            {R.drawable.s_o_fifty_eight,R.drawable.s_o_fifty_nine, R.drawable.s_o_sixty},


           // {R.drawable.s_o_sixty_one,R.drawable.s_o_sixty_two,R.drawable.s_o_sixty_three},
            {R.drawable.s_o_sixty_four,R.drawable.s_o_sixty_five,R.drawable.s_o_sixty_six},
            {R.drawable.s_o_sixty_seven,R.drawable.s_o_sixty_eight,R.drawable.s_o_sixty_nine},
            {R.drawable.s_o_seventy,R.drawable.s_o_seventy_one,R.drawable.s_o_seventy_two},
            {R.drawable.s_o_seventy_three,R.drawable.s_o_seventy_four,R.drawable.s_o_seventy_five},
            {R.drawable.s_o_seventy_six,R.drawable.s_o_seventy_seven,R.drawable.s_o_seventy_eight},
            {R.drawable.s_o_seventy_nine,R.drawable.s_o_eighty,R.drawable.s_o_eight_one},
            {R.drawable.s_o_eighty_two,R.drawable.s_o_eighty_three,R.drawable.s_o_eighty_four},
            {R.drawable.s_o_eighty_five,R.drawable.s_o_eighty_six,R.drawable.s_o_eighty_seven},
            {R.drawable.s_o_eighty_eight,R.drawable.s_o_eighty_nine,R.drawable.s_o_ninety}};


    public int dropItem[][]={{R.id.shobdo_choice_three,R.id.shobdo_choice_two,R.id.shobdo_choice_one},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_one,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_three,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_three,R.id.shobdo_choice_one},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_one,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_two,R.id.shobdo_choice_one},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_one,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_three,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_two,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_one,R.id.shobdo_choice_three},


            {R.id.shobdo_choice_two,R.id.shobdo_choice_three,R.id.shobdo_choice_one},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_one,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_three,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_one,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_one,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_two,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_one,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_two,R.id.shobdo_choice_one},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_three,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_one,R.id.shobdo_choice_three},

           // {R.id.shobdo_choice_two,R.id.shobdo_choice_three,R.id.shobdo_choice_one},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_two,R.id.shobdo_choice_one},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_three,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_three,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_one,R.id.shobdo_choice_two},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_one,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_one,R.id.shobdo_choice_two,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_two,R.id.shobdo_choice_one},
            {R.id.shobdo_choice_two,R.id.shobdo_choice_one,R.id.shobdo_choice_three},
            {R.id.shobdo_choice_three,R.id.shobdo_choice_two,R.id.shobdo_choice_one}};



    AlertDialog.Builder alertDialogBuilder;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shobdo_ghoton);
        alertDialogBuilder = new AlertDialog.Builder(this);



       // mInterstitialAd = new InterstitialAd(this);

        relativeLayout_shobdho=(RelativeLayout)findViewById(R.id.layout_shobdho);

       shobNext=(Button)findViewById(R.id.shobdho_next);
       shobPrevious=(Button)findViewById(R.id.shobdho_previous);

       home_shob=(Button)findViewById(R.id.shobdho_home);
       home_shob.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {

              // mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));



               // Load ads into Interstitial Ads
              // mInterstitialAd.loadAd(adRequest1);



               startActivity(new Intent(ShobdoGhoton.this, MainActivity.class));
               stopService(new Intent(ShobdoGhoton.this,SoundService.class));
           }
       });

        close_shob=(Button)findViewById(R.id.shobdho_close);
        close_shob.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (countDownTimer_shob!=null){
                    countDownTimer_shob.cancel();
                }

                //mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));



                // Load ads into Interstitial Ads
              //  mInterstitialAd.loadAd(adRequest1);



                startActivity(new Intent(ShobdoGhoton.this, Agdumbagdum.class));
                stopService(new Intent(ShobdoGhoton.this,SoundService.class));
            }
        });


        myAnim_sobdho= AnimationUtils.loadAnimation(this, R.anim.bounce);
        fadeOut_shobdho = AnimationUtils.loadAnimation(this, R.anim.fade_out);
        MyBounceInterpolator interpolator = new MyBounceInterpolator(0.2, 20);
        myAnim_sobdho.setInterpolator(interpolator);

        shobdo_option1 = (ImageView) findViewById(R.id.shobdo_option_one);
        shobdo_option2 = (ImageView) findViewById(R.id.shobdo_option_two);
        shobdo_option3 = (ImageView) findViewById(R.id.shobdo_option_three);
       // shobdo_option4 = (ImageView) findViewById(R.id.puzzel_four);

        shobdo_choice1 = (ImageView) findViewById(R.id.shobdo_choice_one);
        shobdo_choice2 = (ImageView) findViewById(R.id.shobdo_choice_two);
        shobdo_choice3 = (ImageView) findViewById(R.id.shobdo_choice_three);
       // choice4 = (ImageView) findViewById(R.id.option_four);

       shobdo_choice1.setOnTouchListener(new ChoiceTouchListener());
       shobdo_choice2.setOnTouchListener(new ChoiceTouchListener());
        shobdo_choice3.setOnTouchListener(new ChoiceTouchListener());
       // choice4.setOnTouchListener(new PuzzelActivity.ChoiceTouchListener());

        //set drag listeners
        shobdo_option1.setOnDragListener(new ChoiceDragListener());
        shobdo_option2.setOnDragListener(new ChoiceDragListener());
        shobdo_option3.setOnDragListener(new ChoiceDragListener());
       // option4.setOnDragListener(new PuzzelActivity.ChoiceDragListener());
        shobNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              //  shobNext.startAnimation(myAnim);

                if (count<mQuestionNumber-1) {
                    count++;
                    updateQuestion(count);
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

                                            startActivity(new Intent(ShobdoGhoton.this,MainActivity.class));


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

        shobPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (count>0) {
                    count--;
                    updateQuestion(count);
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


        updateQuestion(count);

    }



    private final class ChoiceTouchListener implements View.OnTouchListener {
        @SuppressLint("NewApi")
        @Override
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == MotionEvent.ACTION_DOWN) {

        /*    * Drag details: we only need default behavior
             * - clip data could be set to pass data as part of drag
             * - shadow can be tailored  */

                ClipData data = ClipData.newPlainText("", "");
                View.DragShadowBuilder shadowBuilder = new View.DragShadowBuilder(view);
                //start dragging the item touched
                view.startDrag(data, shadowBuilder, view, 0);
                return true;
            } else {
                return false;
            }
        }
    }





    @SuppressLint("NewApi")
    private class ChoiceDragListener implements View.OnDragListener {

        @Override
        public boolean onDrag(View v, DragEvent event) {

            switch (event.getAction()) {
                case DragEvent.ACTION_DRAG_STARTED:
                    //no action necessary
                    break;
                case DragEvent.ACTION_DRAG_ENTERED:
                    //no action necessary
                    break;
                case DragEvent.ACTION_DRAG_EXITED:
                    //no action necessary
                    break;
                case DragEvent.ACTION_DROP:

                    //handle the dragged view being dropped over a drop view
                    View view = (View) event.getLocalState();

                    //view dragged item is being dropped on
                    ImageView dropTarget = (ImageView) v;

                    //view being dragged and dropped
                    ImageView dropped = (ImageView) view;
                    //checking whether first character of dropTarget equals first character of dropped
                    //  if(dropTarget.getText().toString().charAt(0) == dropped.getText().toString().charAt(0))

                    if (dropTarget.getId() == R.id.shobdo_option_one && dropped.getId()==dropItem[count][0]) {
                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mAnswers[count][0]);
                        dropTarget.startAnimation(myAnim_sobdho);

                        Intent service_sound=new Intent(ShobdoGhoton.this, SoundService.class);
                        service_sound.putExtra("sound",soundSob[count][0]);
                        startService(service_sound);

                        //  canvas.drawLine(event.getX(), event.getY(), event.getX(), event.getY(), paint);


                        //  correct.start();
                        //make it bold to highlight the fact that an item has been dropped
                        //  dropTarget.setTypeface(Typeface.DEFAULT_BOLD);
                        //if an item has already been dropped here, there will be a tag
                        Object tag = dropTarget.getTag();
                        //if there is already an item here, set it back visible in its original place
                        if (tag != null) {
                            //the tag is the view id already dropped here
                            int existingID = (Integer) tag;
                            //set the original view visible again
                            findViewById(existingID).setVisibility(View.VISIBLE);
                        }
                        //set the tag in the target view being dropped on - to the ID of the view being dropped
                        dropTarget.setTag(dropped.getId());
                        //remove setOnDragListener by setting OnDragListener to null, so that no further drag & dropping on this TextView can be done
                        dropTarget.setOnDragListener(null);

                    } else if (dropTarget.getId() == R.id.shobdo_option_two && dropped.getId() ==dropItem[count][1]) {

                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mAnswers[count][1]);

                        dropTarget.startAnimation(myAnim_sobdho);


                        Intent service_sound=new Intent(ShobdoGhoton.this, SoundService.class);
                        service_sound.putExtra("sound",soundSob[count][1]);
                        startService(service_sound);
                        // correct.start();
                        //make it bold to highlight the fact that an item has been dropped
                        //  dropTarget.setTypeface(Typeface.DEFAULT_BOLD);
                        //if an item has already been dropped here, there will be a tag
                        Object tag = dropTarget.getTag();
                        //if there is already an item here, set it back visible in its original place
                        if (tag != null) {
                            //the tag is the view id already dropped here
                            int existingID = (Integer) tag;

                            //set the original view visible again
                            findViewById(existingID).setVisibility(View.VISIBLE);
                        }
                        //set the tag in the target view being dropped on - to the ID of the view being dropped
                        dropTarget.setTag(dropped.getId());
                        //remove setOnDragListener by setting OnDragListener to null, so that no further drag & dropping on this TextView can be done
                        dropTarget.setOnDragListener(null);


                    } else if (dropTarget.getId() == R.id.shobdo_option_three && dropped.getId() ==dropItem[count][2]) {


                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mAnswers[count][2]);
                        dropTarget.startAnimation(myAnim_sobdho);


                            Intent service_sound=new Intent(ShobdoGhoton.this, SoundService.class);
                            service_sound.putExtra("sound",soundSob[count][2]);
                            startService(service_sound);

                            countDownTimer_shob=new CountDownTimer(1500,1000) {
                                @Override
                                public void onTick(long millisUntilFinished) {
                                    isRunning=true;

                                }

                                @Override
                                public void onFinish() {
                                    isRunning=false;

                                    Intent sob_sound=new Intent(ShobdoGhoton.this, SoundService.class);
                                    sob_sound.putExtra("sound",soundFullSob[count]);
                                    startService(sob_sound);

                                }

                            }.start();




                        Object tag = dropTarget.getTag();
                        //if there is already an item here, set it back visible in its original place
                        if (tag != null) {
                            //the tag is the view id already dropped here
                            int existingID = (Integer) tag;
                            //set the original view visible again
                            findViewById(existingID).setVisibility(View.VISIBLE);
                        }
                        //set the tag in the target view being dropped on - to the ID of the view being dropped
                        dropTarget.setTag(dropped.getId());
                        //remove setOnDragListener by setting OnDragListener to null, so that no further drag & dropping on this TextView can be done
                        dropTarget.setOnDragListener(null);

                    } else {

                        Intent service_sound=new Intent(ShobdoGhoton.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.avabeno);
                        startService(service_sound);

                        //  tryagain.start();
                        //displays message if first character of dropTarget is not equal to first character of dropped
                        //  Toast.makeText(DragDrop.this, dropTarget.getText().toString() + "is not " + dropped.getText().toString(), Toast.LENGTH_LONG).show();
                    }

                    break;
                case DragEvent.ACTION_DRAG_ENDED:
                    //no action necessary



                    break;
                default:
                    break;
            }
            return true;
        }
    }

    private void updateQuestion(int num) {

        shobdo_choice1.setImageResource(mQuestionLibrary.getChioce1(num));
        shobdo_choice1.startAnimation(myAnim_sobdho);
        shobdo_choice2.setImageResource(mQuestionLibrary.getChioce2(num));
        shobdo_choice2.startAnimation(myAnim_sobdho);
        shobdo_choice3.setImageResource(mQuestionLibrary.getChioce3(num));
        shobdo_choice3.startAnimation(myAnim_sobdho);

        shobdo_choice1.setVisibility(ImageView.VISIBLE);
        shobdo_choice2.setVisibility(ImageView.VISIBLE);
        shobdo_choice3.setVisibility(ImageView.VISIBLE);


      //  relativeLayout_shobdho.setVisibility(View.VISIBLE);


      //  option1.startAnimation(myAnim);
      //  option2.startAnimation(myAnim);
      //  option3.startAnimation(myAnim);


        shobdo_option1.setBackground(null);
        shobdo_option2.setBackground(null);
        shobdo_option3.setBackground(null);

        shobdo_option1.setImageResource(mQuestionLibrary.getOption1(num));
        shobdo_option1.startAnimation(myAnim_sobdho);
        shobdo_option2.setImageResource(mQuestionLibrary.getOption2(num));
        shobdo_option2.startAnimation(myAnim_sobdho);
        shobdo_option3.setImageResource(mQuestionLibrary.getOption3(num));
        shobdo_option3.startAnimation(myAnim_sobdho);



        shobdo_option1.setTag(null);
        shobdo_option2.setTag(null);
        shobdo_option3.setTag(null);

        shobdo_option1.setOnDragListener(new ChoiceDragListener());
        shobdo_option2.setOnDragListener(new ChoiceDragListener());
        shobdo_option3.setOnDragListener(new ChoiceDragListener());




    }


}
