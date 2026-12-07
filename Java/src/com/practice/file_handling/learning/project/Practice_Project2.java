package com.practice.file_handling.learning.project;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Practice_Project2 {
    public static void main(String[] args) throws IOException {
        Train[] passangers = {
          new Train("A",1,101,"M",true),
          new Train("B",2,102,"F",false),
          new Train("C",3,103,"F",true),
          new Train("D",4,104,"M",false),
          new Train("E",5,105,"M",false),
          new Train("F",6,106,"F",true),
          new Train("G",7,107,"M",false),
          new Train("H",8,108,"F",true),
          new Train("I",9,109,"M",false),
          new Train("J",10,1010,"F",false)
        };
        File file = new File("src/com/practice/file_handling/text_files/practice_project2.txt");
        file.createNewFile();
        FileWriter fw  = new FileWriter(file);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write("Ticker NOT BOOKED Passengers list\n");
        for(int i=0;i<passangers.length;i++){
            if(!passangers[i].ticketStatus){
                bw.write(passangers[i]+"\n");
            }
        }
        bw.flush();
        bw.close();
        System.out.println("Done");
    }
}
class Train{
    String name;
    int age;
    long contact;
    String gender;
    boolean ticketStatus;
    Train(String name,int age,long contact,String gender,boolean tickerStatus){
        this.name = name;
        this.age = age;
        this.contact = contact;
        this.gender = gender;
        this.ticketStatus = tickerStatus;
    }
    @Override
    public String toString(){
        return "["+name+", "+age+", "+contact+", "+gender+", "+ticketStatus+"]";
    }
}
