package com.practice.file_handling.object_streams;

import java.io.*;

public class Bank_Account_System {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/object_streams/text_files/bank.txt");
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))){
            BankAccount[] bankAccounts = new BankAccount[3];
            bankAccounts[0] = new BankAccount(2216171,"arun",80000);
            bankAccounts[1] = new BankAccount(2216172,"divya",76000);
            bankAccounts[2] = new BankAccount(2216173,"gokul",4000);
            for(BankAccount b : bankAccounts){
                oos.writeObject(b);
            }
            try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))){
                double totalBalance = 0;
                while(true){
                    try{
                        BankAccount b = (BankAccount) ois.readObject();
                        if(b.getBalance()>10000){
                            System.out.println(b);
                        }
                        totalBalance += b.getBalance();
                    }catch(EOFException e){
                        break;
                    }
                }
                System.out.println("Total Balance of All Accounts : "+totalBalance);
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
    }
}
