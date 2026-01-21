package com.dragonappstudio.sorolipi.Model;

import com.dragonappstudio.sorolipi.R;

/**
 * Created by Nipu on 6/12/2018.
 */

public class PicbachayQuestion {


    public int picQuestion[]={R.drawable.pakhi_obj_a,R.drawable.prani_obj_a,R.drawable.fol_obj_a,R.drawable.mach_obj_a,R.drawable.sobji_obj_b,R.drawable.ful_obj_a,
            R.drawable.pakhi_obj_c,R.drawable.prani_obj_b,R.drawable.fol_obj_f,R.drawable.mach_obj_g,R.drawable.sobji_obj_e,R.drawable.ful_obj_c,
            R.drawable.pakhi_obj_d,R.drawable.prani_obj_c,R.drawable.fol_obj_g,R.drawable.mach_obj_c,R.drawable.sobji_obj_f,R.drawable.ful_obj_g,
            R.drawable.pakhi_obj_h,R.drawable.prani_obj_d,R.drawable.fol_obj_h,R.drawable.mach_obj_e,R.drawable.sobji_obj_j,R.drawable.ful_obj_h,
            R.drawable.pakhi_obj_f,R.drawable.prani_obj_f,R.drawable.fol_obj_d,R.drawable.mach_obj_f,R.drawable.sobji_obj_g,R.drawable.ful_obj_i};





    private int picOption[][]={{R.drawable.pakhi_g,R.drawable.pakhi_a,R.drawable.pakhi_f},
            {R.drawable.prani_d,R.drawable.prani_c,R.drawable.prani_a},
            {R.drawable.fol_a,R.drawable.fol_f,R.drawable.fol_i},
            {R.drawable.mach_d,R.drawable.mach_a,R.drawable.mach_j},
            {R.drawable.sobji_b,R.drawable.sobji_c,R.drawable.sobji_d},
            {R.drawable.ful_f,R.drawable.ful_h,R.drawable.ful_a},



            {R.drawable.pakhi_h,R.drawable.pakhi_c,R.drawable.pakhi_j},
            {R.drawable.prani_j,R.drawable.prani_d,R.drawable.prani_b},
            {R.drawable.fol_f,R.drawable.fol_a,R.drawable.fol_i},
            {R.drawable.mach_d,R.drawable.mach_g,R.drawable.mach_h},
            {R.drawable.sobji_b,R.drawable.sobji_f,R.drawable.sobji_e},
            {R.drawable.ful_c,R.drawable.ful_d,R.drawable.ful_b},


            {R.drawable.pakhi_g,R.drawable.pakhi_d,R.drawable.pakhi_i},
            {R.drawable.prani_d,R.drawable.prani_c,R.drawable.prani_a},
            {R.drawable.fol_g,R.drawable.fol_e,R.drawable.fol_i},
            {R.drawable.mach_d,R.drawable.mach_a,R.drawable.mach_c},
            {R.drawable.sobji_f,R.drawable.sobji_e,R.drawable.sobji_d},
            {R.drawable.ful_d,R.drawable.ful_g,R.drawable.ful_i},


            {R.drawable.pakhi_h,R.drawable.pakhi_e,R.drawable.pakhi_f},
            {R.drawable.prani_f,R.drawable.prani_d,R.drawable.prani_a},
            {R.drawable.fol_a,R.drawable.fol_c,R.drawable.fol_h},
            {R.drawable.mach_e,R.drawable.mach_i,R.drawable.mach_j},
            {R.drawable.sobji_i,R.drawable.sobji_c,R.drawable.sobji_j},
            {R.drawable.ful_f,R.drawable.ful_h,R.drawable.ful_a},


            {R.drawable.pakhi_g,R.drawable.pakhi_a,R.drawable.pakhi_f},
            {R.drawable.prani_f,R.drawable.prani_c,R.drawable.prani_e},
            {R.drawable.fol_b,R.drawable.fol_d,R.drawable.fol_j},
            {R.drawable.mach_d,R.drawable.mach_a,R.drawable.mach_f},
            {R.drawable.sobji_g,R.drawable.sobji_c,R.drawable.sobji_d},
            {R.drawable.ful_d,R.drawable.ful_i,R.drawable.ful_b}};




  private int picAnswer[]={R.id.pic_choice_two,R.id.pic_choice_three,R.id.pic_choice_one,R.id.pic_choice_two,R.id.pic_choice_one,
          R.id.pic_choice_three,R.id.pic_choice_two,R.id.pic_choice_three,R.id.pic_choice_one,R.id.pic_choice_two,
          R.id.pic_choice_three,R.id.pic_choice_one,R.id.pic_choice_two,R.id.pic_choice_two,R.id.pic_choice_one,
          R.id.pic_choice_three,R.id.pic_choice_one,R.id.pic_choice_two,R.id.pic_choice_one,R.id.pic_choice_two,
          R.id.pic_choice_three,R.id.pic_choice_one,R.id.pic_choice_three,R.id.pic_choice_two,R.id.pic_choice_three,
          R.id.pic_choice_one,R.id.pic_choice_two,R.id.pic_choice_three,R.id.pic_choice_one,R.id.pic_choice_two};



    public int getPicQuestion(int a){
        int questionPic=picQuestion[a];
        return questionPic;
    }

    public int getPicCoice1(int a){
        int picoption1=picOption[a][0];
        return picoption1;
    }

    public int getPicCoice2(int a){
        int picoption2=picOption[a][1];
        return picoption2;
    }


    public int getPicCoice3(int a){
        int picoption3=picOption[a][2];
        return picoption3;
    }



    public int getPicanswer(int a){
        int picanswer=picAnswer[a];
        return picanswer;
    }



}
