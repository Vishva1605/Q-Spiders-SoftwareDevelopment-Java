package com.practice.file_handling.chatgpt;

import java.io.*;

public class Main9 {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/chatgpt/txt/notes.txt");
        try(FileWriter fw = new FileWriter(file)){
            fw.write("abcd");
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file,true))){
            bw.write("efgh");
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(FileReader fr = new FileReader(file)){
            int ch;
            while((ch=fr.read())!=-1){
                System.out.print((char)ch);
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
