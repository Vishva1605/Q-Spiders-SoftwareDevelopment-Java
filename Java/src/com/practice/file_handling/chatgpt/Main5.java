package com.practice.file_handling.chatgpt;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main5 {
    public static void main(String[] args) {
        File file1 = new File("src/com/practice/file_handling/chatgpt/txt/input.txt");
        File file2 = new File("src/com/practice/file_handling/chatgpt/txt/uppercase.txt");
        try (FileWriter fw = new FileWriter(file1)) {
            fw.write("Hi I'm Shyam. I'm from Dubai.\n");
            fw.write("you have to convert lowercase character to uppercase here.");
        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
        try (FileReader fr = new FileReader(file1);
             FileWriter fw = new FileWriter(file2);) {
            int ch;
            while ((ch = fr.read()) != -1) {
                if (ch >= 97 && ch <= 122) {
                    ch -= 32;
                }
//                System.out.print((char) ch);
                fw.write((char) ch);
            }
        } catch (IOException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
