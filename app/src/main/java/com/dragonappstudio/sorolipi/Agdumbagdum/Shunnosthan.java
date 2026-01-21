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
import android.widget.RelativeLayout;

import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.Model.ShunnoSthan;
import com.dragonappstudio.sorolipi.MyBounceInterpolator;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;



public class Shunnosthan extends AppCompatActivity {


    private ImageView shunno_option1, shunno_option2, shunno_option3,shunno_option4,shunno_option5,
            shunno_choice1, shunno_choice2, shunno_choice3,shunno_choice4;

    Button shunnoNext,shunnoPrevious,shunnoHome,shunnoClose,shunnoRepeat;

    RelativeLayout relativeLayout_sunno;
    Animation myAnim_sunno,fadeOut_sunno;

   // InterstitialAd mInterstitialAd;

    AlertDialog.Builder alertDialogBuilder;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    int shunno_count=0;
    private ShunnoSthan mQuestionShunno = new ShunnoSthan();
    private int mQuestionNumber = mQuestionShunno.mQuestion.length;

    public int mAnswersShunno[]={R.drawable.s_aa,R.drawable.s_cc,R.drawable.s_ee,R.drawable.s_gg,
            R.drawable.s_ii,R.drawable.s_kk,R.drawable.s_mm,R.drawable.s_oo,
            R.drawable.s_qq,R.drawable.s_ss,R.drawable.s_uu,R.drawable.s_ww,
            R.drawable.s_yy,R.drawable.s_aabb,R.drawable.s_aaff,R.drawable.s_aahh,
            R.drawable.s_aajj,R.drawable.s_aall,R.drawable.s_aann,R.drawable.s_aapp,
            R.drawable.s_aarr,R.drawable.s_aatt};


    public int shunno_dropItem[]={R.id.plus_option_two,R.id.plus_option_three,R.id.plus_option_four,R.id.plus_option_three,
            R.id.plus_option_two,R.id.plus_option_one,R.id.plus_option_four,
            R.id.plus_option_two,R.id.plus_option_three,R.id.plus_option_one,
            R.id.plus_option_three,R.id.plus_option_two,R.id.plus_option_four,
            R.id.plus_option_one,R.id.plus_option_three,R.id.plus_option_two,R.id.plus_option_four,
            R.id.plus_option_one,R.id.plus_option_three,R.id.plus_option_two,R.id.plus_option_three,R.id.plus_option_four};




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shunnosthan);
        alertDialogBuilder = new AlertDialog.Builder(this);

      //  mInterstitialAd = new InterstitialAd(this);


        myAnim_sunno= AnimationUtils.loadAnimation(this, R.anim.bounce);
        fadeOut_sunno = AnimationUtils.loadAnimation(this, R.anim.fade_out);

        shunnoClose=(Button)findViewById(R.id.sunno_close);
        shunnoClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              //  mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));



                // Load ads into Interstitial Ads
                //mInterstitialAd.loadAd(adRequest1);



                startActivity(new Intent(Shunnosthan.this,Agdumbagdum.class));
                stopService(new Intent(Shunnosthan.this,SoundService.class));

            }
        });

        relativeLayout_sunno=(RelativeLayout)findViewById(R.id.layout_sunno);



        MyBounceInterpolator interpolator = new MyBounceInterpolator(0.2, 20);
        myAnim_sunno.setInterpolator(interpolator);


        shunnoNext=(Button) findViewById(R.id.sunno_next);

        shunnoPrevious=(Button) findViewById(R.id.sunno_previous);


        Intent service_sound=new Intent(Shunnosthan.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.sunno_sound);
        startService(service_sound);


        shunnoHome=(Button) findViewById(R.id.sunno_home);
        shunnoHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               // mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));



                // Load ads into Interstitial Ads
               // mInterstitialAd.loadAd(adRequest1);



                startActivity(new Intent(Shunnosthan.this, MainActivity.class));
                stopService(new Intent(Shunnosthan.this,SoundService.class));
            }
        });




        shunnoRepeat=(Button) findViewById(R.id.sunno_repeat);
        shunnoRepeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent service_sound=new Intent(Shunnosthan.this, SoundService.class);
                service_sound.putExtra("sound",R.raw.sunno_sound);
                startService(service_sound);


            }
        });

        shunno_option1 = (ImageView) findViewById(R.id.plus_one);
        shunno_option2 = (ImageView) findViewById(R.id.plus_two);
        shunno_option3 = (ImageView) findViewById(R.id.plus_three);
        shunno_option4 = (ImageView) findViewById(R.id.plus_four);
        shunno_option5 = (ImageView) findViewById(R.id.plus_five);

        shunno_choice1 = (ImageView) findViewById(R.id.plus_option_one);
        shunno_choice2 = (ImageView) findViewById(R.id.plus_option_two);
        shunno_choice3 = (ImageView) findViewById(R.id.plus_option_three);
        shunno_choice4 = (ImageView) findViewById(R.id.plus_option_four);

        shunno_choice1.setOnTouchListener(new ChoiceTouchListener());
        shunno_choice2.setOnTouchListener(new ChoiceTouchListener());
        shunno_choice3.setOnTouchListener(new ChoiceTouchListener());
        shunno_choice4.setOnTouchListener(new ChoiceTouchListener());



        shunno_option5.setOnDragListener(new ChoiceDragListener());
        shunnoNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (shunno_count<mQuestionNumber-1) {
                    shunno_count++;
                    updateQuestion(shunno_count);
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

                                            startActivity(new Intent(Shunnosthan.this,MainActivity.class));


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


                shunnoRepeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Shunnosthan.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.sunno_sound);
                        startService(service_sound);


                    }
                });
            }
        });

        shunnoPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (shunno_count>0) {
                    shunno_count--;
                    updateQuestion(shunno_count);
                }
                else {
                    alertDialogBuilder.setTitle("এখানে থেকেই শুরু ধন্যবাদ!!");
                    alertDialogBuilder
                            .setMessage("");


                    AlertDialog alertDialog = alertDialogBuilder.create();
                    alertDialog.show();
                }


                shunnoRepeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(Shunnosthan.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.sunno_sound);
                        startService(service_sound);


                    }
                });
            }
        });


        updateQuestion(shunno_count);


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

                    if (dropTarget.getId() == R.id.plus_five && dropped.getId()==shunno_dropItem[shunno_count]) {
                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);

                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mAnswersShunno[shunno_count]);
                        dropTarget.startAnimation(myAnim_sunno);

                        fadeOutAndHideImage(relativeLayout_sunno);
                        //  canvas.drawLine(event.getX(), event.getY(), event.getX(), event.getY(), paint);

                        Intent service_sound=new Intent(Shunnosthan.this, SoundService.class);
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

                    }  else {

                        Intent service_sound=new Intent(Shunnosthan.this, SoundService.class);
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

        shunno_choice1.setImageResource(mQuestionShunno.getshunnoChioce1(num));
        shunno_choice2.setImageResource(mQuestionShunno.getshunnoChioce2(num));
        shunno_choice3.setImageResource(mQuestionShunno.getshunnoChioce3(num));
        shunno_choice4.setImageResource(mQuestionShunno.getshunnoChioce4(num));

        shunno_choice1.setVisibility(ImageView.VISIBLE);
        shunno_choice2.setVisibility(ImageView.VISIBLE);
        shunno_choice3.setVisibility(ImageView.VISIBLE);
        shunno_choice4.setVisibility(ImageView.VISIBLE);

        relativeLayout_sunno.setVisibility(View.VISIBLE);


        //  option1.startAnimation(myAnim);
        //  option2.startAnimation(myAnim);
        //  option3.startAnimation(myAnim);


        shunno_option1.setBackground(null);
        shunno_option2.setBackground(null);
        shunno_option3.setBackground(null);
        shunno_option4.setBackground(null);
        shunno_option5.setBackground(null);

        shunno_option1.setImageResource(mQuestionShunno.getQuestion3(num));
        shunno_option1.startAnimation(myAnim_sunno);
        shunno_option2.setImageResource(mQuestionShunno.getQuestion1(num));
        shunno_option2.startAnimation(myAnim_sunno);
        shunno_option3.setImageResource(mQuestionShunno.getQuestion2(num));
        shunno_option3.startAnimation(myAnim_sunno);
        shunno_option4.setImageResource(mQuestionShunno.getQuestion4(num));
        shunno_option4.startAnimation(myAnim_sunno);
        shunno_option5.setImageResource(R.drawable.blank_box);



        shunno_option1.setTag(null);
        shunno_option2.setTag(null);
        shunno_option3.setTag(null);
        shunno_option4.setTag(null);
        shunno_option5.setTag(null);

        shunno_option5.setOnDragListener(new ChoiceDragListener());


    }

    private void fadeOutAndHideImage(final RelativeLayout relativeLayout)
    {
        Animation fadeOut = new AlphaAnimation(1, 0);
        fadeOut.setInterpolator(new AccelerateInterpolator());
        fadeOut.setDuration(1000);

        fadeOut.setAnimationListener(new Animation.AnimationListener()
        {
            public void onAnimationEnd(Animation animation)
            {
                relativeLayout.setVisibility(View.GONE);
            }
            public void onAnimationRepeat(Animation animation) {}
            public void onAnimationStart(Animation animation) {}
        });

        relativeLayout.startAnimation(fadeOut);
    }

}
