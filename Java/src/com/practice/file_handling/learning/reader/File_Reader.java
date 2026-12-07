package com.practice.file_handling.learning.reader;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class File_Reader {
    public static void main(String[] args)  {
        File file = new File("src/com/practice/file_handling/text_files/filewriter.txt");
        try(FileReader fr = new FileReader(file);){
            int acsii = fr.read();
            while(acsii != -1){
                System.out.print((char)acsii);
                acsii = fr.read();
            }
        }catch(IOException e){
            System.out.println("IO Exception Occurs : "+e.getMessage());
        }
    }
}
