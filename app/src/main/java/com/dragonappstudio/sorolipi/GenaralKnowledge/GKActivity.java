package com.dragonappstudio.sorolipi.GenaralKnowledge;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.dragonappstudio.sorolipi.CloseToMojachora;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;




public class GKActivity extends AppCompatActivity {

    Button gk_prani,gk_fol,gk_ful,gk_pakhi,gk_mach,gk_Sobji,gk_Home,gk_Close;

    pl.droidsonroids.gif.GifImageView image_gk;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gk);

        image_gk=(pl.droidsonroids.gif.GifImageView)findViewById(R.id.gifImageView_gk);
        image_gk.setBackgroundResource(R.drawable.flower_two);

     gk_prani=(Button)findViewById(R.id.prani);
     gk_prani.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View v) {
             Intent alphabet_one = new Intent(GKActivity.this, Gk_prani.class);
             startActivity(alphabet_one);
         }
     });

        gk_fol = (Button)findViewById(R.id.fol);
        gk_fol.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet_two = new Intent(GKActivity.this, GK_fol.class);
                startActivity(alphabet_two);
            }
        });

      gk_ful=(Button)findViewById(R.id.ful);
      gk_ful.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              Intent alphabet_seven = new Intent(GKActivity.this, GK_Ful.class);
              startActivity(alphabet_seven);
          }
      });

        gk_pakhi = (Button)findViewById(R.id.pakhi);
        gk_pakhi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet_three = new Intent(GKActivity.this, GK_pakhi.class);
                startActivity(alphabet_three);
            }
        });

        gk_mach = (Button)findViewById(R.id.mach);
        gk_mach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet_four = new Intent(GKActivity.this, GK_mach.class);
                startActivity(alphabet_four);
            }
        });
        gk_Sobji = (Button)findViewById(R.id.sobji);
        gk_Sobji.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet_five = new Intent(GKActivity.this, GK_sabji.class);
                startActivity(alphabet_five);
            }
        });


        gk_Home = (Button)findViewById(R.id.gk_home);
        gk_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stopService(new Intent(GKActivity.this, SoundService.class));

                Intent flower = new Intent(GKActivity.this, CloseToMojachora.class);
                flower.putExtra("close","gkClose");
                startActivity(flower);
            }
        });
        gk_Close = (Button)findViewById(R.id.gk_close);
        gk_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stopService(new Intent(GKActivity.this, SoundService.class));

                Intent flower = new Intent(GKActivity.this, CloseToMojachora.class);
                flower.putExtra("close","gkClose");
                startActivity(flower);


            }
        });


    }


}
