package com.practice.basics;

public class StaticBlockExecution{
    static{
        System.out.println("c");
    }
    static boolean x = true;
    public static void main(String[] args) {
        System.out.println("X : "+x);
        System.out.println("X : "+B.x);
        A.display();
        System.out.println("X : "+B.x);
        System.out.println("Bye");
    }
}
class A{
    static{
        System.out.println("A");
    }
    public static void display() {
        System.out.println("Main A");
    }
}
class B{
    static{
        System.out.println("B");
    }
    static int x = 100;
    public static void main(String[] args) {
        System.out.println("Main B");
    }
}
