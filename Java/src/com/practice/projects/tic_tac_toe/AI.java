package com.practice.projects.tic_tac_toe;

import java.util.Random;

public class AI extends Person{
    public AI(String name,char mark){
        this.name = name;
        this.mark = mark;
    }
    @Override
    public void makeMove() {
        Random r = new Random();
        int row,col;
        do{
            row = r.nextInt(3);
            col = r.nextInt(3);
        }while(!isValidMove(row,col));
        TicTacToe.placeMark(row,col,mark);
    }
}
