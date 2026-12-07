package com.practice.file_handling.chatgpt;

import java.io.*;

public class Main1 {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/chatgpt/txt/Student.txt");
        try(FileWriter fw = new FileWriter(file);){
            fw.write("Student Name\n");
            fw.write("Student Id\n");
            fw.write("Department");
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(FileReader fr = new FileReader("src/com/practice/file_handling/chatgpt/txt/Student.txt")){
            int ch = fr.read();
            while(ch!=-1){
                System.out.print((char)ch);
                ch = fr.read();
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
