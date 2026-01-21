package com.dragonappstudio.sorolipi.Model;

import com.dragonappstudio.sorolipi.R;

/**
 * Created by Nipu on 6/8/2018.
 */

public class BornobachayQuestion {

    public int mBornoQuestion[]={R.raw.five,R.raw.two,R.raw.four,R.raw.nine,R.raw.eleven,
            R.raw.b_a,R.raw.b_e,R.raw.b_f,R.raw.b_h,R.raw.b_m,
            R.raw.b_o,R.raw.b_v,R.raw.b_t,R.raw.b_p,R.raw.b_r,
            R.raw.b_u,R.raw.b_zm,R.raw.b_zj,R.raw.b_b,R.raw.b_g,
            R.raw.three,R.raw.ten,R.raw.b_zc,R.raw.b_zf,R.raw.b_z,
            R.raw.b_zd,R.raw.b_zl,R.raw.b_c,R.raw.b_j,R.raw.b_l};



    public int mBornoChoice[][]={{R.drawable.h,R.drawable.j,R.drawable.ban_za,R.drawable.e},
            {R.drawable.k,R.drawable.b,R.drawable.ban_za,R.drawable.ban_d},
            {R.drawable.d,R.drawable.ban_f,R.drawable.ban_zd,R.drawable.g},
            {R.drawable.f,R.drawable.ban_j,R.drawable.i,R.drawable.ban_zm},
            {R.drawable.e,R.drawable.k,R.drawable.ban_zh,R.drawable.e},


            {R.drawable.ban_c,R.drawable.j,R.drawable.ban_za,R.drawable.ban_a},
            {R.drawable.a,R.drawable.j,R.drawable.ban_e,R.drawable.i},
            {R.drawable.ban_u,R.drawable.ban_v,R.drawable.ban_za,R.drawable.ban_f},
            {R.drawable.g,R.drawable.ban_h,R.drawable.ban_zj,R.drawable.ban_e},
            {R.drawable.ban_m,R.drawable.ban_l,R.drawable.ban_zi,R.drawable.ban_p},


            {R.drawable.ban_r,R.drawable.ban_t,R.drawable.ban_o,R.drawable.e},
            {R.drawable.ban_v,R.drawable.ban_w,R.drawable.ban_s,R.drawable.ban_q},
            {R.drawable.ban_z,R.drawable.ban_t,R.drawable.ban_zg,R.drawable.ban_x},
            {R.drawable.a,R.drawable.ban_zf,R.drawable.ban_za,R.drawable.ban_p},
            {R.drawable.ban_h,R.drawable.j,R.drawable.ban_r,R.drawable.ban_f},

            {R.drawable.ban_u,R.drawable.ban_k,R.drawable.ban_zh,R.drawable.ban_y},
            {R.drawable.ban_x,R.drawable.ban_zm,R.drawable.ban_ze,R.drawable.ban_zg},
            {R.drawable.ban_g,R.drawable.j,R.drawable.ban_zj,R.drawable.e},
            {R.drawable.ban_m,R.drawable.ban_n,R.drawable.ban_za,R.drawable.ban_b},
            {R.drawable.h,R.drawable.ban_g,R.drawable.ban_zb,R.drawable.ban_zf},


            {R.drawable.c,R.drawable.f,R.drawable.ban_a,R.drawable.b},
            {R.drawable.ban_h,R.drawable.ban_j,R.drawable.j,R.drawable.f},
            {R.drawable.ban_zc,R.drawable.ban_zj,R.drawable.ban_za,R.drawable.e},
            {R.drawable.ban_x,R.drawable.ban_w,R.drawable.ban_zf,R.drawable.d},
            {R.drawable.h,R.drawable.ban_z,R.drawable.ban_za,R.drawable.e},


            {R.drawable.a,R.drawable.k,R.drawable.ban_zk,R.drawable.ban_zd},
            {R.drawable.ban_zl,R.drawable.ban_j,R.drawable.ban_b,R.drawable.ban_ze},
            {R.drawable.ban_n,R.drawable.ban_g,R.drawable.ban_c,R.drawable.ban_i},
            {R.drawable.ban_t,R.drawable.ban_j,R.drawable.ban_zd,R.drawable.ban_s},
            {R.drawable.ban_y,R.drawable.ban_v,R.drawable.ban_za,R.drawable.ban_l}};





    public int mBornoAnswer[]={R.id.borno_option_four,R.id.borno_option_two,R.id.borno_option_one,R.id.borno_option_three,R.id.borno_option_two,
            R.id.borno_option_four,R.id.borno_option_three,R.id.borno_option_four,R.id.borno_option_two,R.id.borno_option_one,
            R.id.borno_option_three,R.id.borno_option_one,R.id.borno_option_two,R.id.borno_option_four,R.id.borno_option_three,
            R.id.borno_option_one,R.id.borno_option_two,R.id.borno_option_three,R.id.borno_option_four,R.id.borno_option_two,
            R.id.borno_option_one,R.id.borno_option_three,R.id.borno_option_one,R.id.borno_option_three,R.id.borno_option_two,
            R.id.borno_option_four,R.id.borno_option_one,R.id.borno_option_three,R.id.borno_option_two,R.id.borno_option_four};




    public int getBornoQuestion(int a){
        int question=mBornoQuestion[a];
        return question;
    }

    public int getBornoCoice1(int a){
        int bornooption1=mBornoChoice[a][0];
        return bornooption1;
    }

    public int getBornoCoice2(int a){
        int bornooption2=mBornoChoice[a][1];
        return bornooption2;
    }


    public int getBornoCoice3(int a){
        int bornooption3=mBornoChoice[a][2];
        return bornooption3;
    }

    public int getBornoCoice4(int a){
        int bornooption4=mBornoChoice[a][3];
        return bornooption4;
    }
    public int getBornoanswer(int a){
        int bornoanswer=mBornoAnswer[a];
        return bornoanswer;
    }






}
