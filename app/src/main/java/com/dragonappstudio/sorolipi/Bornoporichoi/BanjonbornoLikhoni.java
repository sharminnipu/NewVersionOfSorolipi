package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.Intent;
import android.media.MediaPlayer;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.dragonappstudio.sorolipi.CanvasView;
import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;



public class BanjonbornoLikhoni extends AppCompatActivity {


    //InterstitialAd mInterstitialAd;
    private CanvasView customCanvas;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    Button banjo_lik_Home,banjo_lik_Close,banjon_rubber,banjon_likhoni_repeat;

    Button write_a,write_b,write_c,write_d,write_e,write_f,write_g,write_h,write_i,write_j,write_k,write_l,write_m,
            write_n,write_o,write_p,write_q,write_r,write_s,write_t,write_u,write_v,write_w,write_x,write_y,write_z,
            write_aa,write_bb,write_cc,write_dd,write_ee,write_ff,write_gg,write_hh,write_ii,write_jj,write_kk,write_ll,write_mm;


    int banjo_sound[]={R.raw.b_a,R.raw.b_b,R.raw.b_c,R.raw.b_d,R.raw.b_e,R.raw.b_f,R.raw.b_g,R.raw.b_h,R.raw.b_i,R.raw.b_j,R.raw.b_k,
            R.raw.b_l,R.raw.b_m,R.raw.b_n,R.raw.b_o,R.raw.b_p,R.raw.b_q,R.raw.b_r,R.raw.b_s,R.raw.b_t,R.raw.b_u,R.raw.b_v,
            R.raw.b_w,R.raw.b_x,R.raw.b_y,R.raw.b_z,R.raw.b_za,R.raw.b_zb,R.raw.b_zc,R.raw.b_zd,R.raw.b_ze,R.raw.b_zf,
            R.raw.b_zg,R.raw.b_zh,R.raw.b_zi,R.raw.b_zj,R.raw.b_zk,R.raw.b_zl,R.raw.b_zm};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_banjonborno_likhoni);

        //mInterstitialAd = new InterstitialAd(this);



        banjon_rubber=(Button)findViewById(R.id.rubber_banjon);
        banjon_rubber.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                customCanvas.clearCanvas();
            }
        });

        banjon_likhoni_repeat=(Button)findViewById(R.id.repeat_likhuni_banjon);
        banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[0]);
                startService(service_sound);

            }
        });


        customCanvas = (CanvasView) findViewById(R.id.writting);
        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.likhoni_sound);
        startService(service_sound);

        banjo_lik_Home = (Button)findViewById(R.id.ban_likhoni_home);
        banjo_lik_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(BanjonbornoLikhoni.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(BanjonbornoLikhoni.this,SoundService.class));
            }
        });

        banjo_lik_Close = (Button)findViewById(R.id.ban_likhoni_close);
        banjo_lik_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // set the ad unit ID
                //mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));



                // Load ads into Interstitial Ads
               // mInterstitialAd.loadAd(adRequest1);



               // Intent alphabet = new Intent(BanjonbornoLikhoni.this, Borno_porichoi.class);
              //  startActivity(alphabet);
                finish();
                stopService(new Intent(BanjonbornoLikhoni.this,SoundService.class));
            }
        });

       //

        write_a=(Button)findViewById(R.id.write_a);
        write_a.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_a));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[0]);
                startService(service_sound);
                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[0]);
                        startService(service_sound);

                    }
                });


            }
        });
        write_b=(Button)findViewById(R.id.write_b);
        write_b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_b));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[1]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[1]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_c=(Button)findViewById(R.id.write_c);
        write_c.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_c));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[2]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[2]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_d=(Button)findViewById(R.id.write_d);
        write_d.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_d));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[3]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[3]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_e=(Button)findViewById(R.id.write_e);
        write_e.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_e));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[4]);
                startService(service_sound);
                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[4]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_f=(Button)findViewById(R.id.write_f);
        write_f.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_f));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[5]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[5]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_g=(Button)findViewById(R.id.write_g);
        write_g.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                // set the ad unit ID
                //mInterstitialAd.setAdUnitId(getString(R.string.btn_fullscreen_ad));


                // Load ads into Interstitial Ads
               // mInterstitialAd.loadAd(adRequest1);


                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_g));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[6]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[6]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_h=(Button)findViewById(R.id.write_h);
        write_h.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_h));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[7]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[7]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_i=(Button)findViewById(R.id.write_i);
        write_i.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_i));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[8]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[8]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_j=(Button)findViewById(R.id.write_j);
        write_j.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_j));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[9]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[9]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_k=(Button)findViewById(R.id.write_k);
        write_k.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_k));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[10]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[10]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_l=(Button)findViewById(R.id.write_l);
        write_l.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_l));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[11]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[11]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_m=(Button)findViewById(R.id.write_m);
        write_m.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_m));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[12]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[12]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_n=(Button)findViewById(R.id.write_n);
        write_n.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_n));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[13]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[13]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_o=(Button)findViewById(R.id.write_o);
        write_o.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_o));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[14]);
                startService(service_sound);


                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[14]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_p=(Button)findViewById(R.id.write_p);
        write_p.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_p));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[15]);
                startService(service_sound);


                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[15]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_q=(Button)findViewById(R.id.write_q);
        write_q.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_q));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[16]);
                startService(service_sound);


                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[16]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_r=(Button)findViewById(R.id.write_r);
        write_r.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_r));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[17]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[17]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_s=(Button)findViewById(R.id.write_s);
        write_s.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_s));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[18]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[18]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_t=(Button)findViewById(R.id.write_t);
        write_t.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_t));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[19]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[19]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_u=(Button)findViewById(R.id.write_u);
        write_u.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_u));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[20]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[20]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_v=(Button)findViewById(R.id.write_v);
        write_v.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_v));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[21]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[21]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_w=(Button)findViewById(R.id.write_w);
        write_w.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_w));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[22]);
                startService(service_sound);


                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[22]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_x=(Button)findViewById(R.id.write_x);
        write_x.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_x));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[23]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[23]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_y=(Button)findViewById(R.id.write_y);
        write_y.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_y));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[24]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[24]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_z=(Button)findViewById(R.id.write_z);
        write_z.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_z));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[25]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[25]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_aa=(Button)findViewById(R.id.write_aa);
        write_aa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_aa));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[26]);
                startService(service_sound);


                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[26]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_bb=(Button)findViewById(R.id.write_bb);
        write_bb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_bb));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[27]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[27]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_cc=(Button)findViewById(R.id.write_cc);
        write_cc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_cc));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[28]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[28]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_dd=(Button)findViewById(R.id.write_dd);
        write_dd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_dd));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[29]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[29]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_ee=(Button)findViewById(R.id.write_ee);
        write_ee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_ee));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[30]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[30]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_ff=(Button)findViewById(R.id.write_ff);
        write_ff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_ff));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[31]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[31]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_gg=(Button)findViewById(R.id.write_gg);
        write_gg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_gg));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[32]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[32]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_hh=(Button)findViewById(R.id.write_hh);
        write_hh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_hh));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[33]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[33]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_ii=(Button)findViewById(R.id.write_ii);
        write_ii.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_ii));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[34]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[34]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_jj=(Button)findViewById(R.id.write_jj);
        write_jj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_jj));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[35]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[35]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_kk=(Button)findViewById(R.id.write_kk);
        write_kk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_kk));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[36]);
                startService(service_sound);


                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[36]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_ll=(Button)findViewById(R.id.write_ll);
        write_ll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_ll));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[37]);
                startService(service_sound);

                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[37]);
                        startService(service_sound);

                    }
                });


            }
        });

        write_mm=(Button)findViewById(R.id.write_mm);
        write_mm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_ban_mm));
                Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                service_sound.putExtra("sound",banjo_sound[38]);
                startService(service_sound);


                banjon_likhoni_repeat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent service_sound=new Intent(BanjonbornoLikhoni.this, SoundService.class);
                        service_sound.putExtra("sound",banjo_sound[38]);
                        startService(service_sound);

                    }
                });


            }
        });


    }


}

