package com.practice.file_handling.byte_streams;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class SeparateEvenAndOddNumbers {
    public static void main(String[] args) {
        File odd = new File("src/com/practice/file_handling/byte_streams/text_files/odd.txt");
        File even = new File("src/com/practice/file_handling/byte_streams/text_files/even.txt");
        try(FileInputStream fis = new FileInputStream("src/com/practice/file_handling/byte_streams/text_files/numbers.txt");
            FileOutputStream fos1 = new FileOutputStream(odd);
            FileOutputStream fos2 = new FileOutputStream(even)){
            int ch;
            int tot = 0;
            int pow = 1;
            while((ch=fis.read())!=-1){
                char c = (char)ch;
                int n = ch-'0';
                if(c!=' '){
                    tot = tot*pow+n;
                    pow *= 10;
                }else{
                    if(tot%2!=0){
                        fos1.write(String.valueOf(tot+" ").getBytes());
                    }else{
                        fos2.write(String.valueOf(tot+" ").getBytes());
                    }
                    tot = 0;
                    pow = 1;
                }
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
