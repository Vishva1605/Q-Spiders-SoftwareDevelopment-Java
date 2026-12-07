package com.practice.file_handling.learning.writer;

import java.io.*;

public class File_Writer {
    public static void main(String[] args) throws IOException {
        File file = new File("src/com/practice/file_handling/text_files/filewriter.txt");
        file.createNewFile();
        FileWriter fw = new FileWriter(file,true);
        fw.write("This is My First File Writer Program");
        fw.flush();
        fw.close();
        System.out.println("Done");
    }
}
