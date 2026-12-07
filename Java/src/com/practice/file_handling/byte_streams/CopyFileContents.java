package com.practice.file_handling.byte_streams;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;

public class CopyFileContents {
    public static void main(String[] args) {
        File file1 = new File("src/com/practice/file_handling/byte_streams/text_files/CopyFileContents_source.txt");
        try(FileOutputStream fos = new FileOutputStream(file1);
            FileInputStream fis = new FileInputStream(file1)){
            fos.write("Hi This is the task named as copy file contents.".getBytes());
            int ch;
            while((ch=fis.read())!=-1){
                System.out.print((char)ch);
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
        File file2 = new File("src/com/practice/file_handling/byte_streams/text_files/CopyFileContents_destination.txt");
        try(FileInputStream fis = new FileInputStream(file1);
            FileOutputStream fos = new FileOutputStream(file2)){
            int ch;
            while((ch=fis.read())!=-1){
                fos.write((char)ch);
            }
            System.out.println("File Copied Successfully");
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
        System.out.println("File Copied Successfully");
    }
}
