package com.practice.projects.tic_tac_toe;

public class PlayGame {
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        Human p1 = new Human("Vishva",'X');
        AI p2 = new AI("Robot",'O');
        Person con = p1;
        game.displayBoard();
        while(true){
            System.out.println(con.name+" Turn");
            con.makeMove();
            game.displayBoard();
            if(game.checkRowWin()||game.checkColWin()||game.checkDiagonalWin()){
                System.out.println(con.name+" WINS");
                break;
            }else if(game.checkForDraw()){
                System.out.println("Match is DRAW");
                break;
            }else{
                if(con==p1){
                    con=p2;
                }else{
                    con=p1;
                }
            }
        }
    }
}
