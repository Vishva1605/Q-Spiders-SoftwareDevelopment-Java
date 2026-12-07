package com.practice.file_handling.chatgpt;

import java.io.*;

public class Main7 {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/chatgpt/txt/paragraph.txt");
        try(FileWriter fw = new FileWriter(file)){
            fw.write("Process finished with exit code 0\n");
            fw.write("Process finished with exit code 0\n");
            fw.write("Process finished with exit code 0\n");
            fw.write("Process finished with exit code 0\n");
            fw.write("Process finished with exit code 0\n");
            fw.write("Process finished with exit code 0\n");
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);){
            String l;
            int characters = 0;
            int words = 0;
            int lines = 0;
            while((l=br.readLine())!=null){
                characters += l.length();
                if(!l.trim().isEmpty()) {
                    String[] w = l.trim().split("\\s+");
                    words += w.length;
                }
                lines++;
            }
            System.out.println("Total Lines      : "+lines);
            System.out.println("Total Words      : "+words);
            System.out.println("Total Characters : "+characters);
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
