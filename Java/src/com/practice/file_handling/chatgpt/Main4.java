package com.practice.file_handling.chatgpt;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main4 {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/chatgpt/txt/words.txt");
        try(FileWriter fw = new FileWriter(file)){
            fw.write("Hi I'm Shyam. I'm from dubai.");
            fw.write("you have to find vowels and consonants count here.");
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(FileReader fr = new FileReader(file)){
            int vowels = 0;
            int consonants = 0;
            int ch;
            while((ch=fr.read())!=-1){
                char c = (char)ch;
                if(Character.isLetter(c)){
                    if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
                        vowels++;
                    }else{
                        consonants++;
                    }
                }
            }
            System.out.println("Vowels : "+vowels+" || Consonants "+consonants);
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
