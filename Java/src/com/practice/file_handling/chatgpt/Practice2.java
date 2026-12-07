package com.practice.file_handling.chatgpt;

import java.io.*;

public class Practice2 {
    public static void main(String[] args) throws IOException {
//        try(FileReader fr = new FileReader("Student.txt");
//            BufferedReader br = new BufferedReader(fr);){
//            String s;
//            while((s = br.readLine())!=null){
//                System.out.println(s);
//            }
            FileReader fr = new FileReader("Student.txt");
            char ch = (char) fr.read();
            while(ch!=-1){
                System.out.println(ch);
                ch = (char)fr.read();
            }
    }
}
