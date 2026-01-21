package com.dragonappstudio.sorolipi.Model;

import com.dragonappstudio.sorolipi.R;

/**
 * Created by Nipu on 5/26/2018.
 */

public class ShunnoSthan {


    public int mQuestion[][] = {{R.drawable.s_a, R.drawable.s_aaa, R.drawable.s_b, R.drawable.s_bbb},
            {R.drawable.s_c, R.drawable.s_ccc, R.drawable.s_d, R.drawable.s_ddd},
            {R.drawable.s_e, R.drawable.s_eee, R.drawable.s_f, R.drawable.s_fff},
            {R.drawable.s_g, R.drawable.s_ggg, R.drawable.s_h, R.drawable.s_hhh},
            {R.drawable.s_i, R.drawable.s_iii, R.drawable.s_j, R.drawable.s_jjj},
            {R.drawable.s_k, R.drawable.s_kkk, R.drawable.s_l, R.drawable.s_lll},
            {R.drawable.s_m, R.drawable.s_mmm, R.drawable.s_n, R.drawable.s_nnn},
            {R.drawable.s_o, R.drawable.s_ooo, R.drawable.s_p, R.drawable.s_ppp},
            {R.drawable.s_q, R.drawable.s_qqq, R.drawable.s_r, R.drawable.s_rrr},
            {R.drawable.s_s, R.drawable.s_sss, R.drawable.s_t, R.drawable.s_ttt},


            {R.drawable.s_u, R.drawable.s_uuu, R.drawable.s_v, R.drawable.s_vvv},
            {R.drawable.s_w, R.drawable.s_www, R.drawable.s_x, R.drawable.s_xxx},
            {R.drawable.s_y, R.drawable.s_yyy, R.drawable.s_z, R.drawable.s_zzz},
            {R.drawable.s_ab, R.drawable.s_aaabbb, R.drawable.s_ac, R.drawable.s_aaaccc},
           // {R.drawable.s_ad, R.drawable.s_aaaddd, R.drawable.s_ae, R.drawable.s_aaaeee},
            {R.drawable.s_af, R.drawable.s_aaafff, R.drawable.s_ag, R.drawable.s_aaaggg},
            {R.drawable.s_ah, R.drawable.s_aaahhh, R.drawable.s_ai, R.drawable.s_aaaiii},
            {R.drawable.s_aj, R.drawable.s_aaajjj, R.drawable.s_ak, R.drawable.s_aaakkk},
            {R.drawable.s_al, R.drawable.s_aaalll, R.drawable.s_am, R.drawable.s_aaammm},
            {R.drawable.s_an, R.drawable.s_aaannn, R.drawable.s_ao, R.drawable.s_aaaooo},

            {R.drawable.s_ap, R.drawable.s_aaappp, R.drawable.s_aq, R.drawable.s_aaaqqq},
            {R.drawable.s_ar, R.drawable.s_aaarrr, R.drawable.s_as, R.drawable.s_aaasss},
            {R.drawable.s_at, R.drawable.s_aaattt, R.drawable.s_au, R.drawable.s_aaauuu}


    };


    public int shunnoChoice[][] = {{R.drawable.s_au,R.drawable.s_aa,R.drawable.s_www,R.drawable.s_aaattt},
            {R.drawable.s_v,R.drawable.s_u,R.drawable.s_cc,R.drawable.s_ccc},
            {R.drawable.s_a,R.drawable.s_t,R.drawable.s_www,R.drawable.s_ee},
            {R.drawable.s_f,R.drawable.s_af,R.drawable.s_gg,R.drawable.s_c},
            {R.drawable.s_w,R.drawable.s_ii,R.drawable.s_ab,R.drawable.s_ag},
            {R.drawable.s_kk,R.drawable.s_ddd,R.drawable.s_www,R.drawable.s_aaattt},
            {R.drawable.s_g,R.drawable.s_h,R.drawable.s_ag,R.drawable.s_mm},
            {R.drawable.s_i,R.drawable.s_oo,R.drawable.s_w,R.drawable.s_t},
            {R.drawable.s_u,R.drawable.s_ag,R.drawable.s_qq,R.drawable.s_aahh},


            {R.drawable.s_ss,R.drawable.s_h,R.drawable.s_j,R.drawable.s_ak},
            {R.drawable.s_al,R.drawable.s_l,R.drawable.s_uu,R.drawable.s_y},
            {R.drawable.s_au,R.drawable.s_ww,R.drawable.s_www,R.drawable.s_aaattt},
            {R.drawable.s_am,R.drawable.s_an,R.drawable.s_www,R.drawable.s_yy},
            {R.drawable.s_aabb,R.drawable.s_m,R.drawable.s_w,R.drawable.s_a},
            {R.drawable.s_u,R.drawable.s_aj,R.drawable.s_aaff,R.drawable.s_aaattt},
            {R.drawable.s_k,R.drawable.s_aahh,R.drawable.s_j,R.drawable.s_t},
            {R.drawable.s_au,R.drawable.s_aa,R.drawable.s_www,R.drawable.s_aajj},
            {R.drawable.s_aall,R.drawable.s_ar,R.drawable.s_q,R.drawable.s_s},
            {R.drawable.s_z,R.drawable.s_y,R.drawable.s_aann,R.drawable.s_aaattt},

            {R.drawable.s_x,R.drawable.s_aapp,R.drawable.s_ad,R.drawable.s_b},
            {R.drawable.s_d,R.drawable.s_ae,R.drawable.s_aarr,R.drawable.s_f},
            {R.drawable.s_a,R.drawable.s_ae,R.drawable.s_k,R.drawable.s_aatt}
    };


    public int getQuestion1(int a){
        int question0=mQuestion[a][0];
        return question0;
    }

    public int getQuestion2(int a){
        int question1=mQuestion[a][1];
        return question1;
    }

    public int getQuestion3(int a){
        int question2=mQuestion[a][2];
        return question2;
    }
    public int getQuestion4(int a){
        int question3=mQuestion[a][3];
        return question3;
    }


    public int getshunnoChioce1(int a){
        int shunnochoice0= shunnoChoice[a][0];
        return shunnochoice0;
    }

    public int getshunnoChioce2(int a){
        int shunnochoice1= shunnoChoice[a][1];
        return shunnochoice1;
    }
    public int getshunnoChioce3(int a){
        int shunnochoice2= shunnoChoice[a][2];
        return shunnochoice2;
    }
    public int getshunnoChioce4(int a){
        int shunnochoice3= shunnoChoice[a][3];
        return shunnochoice3;
    }



}



