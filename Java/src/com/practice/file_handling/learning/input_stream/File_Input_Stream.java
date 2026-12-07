package com.practice.file_handling.learning.input_stream;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class File_Input_Stream {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/text_files/practice_project2.txt");
        try(FileInputStream fis = new FileInputStream(file);){
             int ascii = fis.read();
             while(ascii!=-1){
                 System.out.print((char)ascii);
                 ascii = fis.read();
             }
        }catch(IOException e){
            System.out.println("IOException Occurs : "+e.getMessage());
        }
    }
}
