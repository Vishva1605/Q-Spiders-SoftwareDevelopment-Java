package com.practice.file_handling.chatgpt;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main2 {
    public static void main(String[] args) {
        File file1 = new File("src/com/practice/file_handling/chatgpt/txt/source.txt");
        File file2 = new File("src/com/practice/file_handling/chatgpt/txt/destination.txt");
        //writing
        try(FileWriter fw = new FileWriter(file1);){
            fw.write("Hi I'm Vishva.\n");
            fw.write("This is my File Reader Practice Sum.");
        }catch(IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        //copying
        try(FileReader fr = new FileReader("src/com/practice/file_handling/chatgpt/txt/source.txt");
            FileWriter fw = new FileWriter(file2)){
            int ch;
            while((ch=fr.read())!=-1){
                fw.write(ch);
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        //display
        try(FileReader fr = new FileReader("src/com/practice/file_handling/chatgpt/txt/destination.txt")){
            int ch;
            while((ch=fr.read())!=-1){
                System.out.print((char)ch);
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
