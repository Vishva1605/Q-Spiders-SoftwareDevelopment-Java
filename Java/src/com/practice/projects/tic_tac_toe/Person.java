package com.practice.projects.tic_tac_toe;

public abstract class Person {
    String name;
    char mark;
    public boolean isValidMove(int row,int col){
        if(row>=0 && row<=2 && col>=0 && col<=2){
            if(TicTacToe.board[row][col]==' '){
                return true;
            }
        }
        return false;
    }
    public abstract void makeMove();
}
