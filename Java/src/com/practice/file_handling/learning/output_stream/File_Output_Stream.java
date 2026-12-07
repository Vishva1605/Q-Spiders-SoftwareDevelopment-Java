package com.practice.file_handling.learning.output_stream;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class File_Output_Stream {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/text_files/FileOutputStream.txt");
        try{
            try(FileOutputStream fos = new FileOutputStream(file);){
                String data = "Hi This is my First FileOutputStream Program.";
                fos.write(data.getBytes());
                System.out.println("Done");
            }
        } catch(IOException e){
            System.out.println("IOException Occurs : "+e.getMessage());
        }
    }
}
