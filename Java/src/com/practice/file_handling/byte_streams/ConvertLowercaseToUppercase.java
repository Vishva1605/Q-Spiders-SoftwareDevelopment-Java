package com.practice.file_handling.byte_streams;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ConvertLowercaseToUppercase {
    public static void main(String[] args) {
        try(FileInputStream fis = new FileInputStream("src/com/practice/file_handling/byte_streams/text_files/input.txt");
            FileOutputStream fos = new FileOutputStream(new File("src/com/practice/file_handling/byte_streams/text_files/output.txt"))){
            int ch;
            while((ch=fis.read())!=-1){
                char c = (char)ch;
                if(c>='a'&&c<='z'){
                    c = (char) (c-32);
                }
                fos.write(c);
            }
            System.out.println("Done");
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
