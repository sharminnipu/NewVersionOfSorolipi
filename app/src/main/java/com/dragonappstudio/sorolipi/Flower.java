package com.dragonappstudio.sorolipi;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.dragonappstudio.sorolipi.Agdumbagdum.Agdumbagdum;
import com.dragonappstudio.sorolipi.Bornoporichoi.Borno_porichoi;
import com.dragonappstudio.sorolipi.GenaralKnowledge.GKActivity;
import com.dragonappstudio.sorolipi.Mojarchora.MojarChoraActivity;


public class Flower extends AppCompatActivity {
    String value;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flower);



        Intent intent=getIntent();
        value =intent.getStringExtra("borno");




        Thread timer = new Thread() {
            public void run() {
                try {
                    sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    if (value.equals("name")) {

                        Intent alphabet_one = new Intent(Flower.this, Borno_porichoi.class);
                        startActivity(alphabet_one);
                    }else if (value.equals("chora")) {

                        Intent alphabet = new Intent(Flower.this, MojarChoraActivity.class);
                        startActivity(alphabet);
                    }
                    else if (value.equals("gk")) {

                        Intent alphabet = new Intent(Flower.this, GKActivity.class);
                        startActivity(alphabet);
                    }
                    else if (value.equals("agdum")) {

                        Intent alphabet = new Intent(Flower.this, Agdumbagdum.class);
                        startActivity(alphabet);
                    }

                }
            }


        };
        timer.start();

        

        }
}
