package com.dragonappstudio.sorolipi;


import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;


public class CloseToMojachora extends AppCompatActivity {

    private String value_one;
    private ConstraintLayout img_anim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_close_to_mojachora);

        img_anim = findViewById(R.id.close);

        Intent intent = getIntent();
        value_one = intent.getStringExtra("close");

        // Set background based on value
        switch (value_one) {
            case "bornoClose":
            case "agdumClose":
            case "gkClose":
                img_anim.setBackgroundResource(R.drawable.submenu_background);
                break;
            case "mojaClose":
                img_anim.setBackgroundResource(R.drawable.kobita_a);
                break;
            default:
                img_anim.setBackgroundResource(R.drawable.submenu_background);
                break;
        }

        // Use Handler instead of Thread.sleep()
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent nextIntent = new Intent(CloseToMojachora.this, MainActivity.class);
            startActivity(nextIntent);
            finish(); // optional: close this activity
        }, 1500); // 1.5 seconds delay
    }
}


/*import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;


public class CloseToMojachora extends AppCompatActivity {

    String value_one;

    android.support.constraint.ConstraintLayout img_anim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_close_to_mojachora);

        img_anim=(android.support.constraint.ConstraintLayout)findViewById(R.id.
                close);


        Intent intent=getIntent();
        value_one =intent.getStringExtra("close");

        if (value_one.equals("bornoClose")) {
            img_anim.setBackgroundResource(R.drawable.submenu_background);

        }else  if (value_one.equals("agdumClose")) {
            img_anim.setBackgroundResource(R.drawable.submenu_background);

        }else  if (value_one.equals("gkClose")) {
            img_anim.setBackgroundResource(R.drawable.submenu_background);

        }else  if (value_one.equals("mojaClose")) {
            img_anim.setBackgroundResource(R.drawable.kobita_a);

        }



        Thread timer = new Thread() {
                        public void run() {
                            try {
                                sleep(1500);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            } finally {
                                if (value_one.equals("bornoClose")) {

                                    Intent alphabet_one = new Intent(CloseToMojachora.this, MainActivity.class);
                                    startActivity(alphabet_one);
                                }else if (value_one.equals("agdumClose")) {

                                    Intent alphabet_two = new Intent(CloseToMojachora.this, MainActivity.class);
                                    startActivity(alphabet_two);
                                }else if (value_one.equals("gkClose")) {

                                    Intent alphabet_three = new Intent(CloseToMojachora.this, MainActivity.class);
                                    startActivity(alphabet_three);
                                }else if (value_one.equals("mojaClose")) {

                                    Intent alphabet_three = new Intent(CloseToMojachora.this, MainActivity.class);
                                    startActivity(alphabet_three);
                                }


                            }
                        }


                    };
                    timer.start();


                }
            }*/



