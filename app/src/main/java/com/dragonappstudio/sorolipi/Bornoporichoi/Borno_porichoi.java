package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.app.Dialog;
import android.content.Intent;
import android.media.MediaPlayer;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDialog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.dragonappstudio.sorolipi.CloseToMojachora;

import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;


public class Borno_porichoi extends AppCompatActivity {

    Button banjonborno,Soro_Borno,Sorocinho,Songkha,borno_Home,borno_Close;

    AppCompatDialog myDailog;



    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    pl.droidsonroids.gif.GifImageView image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_borno_porichoi);


        image=(pl.droidsonroids.gif.GifImageView)findViewById(R.id.gifImageView2);
        image.setBackgroundResource(R.drawable.flower_two);


        Soro_Borno= (Button)findViewById(R.id.soro_borno);
        Soro_Borno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent Learn = new Intent(Borno_porichoi.this, Soroborno.class);
                startActivity(Learn);
            }
        });

        banjonborno=(Button)findViewById(R.id.banjon_borno);
        banjonborno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent Learn_one = new Intent(Borno_porichoi.this, Banjonborno.class);
                startActivity(Learn_one);

            }
        });

        Songkha = (Button)findViewById(R.id.songkha_sikha);
        Songkha.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(Borno_porichoi.this, SonkhaShikkha.class);
                startActivity(alphabet);
            }
        });

        borno_Home = (Button)findViewById(R.id.borno_home);
        borno_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent flower = new Intent(Borno_porichoi.this, CloseToMojachora.class);
                flower.putExtra("close","bornoClose");
                startActivity(flower);
                stopService(new Intent(Borno_porichoi.this, SoundService.class));
            }
        });

        borno_Close = (Button)findViewById(R.id.borno_close);
        borno_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent flower = new Intent(Borno_porichoi.this, CloseToMojachora.class);
                flower.putExtra("close","bornoClose");
                startActivity(flower);

                stopService(new Intent(Borno_porichoi.this, SoundService.class));
            }
        });

    }

    public void showPopup(View view) {

        Button btn_folaSikhi;
        Button btn_folaPori;

        myDailog=new AppCompatDialog(this);


        myDailog.setContentView(R.layout.fola_option);

        btn_folaSikhi = (Button) myDailog.findViewById(R.id.fola_sekhi);
        btn_folaPori = (Button) myDailog.findViewById(R.id.fola_pori);

        btn_folaSikhi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent fola = new Intent(Borno_porichoi.this, Fola.class);
                startActivity(fola);
            }
        });

        btn_folaPori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent fola = new Intent(Borno_porichoi.this, FolaExample.class);
                startActivity(fola);
            }
        });

        myDailog.show();

    }


    public void showsoro_Popup(View view) {

        Button btn_soro_Sikhi;
        Button btn_soro_Pori;

        myDailog=new AppCompatDialog(this);


        myDailog.setContentView(R.layout.sorocinho_option);

        btn_soro_Sikhi = (Button) myDailog.findViewById(R.id.sorocinho_sekhi);
        btn_soro_Pori = (Button) myDailog.findViewById(R.id.sorocinho_pori);

        btn_soro_Sikhi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent fola = new Intent(Borno_porichoi.this, SorochinnoActivity.class);
                startActivity(fola);
            }
        });

        btn_soro_Pori.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent fola = new Intent(Borno_porichoi.this, SorocinhoExample.class);
                startActivity(fola);
            }
        });

        myDailog.show();

    }

    public void show_likhoni(View view) {

        Button btn_likhoni_Soroborno;
        Button btn_likhoni_Banjonborno;

        myDailog=new AppCompatDialog(this);


        myDailog.setContentView(R.layout.activity_likhoni);

        btn_likhoni_Soroborno = (Button) myDailog.findViewById(R.id.likhoni_soroborno);
        btn_likhoni_Banjonborno = (Button) myDailog.findViewById(R.id.likhoni_banjonborno);

        btn_likhoni_Soroborno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent likhoni = new Intent(Borno_porichoi.this, Soroborno_Likhoni.class);
                startActivity(likhoni);
            }
        });

        btn_likhoni_Banjonborno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent likhoni = new Intent(Borno_porichoi.this, BanjonbornoLikhoni.class);
                startActivity(likhoni);
            }
        });

        myDailog.show();

    }

}
