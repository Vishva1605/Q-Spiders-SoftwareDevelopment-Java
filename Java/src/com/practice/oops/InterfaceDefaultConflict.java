package com.practice.oops;

public class InterfaceDefaultConflict implements A,B {
    public static void main(String[] args) {
        InterfaceDefaultConflict obj = new InterfaceDefaultConflict();
        obj.display();
    }
    @Override
    public void display(){
        A.super.display();
    }
}
interface A {
    default void display(){
        System.out.println("Hello A");
    }
}
interface B {
    default void display(){
        System.out.println("Hello B");
    }
}