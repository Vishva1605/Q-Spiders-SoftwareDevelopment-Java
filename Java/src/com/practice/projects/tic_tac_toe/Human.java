package com.practice.projects.tic_tac_toe;

import java.util.Scanner;

public class Human extends Person{
    public Human(String name,char mark){
        this.name = name;
        this.mark = mark;
    }
    @Override
    public void makeMove(){
        Scanner sc = new Scanner(System.in);
        int row,col;
        do{
            System.out.print("Enter the row : ");
            row = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter the col : ");
            col = sc.nextInt();
            sc.nextLine();
        }while(!isValidMove(row,col));
        TicTacToe.placeMark(row,col,mark);
    }
}
