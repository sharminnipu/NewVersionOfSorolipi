package com.dragonappstudio.sorolipi.Agdumbagdum;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.dragonappstudio.sorolipi.Game.PuzzelActivity;
import com.dragonappstudio.sorolipi.GenaralKnowledge.GK_fol;
import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.Model.ElomeloQuestion;
import com.dragonappstudio.sorolipi.Model.QuestionLibrary;
import com.dragonappstudio.sorolipi.Mojarchora.MojarChoraActivity;
import com.dragonappstudio.sorolipi.MyBounceInterpolator;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;



public class AloMeloShobdo extends AppCompatActivity {



    private ImageView elo_option1, elo_option2, elo_option3,elo_choice1, elo_choice2, elo_choice3;

    Button eloNext,eloBack,eloRepeat,eloHome,eloClose;

    Animation myAnim,fadeOut;


    //InterstitialAd mInterstitialAd;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    int elo_count=0;
    private ElomeloQuestion mchoice_elo = new ElomeloQuestion();
    private int mchoiceNumber = mchoice_elo.eloChoice.length;

    AlertDialog.Builder alertDialogBuilder;

    public int eloAnswers[][]={  {R.drawable.elo_a,R.drawable.elo_aa,R.drawable.elo_aaa},
            {R.drawable.elo_b,R.drawable.elo_bb,R.drawable.elo_bbb},
            {R.drawable.elo_c,R.drawable.elo_cc,R.drawable.elo_ccc},
            {R.drawable.elo_d,R.drawable.elo_dd,R.drawable.elo_ddd},
            {R.drawable.elo_e,R.drawable.elo_ee,R.drawable.elo_eee},
            {R.drawable.elo_f,R.drawable.elo_ff,R.drawable.elo_fff},
            {R.drawable.elo_g,R.drawable.elo_gg,R.drawable.elo_ggg},
            {R.drawable.elo_h,R.drawable.elo_hh,R.drawable.elo_hhh,},
            {R.drawable.elo_i,R.drawable.elo_ii,R.drawable.elo_iii},
            {R.drawable.elo_j, R.drawable.elo_jj,R.drawable.elo_jjj},

            {R.drawable.elo_k,R.drawable.elo_kk,R.drawable.elo_kkk},
            {R.drawable.elo_l,R.drawable.elo_ll,R.drawable.elo_lll},
            {R.drawable.elo_m,R.drawable.elo_mm,R.drawable.elo_mmm},
            {R.drawable.elo_n,R.drawable.elo_nn,R.drawable.elo_nnn},
            {R.drawable.elo_o,R.drawable.elo_oo,R.drawable.elo_ooo},
            {R.drawable.elo_p,R.drawable.elo_pp,R.drawable.elo_ppp},
            {R.drawable.elo_q,R.drawable.elo_qq,R.drawable.elo_qqq},
            {R.drawable.elo_r,R.drawable.elo_rr,R.drawable.elo_rrr},
            {R.drawable.elo_s,R.drawable.elo_ss,R.drawable.elo_sss},
            {R.drawable.elo_t, R.drawable.elo_tt,R.drawable.elo_ttt},


            {R.drawable.elo_u,R.drawable.elo_uu,R.drawable.elo_uuu},
            {R.drawable.elo_v,R.drawable.elo_vv,R.drawable.elo_vvv},
            {R.drawable.elo_w,R.drawable.elo_ww,R.drawable.elo_www},
            {R.drawable.elo_x,R.drawable.elo_xx,R.drawable.elo_xxx},
            {R.drawable.elo_y,R.drawable.elo_yy,R.drawable.elo_yyy},
            {R.drawable.elo_z,R.drawable.elo_zz,R.drawable.elo_zzz},
            {R.drawable.elo_ab,R.drawable.elo_aabb,R.drawable.elo_aaabbb},
            {R.drawable.elo_ac,R.drawable.elo_aacc,R.drawable.elo_aaaccc},
            {R.drawable.elo_ad,R.drawable.elo_aadd,R.drawable.elo_aaaddd},
            {R.drawable.elo_ae, R.drawable.elo_aaee,R.drawable.elo_aaaeee,}};


    public int elo_dropItem[][]={{R.id.alomelo_choice_two,R.id.alomelo_choice_three,R.id.alomelo_choice_one},
            {R.id.alomelo_choice_two,R.id.alomelo_choice_one,R.id.alomelo_choice_three},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_one,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_two,R.id.alomelo_choice_one},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_two,R.id.alomelo_choice_one,R.id.alomelo_choice_three},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_one,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_two,R.id.alomelo_choice_three,R.id.alomelo_choice_one},


            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_one,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_two,R.id.alomelo_choice_three,R.id.alomelo_choice_one},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_one,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_two,R.id.alomelo_choice_one,R.id.alomelo_choice_three},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_two,R.id.alomelo_choice_one},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_one,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},

            {R.id.alomelo_choice_three,R.id.alomelo_choice_one,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_two,R.id.alomelo_choice_three},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_one,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_two,R.id.alomelo_choice_three,R.id.alomelo_choice_one},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_two,R.id.alomelo_choice_one,R.id.alomelo_choice_three},
            {R.id.alomelo_choice_one,R.id.alomelo_choice_three,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_three,R.id.alomelo_choice_one,R.id.alomelo_choice_two},
            {R.id.alomelo_choice_two,R.id.alomelo_choice_three,R.id.alomelo_choice_one}};


RelativeLayout relativeLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alo_melo_shobdo);

        relativeLayout=(RelativeLayout)findViewById(R.id.layout_rely);

        alertDialogBuilder = new AlertDialog.Builder(this);


      //  mInterstitialAd = new InterstitialAd(this);

        Intent service_sound=new Intent(AloMeloShobdo.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.alomelo_sound);
        startService(service_sound);

        myAnim= AnimationUtils.loadAnimation(this, R.anim.bounce);
        fadeOut = AnimationUtils.loadAnimation(this, R.anim.fade_out);

        MyBounceInterpolator interpolator = new MyBounceInterpolator(0.2, 20);
        myAnim.setInterpolator(interpolator);



        eloNext=(Button) findViewById(R.id.alo_next);
        eloBack=(Button) findViewById(R.id.alo_previous);
        eloRepeat=(Button) findViewById(R.id.alo_repeat);
        eloRepeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent service_sound=new Intent(AloMeloShobdo.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.alomelo_sound);
                startService(service_sound);

            }
        });
        eloHome=(Button) findViewById(R.id.alo_home);
        eloHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));


                // Load ads into Interstitial Ads
               // mInterstitialAd.loadAd(adRequest1);

                startActivity(new Intent(AloMeloShobdo.this, MainActivity.class));
                stopService(new Intent(AloMeloShobdo.this,SoundService.class));
            }
        });
        eloClose=(Button) findViewById(R.id.alo_close);
        eloClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

               // mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));



                // Load ads into Interstitial Ads
               // mInterstitialAd.loadAd(adRequest1);


                startActivity(new Intent(AloMeloShobdo.this, Agdumbagdum.class));
                stopService(new Intent(AloMeloShobdo.this,SoundService.class));

            }
        });

        elo_option1 = (ImageView) findViewById(R.id.alomelo_option_one);
        elo_option2 = (ImageView) findViewById(R.id.alomelo_option_two);
        elo_option3 = (ImageView) findViewById(R.id.alomelo_option_three);
        // shobdo_option4 = (ImageView) findViewById(R.id.puzzel_four);

        elo_choice1 = (ImageView) findViewById(R.id.alomelo_choice_one);
        elo_choice2 = (ImageView) findViewById(R.id.alomelo_choice_two);
        elo_choice3 = (ImageView) findViewById(R.id.alomelo_choice_three);
        // choice4 = (ImageView) findViewById(R.id.option_four);

        elo_choice1.setOnTouchListener(new ChoiceTouchListener());
        elo_choice2.setOnTouchListener(new ChoiceTouchListener());
        elo_choice3.setOnTouchListener(new ChoiceTouchListener());
        // choice4.setOnTouchListener(new PuzzelActivity.ChoiceTouchListener());

        //set drag listeners
        elo_option1.setOnDragListener(new ChoiceDragListener());
        elo_option2.setOnDragListener(new ChoiceDragListener());
        elo_option3.setOnDragListener(new ChoiceDragListener());

        updateQuestion(elo_count);

        eloNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (elo_count<mchoiceNumber-1) {
                    elo_count++;
                    updateQuestion(elo_count);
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

                                            startActivity(new Intent(AloMeloShobdo.this,MainActivity.class));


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


                eloRepeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(AloMeloShobdo.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.alomelo_sound);
                        startService(service_sound);

                    }
                });
            }
        });

        eloBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (elo_count>0) {
                    elo_count--;
                    updateQuestion(elo_count);
                }
                else {
                    alertDialogBuilder.setTitle("এখানে থেকেই শুরু ধন্যবাদ!!");
                    alertDialogBuilder
                            .setMessage("");


                    AlertDialog alertDialog = alertDialogBuilder.create();
                    alertDialog.show();
                }


                eloRepeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(AloMeloShobdo.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.alomelo_sound);
                        startService(service_sound);

                    }
                });
            }
        });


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
                    ImageView dropTarget_one = (ImageView) v;
                    ImageView dropTarget_two = (ImageView) v;
                    //view being dragged and dropped
                    ImageView dropped = (ImageView) view;
                    //checking whether first character of dropTarget equals first character of dropped
                    //  if(dropTarget.getText().toString().charAt(0) == dropped.getText().toString().charAt(0))

                    if (dropTarget.getId() == R.id.alomelo_option_one && dropped.getId()==elo_dropItem[elo_count][0]) {
                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(eloAnswers[elo_count][0]);
                        dropTarget.startAnimation(myAnim);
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

                    } else if (dropTarget_one.getId() == R.id.alomelo_option_two && dropped.getId() ==elo_dropItem[elo_count][1]) {

                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget_one.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget_one.setBackgroundResource(eloAnswers[elo_count][1]);
                        dropTarget_one.startAnimation(myAnim);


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


                    } else if (dropTarget_two.getId()==R.id.alomelo_option_three && dropped.getId()==elo_dropItem[elo_count][2]) {


                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget_two.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget_two.setBackgroundResource(eloAnswers[elo_count][2]);
                        dropTarget_two.startAnimation(myAnim);

                        Intent service_sound=new Intent(AloMeloShobdo.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.khubsundor);
                        startService(service_sound);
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

                    } else {

                        Intent service_sound=new Intent(AloMeloShobdo.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.holona);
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
        // spelling_img.setImageResource(mQuestionLibrary.getQuestion(num));
        // spelling_img.startAnimation(pulse_ani);

       /* Intent spelling_sound=new Intent(SpellingActivity.this, SoundService.class);
        spelling_sound.putExtra("sound",mSound[num]);
        startService(spelling_sound);  */

        elo_choice1.setImageResource(mchoice_elo.geteloChioce1(num));
        elo_choice1.startAnimation(myAnim);
        elo_choice2.setImageResource(mchoice_elo.geteloChioce2(num));
        elo_choice2.startAnimation(myAnim);
        elo_choice3.setImageResource(mchoice_elo.geteloChioce3(num));
        elo_choice3.startAnimation(myAnim);

        elo_choice1.setVisibility(ImageView.VISIBLE);
        elo_choice2.setVisibility(ImageView.VISIBLE);
        elo_choice3.setVisibility(ImageView.VISIBLE);

//relativeLayout.setVisibility(View.VISIBLE);
        //  option1.startAnimation(myAnim);
        //  option2.startAnimation(myAnim);
        //  option3.startAnimation(myAnim);


        elo_option1.setBackground(null);
        elo_option2.setBackground(null);
        elo_option3.setBackground(null);

        elo_option1.setImageResource(R.drawable.blank_box);
        elo_option2.setImageResource(R.drawable.blank_box);
        elo_option3.setImageResource(R.drawable.blank_box);



        elo_option1.setTag(null);
        elo_option2.setTag(null);
        elo_option3.setTag(null);

        elo_option1.setOnDragListener(new ChoiceDragListener());
        elo_option2.setOnDragListener(new ChoiceDragListener());
        elo_option3.setOnDragListener(new ChoiceDragListener());




    }



}
