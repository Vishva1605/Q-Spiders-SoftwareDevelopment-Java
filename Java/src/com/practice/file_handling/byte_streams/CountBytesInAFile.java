package com.practice.file_handling.byte_streams;

import java.io.File;
import java.io.FileInputStream;

public class CountBytesInAFile {
    public static void main(String[] args) {
        try(FileInputStream fis = new FileInputStream("src/com/practice/file_handling/byte_streams/text_files/data.txt")){
            int totalCount = 0;
            int newLineCount = 0;
            int spacesCount = 0;
            int ch;
            while((ch=fis.read())!=-1){
                char c = (char)ch;
                if(c=='\n'){
                    newLineCount++;
                }else if(c==' '){
                    spacesCount++;
                }
                totalCount++;
            }
            System.out.println("Total Bytes    : "+totalCount);
            System.out.println("Total NewLine's: "+newLineCount);
            System.out.println("Total Spaces   : "+spacesCount);
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
