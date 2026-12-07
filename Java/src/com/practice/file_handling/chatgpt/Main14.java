package com.practice.file_handling.chatgpt;

import java.io.*;

public class Main14 {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/chatgpt/txt/salaryReport.txt");
        try(PrintStream ps = new PrintStream(file);
            BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/employee.txt"))){
            String s;
            while((s=br.readLine())!=null){
                if(!s.trim().isEmpty()){
                    String[] details = s.split(",");
                    int salary = Integer.parseInt(details[details.length-1]);
                    int annualSalary = salary*12;
                    ps.println(s+","+annualSalary);
                }
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String s;
            while((s=br.readLine())!=null){
                System.out.println(s);
            }
        }catch (IOException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
