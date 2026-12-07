package com.practice.file_handling.byte_streams;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MergeTwoFilesIntoOne {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/byte_streams/text_files/merged.txt");
        try(FileInputStream fis1 = new FileInputStream("src/com/practice/file_handling/byte_streams/text_files/file1.txt");
            FileInputStream fis2 = new FileInputStream("src/com/practice/file_handling/byte_streams/text_files/file2.txt");
            FileOutputStream fos = new FileOutputStream(file,true);){
            int ch;
            while((ch=fis1.read())!=-1){
                fos.write((char)ch);
            }
            fos.write('\n');
            while((ch=fis2.read())!=-1){
                fos.write((char)ch);
            }
            try(FileInputStream fis = new FileInputStream(file);){
                while((ch=fis.read())!=-1){
                    System.out.print((char)ch);
                }
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
