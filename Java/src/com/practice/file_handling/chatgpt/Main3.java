package com.practice.file_handling.chatgpt;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main3 {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/chatgpt/txt/data.txt");
        try(FileWriter fw = new FileWriter(file)){
            fw.write("Hi my name is azul. I am from Chennai.\n");
            fw.write("I'm working on IT.");
        }catch(IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(FileReader fw = new FileReader(file)){
            int count = 0;
            int ch;
            while((ch=fw.read())!=-1){
                if((char)ch != ' '){
                    count++;
                }
            }
            System.out.println("Total Characters in \"data.txt\" : "+count);
        }catch(IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
