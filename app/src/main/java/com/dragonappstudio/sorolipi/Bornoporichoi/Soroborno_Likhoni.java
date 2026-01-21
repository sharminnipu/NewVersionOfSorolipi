package com.dragonappstudio.sorolipi.Bornoporichoi;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.CountDownTimer;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.dragonappstudio.sorolipi.CanvasView;
import com.dragonappstudio.sorolipi.MainActivity;
import com.dragonappstudio.sorolipi.R;
import com.dragonappstudio.sorolipi.SoundService;

public class Soroborno_Likhoni extends AppCompatActivity {

    private CanvasView customCanvas;

    static MediaPlayer mediaPlayer;
    static    boolean  isMusicPlaying = false;

    Button write_a,write_b,write_c,write_d,write_e,write_f,write_g,write_h,write_i,write_j,write_k;

    int soro_sound[]={R.raw.one,R.raw.two,R.raw.three,R.raw.four,R.raw.five,R.raw.six,R.raw.seven,R.raw.eight,R.raw.nine,R.raw.ten,R.raw.eleven};

    Button soro_lik_Home,soro_lik_Close,rubber_soro,repestSoroLikhoni;

    CountDownTimer countDownTimer_two;
    boolean  isRunning=false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soroborno__likhoni);




        customCanvas = (CanvasView) findViewById(R.id.writting);

        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
        service_sound.putExtra("sound",R.raw.likhoni_sound);
        startService(service_sound);

        repestSoroLikhoni=(Button)findViewById(R.id.repeat_likhuni_soro) ;


        rubber_soro=(Button)findViewById(R.id.rubber_soro);
        rubber_soro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                customCanvas.clearCanvas();

            }
        });



        soro_lik_Home = (Button)findViewById(R.id.soro_likhoni_home);
        soro_lik_Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent alphabet = new Intent(Soroborno_Likhoni.this, MainActivity.class);
                startActivity(alphabet);
                stopService(new Intent(Soroborno_Likhoni.this,SoundService.class));
            }
        });

        soro_lik_Close = (Button)findViewById(R.id.soro_likhoni_close);
        soro_lik_Close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              //  Intent alphabet = new Intent(Soroborno_Likhoni.this, Borno_porichoi.class);
              //  startActivity(alphabet);

                finish();
                stopService(new Intent(Soroborno_Likhoni.this,SoundService.class));
            }
        });

        write_a=(Button)findViewById(R.id.write_a);
        write_a.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_a));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[0]);
                startService(service_sound);

                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[0]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_b));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[1]);
                startService(service_sound);
                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[1]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_c));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[2]);
                startService(service_sound);
                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[2]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_d));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[3]);
                startService(service_sound);
                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[3]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_e));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[4]);
                startService(service_sound);
                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[4]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_f));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[5]);
                startService(service_sound);

                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[5]);
                        startService(service_sound);

                    }
                });

            }
        });

        write_g=(Button)findViewById(R.id.write_g);
        write_g.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                customCanvas.clearCanvas();
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_g));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[6]);
                startService(service_sound);
                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[6]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_h));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[7]);
                startService(service_sound);

                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[7]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_i));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[8]);
                startService(service_sound);

                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[8]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_j));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[9]);
                startService(service_sound);
                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[9]);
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
                customCanvas.setBackground(getResources().getDrawable(R.drawable.dot_k));
                Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                service_sound.putExtra("sound",soro_sound[10]);
                startService(service_sound);

                repestSoroLikhoni.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent service_sound=new Intent(Soroborno_Likhoni.this, SoundService.class);
                        service_sound.putExtra("sound",soro_sound[10]);
                        startService(service_sound);

                    }
                });

            }
        });

    }



}