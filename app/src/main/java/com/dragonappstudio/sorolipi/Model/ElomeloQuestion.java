package com.dragonappstudio.sorolipi.Model;

import com.dragonappstudio.sorolipi.R;

/**
 * Created by Nipu on 5/23/2018.
 */

public class ElomeloQuestion {

    public int eloChoice [][]={

            {R.drawable.elo_aaa,R.drawable.elo_a,R.drawable.elo_aa},
            {R.drawable.elo_bb,R.drawable.elo_b,R.drawable.elo_bbb},
            {R.drawable.elo_c,R.drawable.elo_ccc,R.drawable.elo_cc},
            {R.drawable.elo_dd,R.drawable.elo_ddd,R.drawable.elo_d},
            {R.drawable.elo_eee,R.drawable.elo_ee,R.drawable.elo_e},
            {R.drawable.elo_f,R.drawable.elo_fff,R.drawable.elo_ff},
            {R.drawable.elo_gg,R.drawable.elo_g,R.drawable.elo_ggg},
            {R.drawable.elo_h,R.drawable.elo_hhh,R.drawable.elo_hh},
            {R.drawable.elo_ii,R.drawable.elo_iii,R.drawable.elo_i},
            {R.drawable.elo_jjj,R.drawable.elo_j, R.drawable.elo_jj},

            {R.drawable.elo_k,R.drawable.elo_kkk,R.drawable.elo_kk},
            {R.drawable.elo_ll,R.drawable.elo_lll,R.drawable.elo_l},
            {R.drawable.elo_m,R.drawable.elo_mmm,R.drawable.elo_mm},
            {R.drawable.elo_nnn,R.drawable.elo_n,R.drawable.elo_nn},
            {R.drawable.elo_oo,R.drawable.elo_ooo,R.drawable.elo_o},
            {R.drawable.elo_p,R.drawable.elo_ppp,R.drawable.elo_pp},
            {R.drawable.elo_qq,R.drawable.elo_q,R.drawable.elo_qqq},
            {R.drawable.elo_rrr,R.drawable.elo_rr,R.drawable.elo_r},
            {R.drawable.elo_ss,R.drawable.elo_sss,R.drawable.elo_s},
            {R.drawable.elo_t,R.drawable.elo_ttt, R.drawable.elo_tt},


            {R.drawable.elo_uu,R.drawable.elo_uuu,R.drawable.elo_u},
            {R.drawable.elo_v,R.drawable.elo_vvv,R.drawable.elo_vv},
            {R.drawable.elo_w,R.drawable.elo_ww,R.drawable.elo_www},
            {R.drawable.elo_xx,R.drawable.elo_xxx,R.drawable.elo_x},
            {R.drawable.elo_yyy,R.drawable.elo_y,R.drawable.elo_yy},
            {R.drawable.elo_z,R.drawable.elo_zzz,R.drawable.elo_zz},
            {R.drawable.elo_aabb,R.drawable.elo_ab,R.drawable.elo_aaabbb},
            {R.drawable.elo_ac,R.drawable.elo_aaaccc,R.drawable.elo_aacc},
            {R.drawable.elo_aadd,R.drawable.elo_aaaddd,R.drawable.elo_ad},
            {R.drawable.elo_aaaeee,R.drawable.elo_ae, R.drawable.elo_aaee}};




    public int geteloChioce1(int a){
        int choice_one=eloChoice[a][0];
        return choice_one;
    }

    public int geteloChioce2(int a){
        int chioce_two=eloChoice[a][1];
        return chioce_two;
    }
    public int geteloChioce3(int a){
        int chioce_three=eloChoice[a][2];
        return chioce_three;
    }







}
