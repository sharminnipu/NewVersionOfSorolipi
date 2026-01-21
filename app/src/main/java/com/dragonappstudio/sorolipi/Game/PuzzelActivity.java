package com.dragonappstudio.sorolipi.Game;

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
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.Model.PuzzelQuestionOne;
import com.dragonappstudio.sorolipi.MyBounceInterpolator;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;

public class PuzzelActivity extends AppCompatActivity {


    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

   // InterstitialAd mInterstitialAd;

    AlertDialog.Builder alertDialogBuilder;

    private ImageView option1, option2, option3, option4, choice1, choice2, choice3, choice4;

    private PuzzelQuestionOne mchoice_puzzel_one = new PuzzelQuestionOne();
    private int mchoicePuzzelNumber = mchoice_puzzel_one.mPuzzelChoice.length;

    Button puzzelOneNext,puzzelOnePrevious,puzzelOneClose,puzzelOneHome;

    int puzzelOne_count=0;
    // int i=0;
    public int mPuzzelOneAnswer[][]={{R.drawable.a_puzzel_one,R.drawable.a_puzzel_two,R.drawable.a_puzzel_three,R.drawable.a_puzzel_four},
            {R.drawable.b_puzzel_one,R.drawable.b_puzzel_two,R.drawable.b_puzzel_three,R.drawable.b_puzzel_four},
            {R.drawable.c_puzzel_one,R.drawable.c_puzzel_two,R.drawable.c_puzzel_three,R.drawable.c_puzzel_four},
            {R.drawable.d_puzzel_one,R.drawable.d_puzzel_two,R.drawable.d_puzzel_three,R.drawable.d_puzzel_four},
            {R.drawable.e_puzzel_one,R.drawable.e_puzzel_two,R.drawable.e_puzzel_three,R.drawable.e_puzzel_four}};

    public  int mPuzzelOnedrop[][]={{R.id.option_two,R.id.option_four,R.id.option_one,R.id.option_three},
            {R.id.option_one,R.id.option_three,R.id.option_two,R.id.option_four},
            {R.id.option_four,R.id.option_one,R.id.option_two,R.id.option_three},
            {R.id.option_one,R.id.option_two,R.id.option_four,R.id.option_three},
            {R.id.option_four,R.id.option_three,R.id.option_two,R.id.option_one}};


    LinearLayout linearLayout;

    Animation myAnim_puzzelOne,fadeOut_puzzelOne;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_puzzel);

       // mInterstitialAd = new InterstitialAd(this);

        alertDialogBuilder = new AlertDialog.Builder(this);

        //  linearLayout=(LinearLayout)findViewById(R.id.slider);

        // linearLayout=(LinearLayout)findViewById(R.id.choice_layout);

        puzzelOneNext=(Button)findViewById(R.id.puzzel_next);
        puzzelOneHome=(Button)findViewById(R.id.puzzel_one_home);
        puzzelOneHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(PuzzelActivity.this, MainActivity.class));
            }
        });
        puzzelOneClose=(Button)findViewById(R.id.puzzel_close);
        puzzelOneClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               finish();

            }
        });
        puzzelOnePrevious=(Button)findViewById(R.id.puzzel_previous);

        myAnim_puzzelOne= AnimationUtils.loadAnimation(this, R.anim.bounce);
        fadeOut_puzzelOne = AnimationUtils.loadAnimation(this, R.anim.fade_out);

        MyBounceInterpolator interpolator = new MyBounceInterpolator(0.2, 20);
        myAnim_puzzelOne.setInterpolator(interpolator);


        option1 = (ImageView) findViewById(R.id.puzzel_one);
        option2 = (ImageView) findViewById(R.id.puzzel_two);
        option3 = (ImageView) findViewById(R.id.puzzel_three);
        option4 = (ImageView) findViewById(R.id.puzzel_four);

        choice1 = (ImageView) findViewById(R.id.option_one);
        choice2 = (ImageView) findViewById(R.id.option_two);
        choice3 = (ImageView) findViewById(R.id.option_three);
        choice4 = (ImageView) findViewById(R.id.option_four);

        choice1.setOnTouchListener(new ChoiceTouchListener());
        choice2.setOnTouchListener(new ChoiceTouchListener());
        choice3.setOnTouchListener(new ChoiceTouchListener());
        choice4.setOnTouchListener(new ChoiceTouchListener());

        //set drag listeners
        option1.setOnDragListener(new ChoiceDragListener());
        option2.setOnDragListener(new ChoiceDragListener());
        option3.setOnDragListener(new ChoiceDragListener());
        option4.setOnDragListener(new ChoiceDragListener());

        updateQuestion(puzzelOne_count);


        puzzelOneNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (puzzelOne_count<mchoicePuzzelNumber-1) {
                    puzzelOne_count++;
                    updateQuestion(puzzelOne_count);
                } else {
                    alertDialogBuilder.setTitle("এখানেই শেষ । ধন্যবাদ সাথে থাকার জন্য!!");
                    alertDialogBuilder
                            .setMessage("শুরুর পাতাই যেতে হ্যাঁ ক্লিক করুন!")
                            .setCancelable(false)
                            .setPositiveButton("হ্যাঁ",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {

                                            // startActivity(Soroborno.this,);

                                            startActivity(new Intent(PuzzelActivity.this,MainActivity.class));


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

        puzzelOnePrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (puzzelOne_count>0) {
                    puzzelOne_count--;
                    updateQuestion(puzzelOne_count);
                }  else {
                    alertDialogBuilder.setTitle("এখানে থেকেই শুরু ধন্যবাদ!!");
                    alertDialogBuilder
                            .setMessage("");


                    AlertDialog alertDialog = alertDialogBuilder.create();
                    alertDialog.show();
                }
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
                    ImageView dropTarget_three = (ImageView) v;
                    //view being dragged and dropped
                    ImageView dropped = (ImageView) view;
                    //checking whether first character of dropTarget equals first character of dropped
                    //  if(dropTarget.getText().toString().charAt(0) == dropped.getText().toString().charAt(0))



                    if (dropTarget.getId() == R.id.puzzel_one && dropped.getId() == mPuzzelOnedrop[puzzelOne_count][0]) {
                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mPuzzelOneAnswer[puzzelOne_count][0]);

                        dropTarget.startAnimation(myAnim_puzzelOne);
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

                    } else if (dropTarget_one.getId() == R.id.puzzel_two && dropped.getId() ==mPuzzelOnedrop[puzzelOne_count][1]) {

                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget_one.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget_one.setBackgroundResource(mPuzzelOneAnswer[puzzelOne_count][1]);
                        dropTarget_one.startAnimation(myAnim_puzzelOne);

                        Intent service_sound=new Intent(PuzzelActivity.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.darun);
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


                    } else if (dropTarget_two.getId() == R.id.puzzel_three && dropped.getId() == mPuzzelOnedrop[puzzelOne_count][2]) {


                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget_two.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget_two.setBackgroundResource(mPuzzelOneAnswer[puzzelOne_count][2]);
                        dropTarget_two.startAnimation(myAnim_puzzelOne);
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

                    } else if (dropTarget_three.getId() == R.id.puzzel_four && dropped.getId() == mPuzzelOnedrop[puzzelOne_count][3]) {


                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget_three.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget_three.setBackgroundResource(mPuzzelOneAnswer[puzzelOne_count][3]);
                        dropTarget_three.startAnimation(myAnim_puzzelOne);




                            Intent service_sound=new Intent(PuzzelActivity.this, SoundService.class);
                            service_sound.putExtra("sound",R.raw.chomotkar);
                            startService(service_sound);

                           // fadeOutAndHideImage(linearLayout);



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

                        Intent service_sound=new Intent(PuzzelActivity.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.avabeno);
                        startService(service_sound); }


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


        choice1.setImageResource(mchoice_puzzel_one.getpuzzelChioce1(num));
        choice1.startAnimation(myAnim_puzzelOne);
        choice2.setImageResource(mchoice_puzzel_one.getpuzzelChioce2(num));
        choice2.startAnimation(myAnim_puzzelOne);
        choice3.setImageResource(mchoice_puzzel_one.getpuzzelChioce3(num));
        choice3.startAnimation(myAnim_puzzelOne);
        choice4.setImageResource(mchoice_puzzel_one.getpuzzelChioce4(num));
        choice4.startAnimation(myAnim_puzzelOne);


        choice1.setVisibility(ImageView.VISIBLE);
        choice2.setVisibility(ImageView.VISIBLE);
        choice3.setVisibility(ImageView.VISIBLE);
        choice4.setVisibility(ImageView.VISIBLE);

      //  linearLayout.setVisibility(View.VISIBLE);


        //  option1.startAnimation(myAnim);
        //  option2.startAnimation(myAnim);
        //  option3.startAnimation(myAnim);


        option1.setBackground(null);
        option2.setBackground(null);
        option3.setBackground(null);
        option4.setBackground(null);

        option1.setImageResource(mchoice_puzzel_one.getPuzzelOption1(num));
        option2.setImageResource(mchoice_puzzel_one.getPuzzelOption2(num));
        option3.setImageResource(mchoice_puzzel_one.getPuzzelOption3(num));
        option4.setImageResource(mchoice_puzzel_one.getPuzzelOption4(num));




        option1.setTag(null);
        option2.setTag(null);
        option3.setTag(null);
        option4.setTag(null);

        option1.setOnDragListener(new ChoiceDragListener());
        option2.setOnDragListener(new ChoiceDragListener());
        option3.setOnDragListener(new ChoiceDragListener());
        option4.setOnDragListener(new ChoiceDragListener());




    }



}


