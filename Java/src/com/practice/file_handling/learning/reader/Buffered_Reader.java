package com.practice.file_handling.learning.reader;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Buffered_Reader {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/text_files/practice_project2.txt");
        try(FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);){
            String s = br.readLine();
            while(s!=null){
                System.out.println(s);
                s = br.readLine();
            }
        }catch (IOException e){
            System.out.println("IO Exception Occurs : "+ e.getMessage());
        }
    }
}
