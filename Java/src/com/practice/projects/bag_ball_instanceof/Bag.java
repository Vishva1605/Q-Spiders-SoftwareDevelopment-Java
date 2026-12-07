package com.practice.projects.bag_ball_instanceof;

public class Bag {
    Ball bag;
    public void addBall(Ball b){
        bag = b;
    }
    public void removeBall(){
        bag = null;
    }
    public boolean isBagEmpty(){
        return bag==null;
    }
    public void showGame(){
        if(isBagEmpty()){
            System.out.println("Bag is Empty");
            return;
        }
        if(bag instanceof BasketBall){
            System.out.println(((BasketBall)bag).game);
        }else{
            System.out.println(((Tennis)bag).game);
        }
    }
}
