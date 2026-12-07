package com.practice.file_handling.chatgpt;

import java.io.*;

public class Main13 {
    public static void main(String[] args) {
        try(BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/file1.txt"))){
            String s;
            while((s=br.readLine())!=null){
                System.out.println(s);
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/file2.txt"))){
            String s;
            while((s=br.readLine())!=null){
                System.out.println(s);
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        File file = new File("src/com/practice/file_handling/chatgpt/txt/merged.txt");
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            BufferedReader br1 = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/file1.txt"));
            BufferedReader br2 = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/file2.txt"))){
            String s;
            while((s= br1.readLine())!=null){
                bw.write(s+"\n");
            }
            bw.write(",");
            while((s=br2.readLine())!=null){
                bw.write(s+"\n");
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/merged.txt"))){
            String s;
            while((s=br.readLine())!=null){
                System.out.println(s);
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
