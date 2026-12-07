package com.practice.file_handling.learning.writer;
import java.io.*;

public class Buffer_Writter {
    public static void main(String[] args) throws IOException {
        File file = new File("src/com/practice/file_handling/text_files/bufferwriter.txt");
        file.createNewFile();
        FileWriter fw = new FileWriter(file,true);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write("This is My First Buffer Writer");
        bw.close();
        System.out.println("Done");
    }
}
