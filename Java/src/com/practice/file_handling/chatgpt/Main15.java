package com.practice.file_handling.chatgpt;

import java.io.*;

public class Main15 {
    public static void main(String[] args) {
        try (PrintStream ps = new PrintStream("src/com/practice/file_handling/chatgpt/txt/report.txt")) {
            cwlCount(ps);
            vcdsCount(ps);
            maxFrequency(ps);
            uppercase(ps);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void cwlCount(PrintStream ps) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/master.txt"));) {
            int characters = 0;
            int words = 0;
            int lines = 0;
            String s;
            while ((s = br.readLine()) != null) {
                characters += s.length();
                if (!s.trim().isEmpty()) {
                    String[] w = s.split("\\s+");
                    words += w.length;
                }
                lines++;
            }
            ps.println("Characters Count : " + characters);
            ps.println("Words Count : " + words);
            ps.println("Lines Count : " + lines);
        }
    }

    public static void vcdsCount(PrintStream ps) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/master.txt"));) {
            int vowels = 0;
            int consonants = 0;
            int digits = 0;
            int splCharacters = 0;
            int ch;

            while ((ch = br.read()) != -1) {
                char c = (char) ch;
                if (Character.isLetter(c)) {
                    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
                        vowels++;
                    } else {
                        consonants++;
                    }
                } else if (Character.isDigit(c)) {
                    digits++;
                } else if(!Character.isWhitespace(c)){
                    splCharacters++;
                }
            }
            ps.println("Vowels Count : " + vowels);
            ps.println("Consonants Count : " + consonants);
            ps.println("Digits Count : " + digits);
            ps.println("Special Characters Count : " + splCharacters);
        }
    }

    public static void maxFrequency(PrintStream ps) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/master.txt"));) {
            int max = 0;
            int idx = 0;
            int[] arr = new int[256];
            int ch;

            while ((ch = br.read()) != -1) {
                if (!Character.isWhitespace((char)ch)) {
                    arr[(char) ch]++;
                }
            }
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                    idx = i;
                }
            }
            ps.println("Most Frequently Occurring Character : '" + (char) idx + "' count : " + max);
        }
    }

    public static void uppercase(PrintStream ps) throws IOException {
        File file = new File("src/com/practice/file_handling/chatgpt/txt/upcase.txt");
        try (BufferedReader br = new BufferedReader(new FileReader("src/com/practice/file_handling/chatgpt/txt/master.txt"));
             BufferedWriter bw = new BufferedWriter(new FileWriter(file));) {
            int ch;
            while ((ch = br.read()) != -1) {
                if (ch >= 97 && ch <= 122) {
                    ch -= 32;
                    bw.write((char) ch);
                } else {
                    bw.write((char) ch);
                }
            }
        }
        try(BufferedReader br1 = new BufferedReader(new FileReader(file));) {
            String s;
            while ((s = br1.readLine()) != null) {
                ps.println(s);
            }
        }
    }
}