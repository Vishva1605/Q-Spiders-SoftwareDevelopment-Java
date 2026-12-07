package com.practice.file_handling.learning.writer;

import java.io.*;

public class Print_Stream {
    public static void main(String[] args) throws IOException {
        File file = new File("src/com/practice/file_handling/text_files/printstream.txt");
        file.createNewFile();
        PrintStream pw = new PrintStream(file);
        pw.println("This is My Fist PrintStream Program");
        pw.flush();
        pw.close();
        System.out.println("Done");
    }
}
