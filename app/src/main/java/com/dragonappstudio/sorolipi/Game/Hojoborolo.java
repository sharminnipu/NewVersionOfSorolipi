package com.dragonappstudio.sorolipi.Game;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.dragonappstudio.sorolipi.CustomAdapter;
import com.dragonappstudio.sorolipi.GestureDetectGridView;
import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;



import java.util.ArrayList;
import java.util.Random;

public class Hojoborolo extends AppCompatActivity {

 private static   Button home_hojo,close_hojoborolo;


    private static   ObjectAnimator objectanimator1;

    private static  ImageView ovinondon;

    private static boolean isRunning=false;


    private static GestureDetectGridView mGridView;

    private static final int COLUMNS = 3;
    private static final int DIMENSIONS = COLUMNS * COLUMNS;

    private static int mColumnWidth, mColumnHeight;

    public static final String up = "up";
    public static final String down = "down";
    public static final String left = "left";
    public static final String right = "right";

    private static String[] tileList;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hojoborolo);


        mGridView = (GestureDetectGridView) findViewById(R.id.grid);
        ovinondon=(ImageView)findViewById(R.id.ovinondon);
        close_hojoborolo=(Button)findViewById(R.id.hojoborolo_close);
        close_hojoborolo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();

              //  startActivity(new Intent(Hojoborolo.this, MainActivity.class));

            }
        });
        home_hojo=(Button)findViewById(R.id.hojoborolo_home);
        home_hojo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Hojoborolo.this, MainActivity.class));
            }
        });

        objectanimator1=ObjectAnimator.ofFloat(ovinondon,"y",-2);



        init();

        scramble();

        setDimensions();
    }




    private void init() {
        mGridView = (GestureDetectGridView) findViewById(R.id.grid);
        mGridView.setNumColumns(COLUMNS);

        tileList = new String[DIMENSIONS];
        for (int i = 0; i < DIMENSIONS; i++) {
            tileList[i] = String.valueOf(i);
        }
    }

    private void scramble() {
        int index;
        String temp;
        Random random = new Random();

        for (int i = tileList.length - 1; i > 0; i--) {
            index = random.nextInt(i + 1);
            temp = tileList[index];
            tileList[index] = tileList[i];
            tileList[i] = temp;
        }
    }


    private void setDimensions() {
        ViewTreeObserver vto = mGridView.getViewTreeObserver();
        vto.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                mGridView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int displayWidth = mGridView.getMeasuredWidth();
                int displayHeight = mGridView.getMeasuredHeight();

                int statusbarHeight = getStatusBarHeight(getApplicationContext());
                int requiredHeight = displayHeight - statusbarHeight;

                mColumnWidth = displayWidth / COLUMNS;
                mColumnHeight = requiredHeight / COLUMNS;

                display(getApplicationContext());
            }
        });
    }

    private int getStatusBarHeight(Context context) {
        int result = 0;
        int resourceId = context.getResources().getIdentifier("status_bar_height", "dimen",
                "android");

        if (resourceId > 0) {
            result = context.getResources().getDimensionPixelSize(resourceId);
        }

        return result;
    }

    private static void display(Context context) {
        ArrayList<Button> buttons = new ArrayList<>();
        Button button;

        for (int i = 0; i < tileList.length; i++) {
            button = new Button(context);

            if (tileList[i].equals("0"))
                button.setBackgroundResource(R.drawable.a);
            else if (tileList[i].equals("1"))
                button.setBackgroundResource(R.drawable.b);
            else if (tileList[i].equals("2"))
                button.setBackgroundResource(R.drawable.c);
            else if (tileList[i].equals("3"))
                button.setBackgroundResource(R.drawable.d);
            else if (tileList[i].equals("4"))
                button.setBackgroundResource(R.drawable.e);
            else if (tileList[i].equals("5"))
                button.setBackgroundResource(R.drawable.f);
            else if (tileList[i].equals("6"))
                button.setBackgroundResource(R.drawable.g);
            else if (tileList[i].equals("7"))
                button.setBackgroundResource(R.drawable.h);
            else if (tileList[i].equals("8"))
                button.setBackgroundResource(R.drawable.i);

         /*   else if (tileList[i].equals("9"))
                button.setBackgroundResource(R.drawable.ban_j);
            else if (tileList[i].equals("10"))
                button.setBackgroundResource(R.drawable.ban_k);
            else if (tileList[i].equals("11"))
                button.setBackgroundResource(R.drawable.ban_l);
            else if (tileList[i].equals("12"))
                button.setBackgroundResource(R.drawable.ban_m);
            else if (tileList[i].equals("13"))
                button.setBackgroundResource(R.drawable.ban_n);
            else if (tileList[i].equals("14"))
                button.setBackgroundResource(R.drawable.ban_o);
            else if (tileList[i].equals("15"))
                button.setBackgroundResource(R.drawable.ban_p);
            else if (tileList[i].equals("16"))
                button.setBackgroundResource(R.drawable.ban_q);  */


            buttons.add(button);
        }

        mGridView.setAdapter(new CustomAdapter(buttons, mColumnWidth, mColumnHeight));
    }

    private static void swap(final Context context, int currentPosition, int swap) {
        String newPosition = tileList[currentPosition + swap];
        tileList[currentPosition + swap] = tileList[currentPosition];
        tileList[currentPosition] = newPosition;
        display(context);

        if (isSolved()){
            Toast.makeText(context, "তুমি পেরেছ!", Toast.LENGTH_SHORT).show();




            new CountDownTimer(2000,1000) {
                @Override
                public void onTick(long l) {

                    isRunning=true;



                }

                @Override
                public void onFinish() {
                    isRunning=false;
                    mGridView.setVisibility(View.INVISIBLE);
                    ovinondon.setVisibility(View.VISIBLE);
                    objectanimator1.start();
                    objectanimator1.setDuration(5000);
                }
            }.start();



        }




        }


    public static void moveTiles(Context context, String direction, int position) {

        // Upper-left-corner tile
        if (position == 0) {

            if (direction.equals(right)) swap(context, position, 1);
            else if (direction.equals(down)) swap(context, position, COLUMNS);
            else Toast.makeText(context, "Invalid move", Toast.LENGTH_SHORT).show();

            // Upper-center tiles
        } else if (position > 0 && position < COLUMNS - 1) {
            if (direction.equals(left)) swap(context, position, -1);
            else if (direction.equals(down)) swap(context, position, COLUMNS);
            else if (direction.equals(right)) swap(context, position, 1);
            else Toast.makeText(context, "Invalid move", Toast.LENGTH_SHORT).show();

            // Upper-right-corner tile
        } else if (position == COLUMNS - 1) {
            if (direction.equals(left)) swap(context, position, -1);
            else if (direction.equals(down)) swap(context, position, COLUMNS);
            else Toast.makeText(context, "Invalid move", Toast.LENGTH_SHORT).show();

            // Left-side tiles
        } else if (position > COLUMNS - 1 && position < DIMENSIONS - COLUMNS &&
                position % COLUMNS == 0) {
            if (direction.equals(up)) swap(context, position, -COLUMNS);
            else if (direction.equals(right)) swap(context, position, 1);
            else if (direction.equals(down)) swap(context, position, COLUMNS);
            else Toast.makeText(context, "Invalid move", Toast.LENGTH_SHORT).show();

            // Right-side AND bottom-right-corner tiles
        } else if (position == COLUMNS * 2 - 1 || position == COLUMNS * 3 - 1) {
            if (direction.equals(up)) swap(context, position, -COLUMNS);
            else if (direction.equals(left)) swap(context, position, -1);
            else if (direction.equals(down)) {

                // Tolerates only the right-side tiles to swap downwards as opposed to the bottom-
                // right-corner tile.
                if (position <= DIMENSIONS - COLUMNS - 1) swap(context, position,
                        COLUMNS);
                else Toast.makeText(context, "Invalid move", Toast.LENGTH_SHORT).show();
            } else Toast.makeText(context, "Invalid move", Toast.LENGTH_SHORT).show();

            // Bottom-left corner tile
        } else if (position == DIMENSIONS - COLUMNS) {
            if (direction.equals(up)) swap(context, position, -COLUMNS);
            else if (direction.equals(right)) swap(context, position, 1);
            else Toast.makeText(context, "Invalid move", Toast.LENGTH_SHORT).show();

            // Bottom-center tiles
        } else if (position < DIMENSIONS - 1 && position > DIMENSIONS - COLUMNS) {
            if (direction.equals(up)) swap(context, position, -COLUMNS);
            else if (direction.equals(left)) swap(context, position, -1);
            else if (direction.equals(right)) swap(context, position, 1);
            else Toast.makeText(context, "Invalid move", Toast.LENGTH_SHORT).show();

            // Center tiles
        } else {
            if (direction.equals(up)) swap(context, position, -COLUMNS);
            else if (direction.equals(left)) swap(context, position, -1);
            else if (direction.equals(right)) swap(context, position, 1);
            else swap(context, position, COLUMNS);
        }
    }

    private static boolean isSolved() {
        boolean solved = false;

        for (int i = 0; i < tileList.length; i++) {
            if (tileList[i].equals(String.valueOf(i))) {
                solved = true;
            } else {
                solved = false;
                break;
            }
        }

        return solved;
    }




}


