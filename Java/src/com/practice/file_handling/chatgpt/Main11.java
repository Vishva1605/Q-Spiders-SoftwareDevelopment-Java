package com.practice.file_handling.chatgpt;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main11 {
    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/students.txt"))){
            String s;
            int count = 0;
            int total = 0;
            while((s=br.readLine())!=null){
                String[] details = s.split(",");
                int score = Integer.parseInt(details[details.length-1]);
                if(score<40||score>75){
                    System.out.println(s);
                }
                total += score;
                count++;
            }
            System.out.println("Class Average : "+(total/count));
        }catch (IOException e){
            System.out.println("Error "+e.getMessage());
        }
    }
}
