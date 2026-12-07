package com.practice.threads.creation;

public class Properties_Of_Thread extends Thread{
    public static void main(String[] args) {
        System.out.println("Hi I am "+currentThread().getName());
        System.out.println("Hey My ID is "+currentThread().getId());//threadId()
        System.out.println("Hey My Priority is "+currentThread().getPriority());
    }
}
