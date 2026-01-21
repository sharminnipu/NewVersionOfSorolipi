package com.dragonappstudio.sorolipi.Agdumbagdum;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.dragonappstudio.sorolipi.CloseToMojachora;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;



public class Agdumbagdum extends AppCompatActivity {

    ImageView shobghoton,alomelo,shunnosthan,picbachay,shobbachay;
Button agdum_home,agdum_close;



    //private AdView mAdView;

    pl.droidsonroids.gif.GifImageView image_agdum;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agdumbagdum);

       /* mAdView = (AdView)findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder()
                .build();
        mAdView.loadAd(adRequest);*/




        image_agdum=(pl.droidsonroids.gif.GifImageView)findViewById(R.id.gifImageView_agdum);
        image_agdum.setBackgroundResource(R.drawable.flower_two);

        agdum_close=(Button)findViewById(R.id.agdumbagdum_close);
        agdum_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopService(new Intent(Agdumbagdum.this, SoundService.class));

                Intent flower = new Intent(Agdumbagdum.this, CloseToMojachora.class);
                flower.putExtra("close","agdumClose");
                startActivity(flower);
            }
        });

        agdum_home=(Button)findViewById(R.id.agdumbagdum_home);
        agdum_home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              //  startActivity(new Intent(Agdumbagdum.this, MainActivity.class));
                stopService(new Intent(Agdumbagdum.this, SoundService.class));

                Intent flower = new Intent(Agdumbagdum.this, CloseToMojachora.class);
                flower.putExtra("close","agdumClose");
                startActivity(flower);
            }
        });


        shobghoton=(ImageView)findViewById(R.id.sobdho_goton);
        shobghoton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Agdumbagdum.this,ShobdoGhoton.class));
            }
        });
        alomelo=(ImageView)findViewById(R.id.alo_melo);
        alomelo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Agdumbagdum.this,AloMeloShobdo.class));
            }
        });
        shunnosthan=(ImageView)findViewById(R.id.sunno_sthan);
        shunnosthan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Agdumbagdum.this,Shunnosthan.class));
            }
        });
        picbachay=(ImageView)findViewById(R.id.pic_bachay);
        picbachay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Agdumbagdum.this,PicbachayActivity.class));
            }
        });
        shobbachay=(ImageView)findViewById(R.id.shob_bachay);
        shobbachay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Agdumbagdum.this,Bornobachay.class));
            }
        });

    }

}
