package com.practice.math;

public class SqlFourVoid {
    public static void main(String[] args) {
        int sql = 4;
        print(sql,1);
    }
    public static void print(int sql,int i){
        if(i>sql){
            return;
        }
        System.out.println("Sql "+i);
        print(sql,i+1);
    }
}
