package com.dragonappstudio.sorolipi.Game;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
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

import com.dragonappstudio.sorolipi.Bornoporichoi.Banjonborno;
import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.Model.PuzzelQuestionOne;
import com.dragonappstudio.sorolipi.Model.PuzzelQuestionTwo;
import com.dragonappstudio.sorolipi.MyBounceInterpolator;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;

public class PuzzelTwo extends AppCompatActivity {


    private ImageView optionTwo1, optionTwo2, optionTwo3, optionTwo4,optionTwo5, optionTwo6, choiceTwo1, choiceTwo2, choiceTwo3, choiceTwo4,choiceTwo5, choiceTwo6;

    private PuzzelQuestionTwo mchoice_puzzel_two = new PuzzelQuestionTwo();
    private int mchoicePuzzelNumberTwo = mchoice_puzzel_two.mPuzzelChoiceTwo.length;

    Button puzzelTwoNext,puzzelTwoPrevious,puzzelTwoClose,puzzelTwoHome;

    int puzzelTwo_count=0;

    Animation myAnim_puzzelTwo;

    AlertDialog.Builder alertDialogBuilder;

    public int mPuzzelTwoAnswer[][]={{R.drawable.f_puzzel_one,R.drawable.f_puzzel_two,R.drawable.f_puzzel_three,R.drawable.f_puzzel_four,R.drawable.f_puzzel_five,R.drawable.f_puzzel_six},
            {R.drawable.g_puzzel_one,R.drawable.g_puzzel_two,R.drawable.g_puzzel_three,R.drawable.g_puzzel_four,R.drawable.g_puzzel_five,R.drawable.g_puzzel_six},
            {R.drawable.i_puzzel_one,R.drawable.i_puzzel_two,R.drawable.i_puzzel_three,R.drawable.i_puzzel_four,R.drawable.i_puzzel_five,R.drawable.i_puzzel_six},
            {R.drawable.j_puzzel_one,R.drawable.j_puzzel_two,R.drawable.j_puzzel_three,R.drawable.j_puzzel_four,R.drawable.j_puzzel_five,R.drawable.j_puzzel_six},
            {R.drawable.h_puzzel_one,R.drawable.h_puzzel_two,R.drawable.h_puzzel_three,R.drawable.h_puzzel_four,R.drawable.h_puzzel_five,R.drawable.h_puzzel_six}};

    public  int mPuzzelTwodrop[][]={{R.id.six_option_two,R.id.six_option_four,R.id.six_option_one,R.id.six_option_three,R.id.six_option_six,R.id.six_option_five},
            {R.id.six_option_six,R.id.six_option_five,R.id.six_option_two,R.id.six_option_four,R.id.six_option_three,R.id.six_option_one},
            {R.id.six_option_six,R.id.six_option_two,R.id.six_option_five,R.id.six_option_three,R.id.six_option_one,R.id.six_option_four},
            {R.id.six_option_two,R.id.six_option_three,R.id.six_option_five,R.id.six_option_six,R.id.six_option_one,R.id.six_option_four},
            {R.id.six_option_four,R.id.six_option_six,R.id.six_option_two,R.id.six_option_one,R.id.six_option_five,R.id.six_option_three}};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_puzzel_two);

        alertDialogBuilder = new AlertDialog.Builder(this);

        puzzelTwoNext=(Button)findViewById(R.id.six_next);

        puzzelTwoPrevious=(Button)findViewById(R.id.puzzel_two_previous);
        puzzelTwoHome=(Button)findViewById(R.id.puzzel_two_home);
        puzzelTwoHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(PuzzelTwo.this, MainActivity.class));
            }
        });
        puzzelTwoClose=(Button)findViewById(R.id.puzzel_two_close);
        puzzelTwoClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
               // startActivity(new Intent(PuzzelTwo.this, MainActivity.class));
            }
        });


        myAnim_puzzelTwo= AnimationUtils.loadAnimation(this, R.anim.bounce);
       // fadeOut_puzzelOne = AnimationUtils.loadAnimation(this, R.anim.fade_out);

        MyBounceInterpolator interpolator = new MyBounceInterpolator(0.2, 20);
        myAnim_puzzelTwo.setInterpolator(interpolator);

        optionTwo1 = (ImageView) findViewById(R.id.six_puzzel_one);
        optionTwo2 = (ImageView) findViewById(R.id.six_puzzel_two);
        optionTwo3 = (ImageView) findViewById(R.id.six_puzzel_three);
        optionTwo4 = (ImageView) findViewById(R.id.six_puzzel_four);
        optionTwo5 = (ImageView) findViewById(R.id.six_puzzel_five);
        optionTwo6 = (ImageView) findViewById(R.id.six_puzzel_six);


        choiceTwo1 = (ImageView) findViewById(R.id.six_option_one);
        choiceTwo2 = (ImageView) findViewById(R.id.six_option_two);
        choiceTwo3 = (ImageView) findViewById(R.id.six_option_three);
        choiceTwo4 = (ImageView) findViewById(R.id.six_option_four);
        choiceTwo5 = (ImageView) findViewById(R.id.six_option_five);
        choiceTwo6 = (ImageView) findViewById(R.id.six_option_six);

        choiceTwo1.setOnTouchListener(new ChoiceTouchListener());
        choiceTwo2.setOnTouchListener(new ChoiceTouchListener());
        choiceTwo3.setOnTouchListener(new ChoiceTouchListener());
        choiceTwo4.setOnTouchListener(new ChoiceTouchListener());
        choiceTwo5.setOnTouchListener(new ChoiceTouchListener());
        choiceTwo6.setOnTouchListener(new ChoiceTouchListener());
        //set drag listeners
        optionTwo1.setOnDragListener(new ChoiceDragListener());
        optionTwo2.setOnDragListener(new ChoiceDragListener());
        optionTwo3.setOnDragListener(new ChoiceDragListener());
        optionTwo4.setOnDragListener(new ChoiceDragListener());

        optionTwo5.setOnDragListener(new ChoiceDragListener());
        optionTwo6.setOnDragListener(new ChoiceDragListener());

        updateQuestion(puzzelTwo_count);


        puzzelTwoNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (puzzelTwo_count<mchoicePuzzelNumberTwo-1) {
                    puzzelTwo_count++;
                    updateQuestion(puzzelTwo_count);
                }else {
                    alertDialogBuilder.setTitle("এখানেই শেষ । ধন্যবাদ সাথে থাকার জন্য!!");
                    alertDialogBuilder
                            .setMessage("শুরুর পাতাই যেতে হ্যাঁ ক্লিক করুন!")
                            .setCancelable(false)
                            .setPositiveButton("হ্যাঁ",
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int id) {

                                            // startActivity(Soroborno.this,);

                                            startActivity(new Intent(PuzzelTwo.this,MainActivity.class));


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


        puzzelTwoPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //  shobNext.startAnimation(myAnim);

                if (puzzelTwo_count>0) {
                    puzzelTwo_count--;
                    updateQuestion(puzzelTwo_count);
                } else {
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
                    //view being dragged and dropped
                    ImageView dropped = (ImageView) view;
                    //checking whether first character of dropTarget equals first character of dropped
                    //  if(dropTarget.getText().toString().charAt(0) == dropped.getText().toString().charAt(0))



                    if (dropTarget.getId() == R.id.six_puzzel_one && dropped.getId() == mPuzzelTwodrop[puzzelTwo_count][0]) {
                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mPuzzelTwoAnswer[puzzelTwo_count][0]);

                        dropTarget.startAnimation(myAnim_puzzelTwo);
                        //  canvas.drawLine(event.getX(), event.getY(), event.getX(), event.getY(), paint);
                        Intent service_sound=new Intent(PuzzelTwo.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.chomotkar);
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

                    } else if (dropTarget.getId() == R.id.six_puzzel_two && dropped.getId() ==mPuzzelTwodrop[puzzelTwo_count][1]) {

                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);

                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mPuzzelTwoAnswer[puzzelTwo_count][1]);

                        dropTarget.startAnimation(myAnim_puzzelTwo);
                        Intent service_sound=new Intent(PuzzelTwo.this, SoundService.class);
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


                    } else if (dropTarget.getId() == R.id.six_puzzel_three && dropped.getId() == mPuzzelTwodrop[puzzelTwo_count][2]) {


                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mPuzzelTwoAnswer[puzzelTwo_count][2]);
                        dropTarget.startAnimation(myAnim_puzzelTwo);

                        Intent service_sound=new Intent(PuzzelTwo.this, SoundService.class);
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

                    } else if (dropTarget.getId() == R.id.six_puzzel_four && dropped.getId() == mPuzzelTwodrop[puzzelTwo_count][3]) {


                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mPuzzelTwoAnswer[puzzelTwo_count][3]);
                        dropTarget.startAnimation(myAnim_puzzelTwo);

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

                    }
                    else if (dropTarget.getId() == R.id.six_puzzel_five && dropped.getId() == mPuzzelTwodrop[puzzelTwo_count][4]) {


                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mPuzzelTwoAnswer[puzzelTwo_count][4]);
                        dropTarget.startAnimation(myAnim_puzzelTwo);

                        Intent service_sound=new Intent(PuzzelTwo.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.darun);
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

                    }
                    else if (dropTarget.getId() == R.id.six_puzzel_six && dropped.getId() == mPuzzelTwodrop[puzzelTwo_count][5]) {


                        //stop displaying the view where it was before it was dragged
                        view.setVisibility(View.INVISIBLE);
                        dropTarget.setImageDrawable(null);
                        //update the text in the target view to reflect the data being dropped
                        dropTarget.setBackgroundResource(mPuzzelTwoAnswer[puzzelTwo_count][5]);
                        dropTarget.startAnimation(myAnim_puzzelTwo);

                        Intent service_sound=new Intent(PuzzelTwo.this, SoundService.class);
                        service_sound.putExtra("sound",R.raw.chomotkar);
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

                    }
                    else {

                        Intent service_sound=new Intent(PuzzelTwo.this, SoundService.class);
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

        choiceTwo1.setImageResource(mchoice_puzzel_two.getpuzzelTwoChioce1(num));
        choiceTwo1.startAnimation(myAnim_puzzelTwo);
        choiceTwo2.setImageResource(mchoice_puzzel_two.getpuzzelTwoChioce2(num));
        choiceTwo2.startAnimation(myAnim_puzzelTwo);
        choiceTwo3.setImageResource(mchoice_puzzel_two.getpuzzelTwoChioce3(num));
        choiceTwo3.startAnimation(myAnim_puzzelTwo);
        choiceTwo4.setImageResource(mchoice_puzzel_two.getpuzzelTwoChioce4(num));
        choiceTwo4.startAnimation(myAnim_puzzelTwo);
        choiceTwo5.setImageResource(mchoice_puzzel_two.getpuzzelTwoChioce5(num));
        choiceTwo5.startAnimation(myAnim_puzzelTwo);
        choiceTwo6.setImageResource(mchoice_puzzel_two.getpuzzelTwoChioce6(num));
        choiceTwo6.startAnimation(myAnim_puzzelTwo);


        choiceTwo1.setVisibility(ImageView.VISIBLE);
        choiceTwo2.setVisibility(ImageView.VISIBLE);
        choiceTwo3.setVisibility(ImageView.VISIBLE);
        choiceTwo4.setVisibility(ImageView.VISIBLE);
        choiceTwo5.setVisibility(ImageView.VISIBLE);
        choiceTwo6.setVisibility(ImageView.VISIBLE);


        //  option1.startAnimation(myAnim);
        //  option2.startAnimation(myAnim);
        //  option3.startAnimation(myAnim);


        optionTwo1.setBackground(null);
        optionTwo2.setBackground(null);
        optionTwo3.setBackground(null);
        optionTwo4.setBackground(null);
        optionTwo5.setBackground(null);
        optionTwo6.setBackground(null);

        optionTwo1.setImageResource(mchoice_puzzel_two.getPuzzelTwoOption1(num));
        optionTwo2.setImageResource(mchoice_puzzel_two.getPuzzelTwoOption2(num));
        optionTwo3.setImageResource(mchoice_puzzel_two.getPuzzelTwoOption3(num));
        optionTwo4.setImageResource(mchoice_puzzel_two.getPuzzelTwoOption4(num));
        optionTwo5.setImageResource(mchoice_puzzel_two.getPuzzelTwoOption5(num));
        optionTwo6.setImageResource(mchoice_puzzel_two.getPuzzelTwoOption6(num));



        optionTwo1.setTag(null);
        optionTwo2.setTag(null);
        optionTwo3.setTag(null);
        optionTwo4.setTag(null);
        optionTwo5.setTag(null);
        optionTwo6.setTag(null);

        optionTwo1.setOnDragListener(new ChoiceDragListener());
        optionTwo2.setOnDragListener(new ChoiceDragListener());
        optionTwo3.setOnDragListener(new ChoiceDragListener());
        optionTwo4.setOnDragListener(new ChoiceDragListener());
        optionTwo5.setOnDragListener(new ChoiceDragListener());
        optionTwo6.setOnDragListener(new ChoiceDragListener());


    }

}







