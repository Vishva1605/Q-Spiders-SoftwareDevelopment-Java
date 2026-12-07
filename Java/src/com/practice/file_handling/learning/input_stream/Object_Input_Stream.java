package com.practice.file_handling.learning.input_stream;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Object_Input_Stream {
    public static void main(String[] args) throws IOException {
        File file = new File("src/com/practice/file_handling/text_files/ObjectOutputStream.txt");
        try(FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis)){
            Object ref = ois.readObject();
            System.out.println(ref);
        }catch(Exception e){
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
