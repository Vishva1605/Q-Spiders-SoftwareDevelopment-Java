package com.practice.file_handling.chatgpt;

import java.io.FileReader;
import java.io.IOException;

public class Main12 {
    public static void main(String[] args) {
        try(FileReader fr = new FileReader("src/com/practice/file_handling/chatgpt/txt/character.txt")){
            int[] arr = new int[26];
            int ch;
            while((ch= fr.read())!=-1){
                if((ch)!=' ') {
                    arr[((char) ch) - 'a']++;
                }
            }
            int max = 0;
            int idx = 0;
            for(int i=0;i<arr.length;i++){
                if(arr[i]>0){
                    System.out.println("Character '"+(char)(i+'a')+"' : "+arr[i]);
                }
                if(arr[i]>max){
                    max = arr[i];
                    idx = i;
                }
            }
            System.out.println("Maximum Occurance '"+(char)(idx+'a')+"' : "+max);
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
