package com.practice.projects.tic_tac_toe_console;

import java.util.Random;
import java.util.Scanner;

abstract class Person {
    String name;
    char mark;
    static char[][] game = new char[3][3];

    Person(String name, char mark) {
        this.name = name;
        this.mark = mark;
    }

    void makeBoardReady() {
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                game[i][j] = ' ';
            }
        }
    }

    void displayBoard() {
        System.out.println("----------------");
        for (int i = 0; i <= 2; i++) {
            System.out.print("|");
            for (int j = 0; j <= 2; j++) {
                System.out.print(" " + game[i][j] + "  |");
            }
            System.out.println("\n----------------");
        }
    }

    boolean valid(int row, int col) {
        return row <= 2 && row >= 0 && col <= 2 && col >= 0 && game[row][col] == ' ';
    }

    abstract void placeMark();

    boolean isRowWin() {
        for (int i = 0; i <= 2; i++) {
            if (game[i][0] != ' ' && game[i][0] == game[i][1] && game[i][1] == game[i][2]) {
                return true;
            }
        }
        return false;
    }

    boolean isColWin() {
        for (int j = 0; j <= 2; j++) {
            if (game[0][j] != ' ' && game[0][j] == game[1][j] && game[1][j] == game[2][j]) {
                return true;
            }
        }
        return false;
    }

    boolean isDiagonalWin() {
        if (game[0][0] != ' ' && game[0][0] == game[1][1] && game[1][1] == game[2][2] ||
                game[0][2] != ' ' && game[0][2] == game[1][1] && game[1][1] == game[2][0]) {
            return true;
        }
        return false;
    }

    boolean isGameDraw() {
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                if (game[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    void mark(int row, int col) {
        game[row][col] = mark;
    }
}

class Human extends Person {
    Human(String name, char mark) {
        super(name, mark);
    }

    Scanner sc = new Scanner(System.in);

    @Override
    void placeMark() {
        int row, col;
        do {
            System.out.print("Enter the Row : ");
            row = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter the Col : ");
            col = sc.nextInt();
            sc.nextLine();
        } while (!valid(row, col));
        mark(row, col);
    }
}

class Robot extends Person {
    Robot(String name, char mark) {
        super(name, mark);
    }

    @Override
    void placeMark() {
        Random r = new Random();
        int row, col;
        do {
            row = r.nextInt(3);
            col = r.nextInt(3);
        } while (!valid(row, col));
        mark(row, col);
    }

}

public class TicTacToeConsole {
    public static void main(String[] args) throws Exception {
        Human p1 = new Human("Vishva", 'X');
        Robot p2 = new Robot("Robot", 'O');
        Person con = p1;
        con.makeBoardReady();
        con.displayBoard();
        do {
            System.out.println(con.name + " Turn");
            con.placeMark();
            con.displayBoard();
            if (con.isRowWin() || con.isColWin() || con.isDiagonalWin()) {
                System.out.println(con.name + " WIN'S");
                break;
            } else if (con.isGameDraw()) {
                System.out.println("GAME DRAW");
                break;
            } else {
                if (con == p1) {
                    con = p2;
                } else {
                    con = p1;
                }
            }
        } while (true);
        System.out.println();

    }
}
