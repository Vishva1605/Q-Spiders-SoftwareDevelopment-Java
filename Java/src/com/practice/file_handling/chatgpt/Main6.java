package com.practice.file_handling.chatgpt;

import java.io.*;

public class Main6 {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/chatgpt/txt/Employees.txt");
        try(FileWriter fw = new FileWriter(file)){
            fw.write("Employee Name : Vishva || Age : 21 || salary : 50000\n");
            fw.write("Employee Name : Vijay || Age : 22 || salary : 45000\n");
            fw.write("Employee Name : Akash || Age : 23 || salary : 22000\n");
            fw.write("Employee Name : Shyam || Age : 21 || salary : 80000\n");
            fw.write("Employee Name : Azar || Age : 21 || salary : 35000\n");
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);){
            String s;
            int count= 0;
            while((s=br.readLine())!=null){
                System.out.println(s);
                count++;
            }
            System.out.println("\nTotal Lines : "+count);
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
