package com.practice.file_handling.chatgpt;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main8 {
    public static void main(String[] args) {
        String target = "time";
        try(BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/story.txt"))){
            String s;
            int count = 0;
            List<Integer> list = new ArrayList<>();
            for(int i=1;(s=br.readLine())!=null;i++){
                if(!s.trim().isEmpty()){
                    String[] words = s.split("\\s+");
                    boolean found = false;
                    for(String str : words){
                        if(str.equalsIgnoreCase(target)){
                            found = true;
                            count++;
                        }
                    }
                    if(found){
                        list.add(i);
                    }
                }
            }
            boolean b = !list.isEmpty();
            System.out.println("Target Word Present in Story ? : "+b);
            System.out.println("How many Times Target word Occurs : "+count);
            System.out.println("Line Numbers Where Target word is found : "+list);
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
