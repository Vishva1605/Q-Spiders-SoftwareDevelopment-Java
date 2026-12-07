package com.practice.file_handling.chatgpt;

import java.io.*;

public class Main10 {
    public static void main(String[] args) {
        File file1 = new File("src/com/practice/file_handling/chatgpt/txt/ip.txt");
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file1))){
            bw.write("abcdefghijklmnopqrstuvwxyz\n");
            bw.write("\n");
            bw.write("1234567890\n");
            bw.write("\n");
            bw.write("!@#$%^&*()");
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        File file2 = new File("src/com/practice/file_handling/chatgpt/txt/op.txt");
        try(BufferedReader br = new BufferedReader(new FileReader(file1));
            BufferedWriter bw = new BufferedWriter(new FileWriter(file2))){
            String s;
            while((s=br.readLine())!=null){
                if(!s.trim().isEmpty()){
                    bw.write(s+"\n");
                }
            }
        }catch (IOException e){
            System.out.println("Error "+e.getMessage());
        }
    }
}
