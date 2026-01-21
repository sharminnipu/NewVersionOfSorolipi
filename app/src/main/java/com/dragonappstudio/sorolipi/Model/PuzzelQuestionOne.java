package com.dragonappstudio.sorolipi.Model;

import com.dragonappstudio.sorolipi.R;

/**
 * Created by Nipu on 5/28/2018.
 */

public class PuzzelQuestionOne {

    public int mPuzzelOption [][]={{R.drawable.a_one,R.drawable.a_two,R.drawable.a_three,R.drawable.a_four},
            {R.drawable.b_one,R.drawable.b_two,R.drawable.b_three,R.drawable.b_four},
            {R.drawable.c_one,R.drawable.c_two,R.drawable.c_three,R.drawable.c_four},
            {R.drawable.d_one,R.drawable.d_two,R.drawable.d_three,R.drawable.d_four},
            {R.drawable.e_one,R.drawable.e_two,R.drawable.e_three,R.drawable.e_four}};

    public int mPuzzelChoice [][]={{R.drawable.a_puzzel_three,R.drawable.a_puzzel_one,R.drawable.a_puzzel_four,R.drawable.a_puzzel_two},
            {R.drawable.b_puzzel_one,R.drawable.b_puzzel_three,R.drawable.b_puzzel_two,R.drawable.b_puzzel_four},
            {R.drawable.c_puzzel_two,R.drawable.c_puzzel_three,R.drawable.c_puzzel_four,R.drawable.c_puzzel_one},
            {R.drawable.d_puzzel_one,R.drawable.d_puzzel_two,R.drawable.d_puzzel_four,R.drawable.d_puzzel_three},
            {R.drawable.e_puzzel_four,R.drawable.e_puzzel_three,R.drawable.e_puzzel_two,R.drawable.e_puzzel_one}};



    public int getPuzzelOption1(int a){
        int puzzeloption0=mPuzzelOption[a][0];
        return puzzeloption0;
    }

    public int getPuzzelOption2(int a){
        int puzzeloption1=mPuzzelOption[a][1];
        return puzzeloption1;
    }

    public int getPuzzelOption3(int a){
        int puzzeloption2=mPuzzelOption[a][2];
        return puzzeloption2;
    }


    public int getPuzzelOption4(int a){
        int puzzeloption3=mPuzzelOption[a][3];
        return puzzeloption3;
    }

    public int getpuzzelChioce1(int a){
        int puzzelchoice0=mPuzzelChoice[a][0];
        return puzzelchoice0;
    }

    public int getpuzzelChioce2(int a){
        int puzzelchioce1=mPuzzelChoice[a][1];
        return puzzelchioce1;
    }
    public int getpuzzelChioce3(int a){
        int puzzelchioce2=mPuzzelChoice[a][2];
        return puzzelchioce2;
    }

    public int getpuzzelChioce4(int a){
        int puzzelchioce3=mPuzzelChoice[a][3];
        return puzzelchioce3;
    }



}
