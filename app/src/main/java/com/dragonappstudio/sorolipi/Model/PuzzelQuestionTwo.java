package com.dragonappstudio.sorolipi.Model;

import com.dragonappstudio.sorolipi.R;

/**
 * Created by Nipu on 5/28/2018.
 */

public class PuzzelQuestionTwo {


    public int mPuzzelOptionTwo [][]={
            {R.drawable.f_one,R.drawable.f_two,R.drawable.f_three,R.drawable.f_four,R.drawable.f_five,R.drawable.f_six},
            {R.drawable.g_one,R.drawable.g_two,R.drawable.g_three,R.drawable.g_four,R.drawable.g_five,R.drawable.g_six},

            {R.drawable.i_one,R.drawable.i_two,R.drawable.i_three,R.drawable.i_four,R.drawable.i_five,R.drawable.i_six},
            {R.drawable.j_one,R.drawable.j_two,R.drawable.j_three,R.drawable.j_four,R.drawable.j_five,R.drawable.j_six},
            {R.drawable.h_one,R.drawable.h_two,R.drawable.h_three,R.drawable.h_four,R.drawable.h_five,R.drawable.h_six}};

    public int mPuzzelChoiceTwo [][]={
            {R.drawable.f_puzzel_three,R.drawable.f_puzzel_one,R.drawable.f_puzzel_four,R.drawable.f_puzzel_two,R.drawable.f_puzzel_six,R.drawable.f_puzzel_five},
            {R.drawable.g_puzzel_six,R.drawable.g_puzzel_three,R.drawable.g_puzzel_five,R.drawable.g_puzzel_four,R.drawable.g_puzzel_two,R.drawable.g_puzzel_one},

            {R.drawable.i_puzzel_five,R.drawable.i_puzzel_two,R.drawable.i_puzzel_four,R.drawable.i_puzzel_six,R.drawable.i_puzzel_three,R.drawable.i_puzzel_one},
            {R.drawable.j_puzzel_four,R.drawable.j_puzzel_one,R.drawable.j_puzzel_two,R.drawable.j_puzzel_six,R.drawable.j_puzzel_three,R.drawable.j_puzzel_four},
    {R.drawable.h_puzzel_four,R.drawable.h_puzzel_three,R.drawable.h_puzzel_six,R.drawable.h_puzzel_one,R.drawable.h_puzzel_five,R.drawable.h_puzzel_two}};


    public int getPuzzelTwoOption1(int a){
        int puzzeloptiontwo0=mPuzzelOptionTwo[a][0];
        return puzzeloptiontwo0;
    }

    public int getPuzzelTwoOption2(int a){
        int puzzeloptiontwo1=mPuzzelOptionTwo[a][1];
        return puzzeloptiontwo1;
    }

    public int getPuzzelTwoOption3(int a){
        int puzzeloptiontwo2=mPuzzelOptionTwo[a][2];
        return puzzeloptiontwo2;
    }


    public int getPuzzelTwoOption4(int a){
        int puzzeloptiontwo3=mPuzzelOptionTwo[a][3];
        return puzzeloptiontwo3;
    }



    public int getPuzzelTwoOption5(int a){
        int puzzeloptiontwo4=mPuzzelOptionTwo[a][4];
        return puzzeloptiontwo4;
    }


    public int getPuzzelTwoOption6(int a){
        int puzzeloptiontwo5=mPuzzelOptionTwo[a][5];
        return puzzeloptiontwo5;
    }

    public int getpuzzelTwoChioce1(int a){
        int puzzelchoicetwo0=mPuzzelChoiceTwo[a][0];
        return puzzelchoicetwo0;
    }

    public int getpuzzelTwoChioce2(int a){
        int puzzelchiocetwo1=mPuzzelChoiceTwo[a][1];
        return puzzelchiocetwo1;
    }
    public int getpuzzelTwoChioce3(int a){
        int puzzelchiocetwo2=mPuzzelChoiceTwo[a][2];
        return puzzelchiocetwo2;
    }

    public int getpuzzelTwoChioce4(int a){
        int puzzelchiocetwo3=mPuzzelChoiceTwo[a][3];
        return puzzelchiocetwo3;
    }


    public int getpuzzelTwoChioce5(int a){
        int puzzelchiocetwo4=mPuzzelChoiceTwo[a][4];
        return puzzelchiocetwo4;
    }

    public int getpuzzelTwoChioce6(int a){
        int puzzelchiocetwo5=mPuzzelChoiceTwo[a][5];
        return puzzelchiocetwo5;
    }



}
