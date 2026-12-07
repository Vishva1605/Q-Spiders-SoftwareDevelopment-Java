package com.practice.file_handling.chatgpt;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Practice1 {
    public static void main(String[] args) throws IOException {
        File file = new File("Student.txt");
        FileWriter fw = new FileWriter(file);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write("Name : Vishva\n");
        bw.write("Department : CSE\n");
        bw.write("CGPA : 8.2");
        bw.flush();
        bw.close();
        System.out.println("File Written SuccessFully");
    }
}
