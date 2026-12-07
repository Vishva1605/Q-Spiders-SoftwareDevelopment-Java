package com.practice.projects.login;

import java.util.Scanner;
public class Credential {
    static boolean Acc_exists;
    static int db_uid;
    static int db_pwd;
    static long contact;
    static Scanner sc = new Scanner(System.in);
    public static void signUp(){
    if(Acc_exists){
        System.out.println("Account already exist");
    }else{
        System.out.print("\t\t\tEnter your user id : ");
        db_uid = sc.nextInt();
        System.out.print("\t\t\tEnter your password : ");
        db_pwd = sc.nextInt();
        System.out.print("\t\t\tEnter contact Number : ");
        contact = sc.nextLong();
        Acc_exists = true;
        System.out.println("\t\t\tAccount created ...........");
    }
    }
    public static boolean login(){
          if(Acc_exists){
               System.out.print("enter the user id : ");
               int user_id = sc.nextInt();
               System.out.print("enter the user password : ");
               int user_pwd = sc.nextInt();
               if(user_id == db_uid && db_pwd == user_pwd){
                   return true;
               }else{
                System.out.println("Invalid user id ..........");
               }
          }else{
            System.out.println("you need to create the account first ");
          }
          return false;
    }
    public static void forgotPassword()throws Exception{
        if(Acc_exists){
            System.out.print("Enter the user id : ");
            int user_id = sc.nextInt();
            System.out.println("Enter the phone number : ");
           long user_contact = sc.nextLong();
           
           if(user_contact == contact && user_id == db_uid){
            System.out.println("Generating otp .....");
             Thread.sleep(2000);
            int sys_otp = (int)(Math.random()*9999+9999);
            System.out.println("otp  : "+sys_otp);
            System.out.print("Enter Here : ");
            int user_otp = sc.nextInt();
            if(user_otp == sys_otp){
                System.out.println("Enter new password : ");
                db_pwd = sc.nextInt();
                System.out.println("password has been updated....");
            }else{
                System.out.println("login failed......");
            }
           }else{
            System.out.println("Login failed..........");
           }
        }else{
            System.out.println("You need to create the account first .. ");
        }
    }
    public static void main(String[] args)throws Exception{
        boolean flag = true;
        do{
            System.out.println("\t\t\tLogin Master");
            System.out.println("\t\t---------------------------");
            System.out.println("\t\t\t1.Signup\n\t\t\t2.Login\n\t\t\t3.Forgot Password\n\t\t\t4.Exit");
            System.out.print("Enter your choice : ");
            int choice = sc.nextInt();
            switch(choice){
             case 1 -> signUp();
             case 2 -> {boolean res = login();
                if(res){
                    home();
                }
            }
            case 3 -> forgotPassword();
            case 4 ->flag = false;
            default -> System.out.println("Invalid choice ......");

        }

    }while(flag);
     System.out.println("\t\t\tThank you...........");
}
   
    public static void home()throws Exception{
        boolean flag = true;
        do{
           System.out.println("\t\t\tLevels");
           System.out.println("\t\t-----------------------");
           System.out.println("\t\t\t1.Easy level\n\t\t\t2.medium level\n\t\t\t3.Hard level\n\t\t\t4.Exit");
           System.out.print("Enter your choice : ");
           int choice = sc.nextInt();
           switch(choice){
            case 1 ->{
            boolean temp = true;
            do{
            System.out.println("\t\t\tEasy level");
            System.out.println("\t\t----------------------------");
            System.out.println("\t\t\t1.Largest of two number\n\t\t\t2.Even or Odd\n\t\t\t3.Exit");
            System.out.print("Enter your choice : ");
            int op = sc.nextInt();
            switch(op){
             case 1 ->System.out.println(findLargestOfTwo());
             case 2->System.out.println(findEvenOrOdd()?"Even":"odd");
             case 3->temp = false;
             default ->System.out.println("Invalid option");
            }
            }while(temp);
            }
            case 2 ->{
            boolean temp = true;
            do{
            System.out.println("\t\t\tMedium level");
            System.out.println("\t\t-------------------------------");
            System.out.println("\t\t\t1.Factorial\n\t\t\t2.sum of N Natural number \n\t\t\t3.Exit");
            System.out.print("Enter your choice : ");
            int op = sc.nextInt();
            switch(op){
             case 1 ->System.out.println(findFactorial());
             case 2->System.out.println(findSumOfNaturaLNo());
             case 3->temp = false;
             default ->System.out.println("Invalid option");
            }

            }while(temp);
            }
            case 3 ->{
            
             boolean temp = true;
            do{
            System.out.println("\t\t\tHard level");
            System.out.println("\t\t-------------------------");
            System.out.println("\t\t\t1.prime\n\t\t\t2.palindrome\n\t\t\t3.Exit");
            System.out.print("Enter your choice : ");
            int op = sc.nextInt();
            switch(op){
             case 1 ->System.out.println(findPrime()?"Prime":"Not a Prime");
             case 2->System.out.println(findPalindrome()?"Palindrome":"Not a palindrome");
             case 3->temp = false;
             default ->System.out.println("Invalid option");
            }

            }while(temp);
            }
            case 4 -> flag = false;
            default ->System.out.println("Invalid choice .........");
           }
        }while(flag);
        System.out.println("previous page ................");
        Thread.sleep(3000);
    }
    public static int findLargestOfTwo(){
        System.out.print("Enter the first number : ");
        int a = sc.nextInt();
         System.out.print("Enter the second number : ");
           int b = sc.nextInt();
           if(a>b){
            return a;
           }
           return b;
   }
   public static boolean findEvenOrOdd(){
    System.out.print("Enter the number : ");
    int a = sc.nextInt();
    return a %2 == 0;
   }
   public static int findFactorial(){
    System.out.print("Enter the number : ");
    int a = sc.nextInt();
    int fact = 1;
    for(int i = a ; i >=2;i--){
      fact = fact * i;
    }
    return fact;
   }
   public static int findSumOfNaturaLNo(){
    System.out.print("Enter the number : ");
    int a = sc.nextInt();
    int sum = 0;
    for(int i = 1;i <=a; i++){
       sum = sum+i;
    }
    return sum;
   }
   public static boolean findPrime(){
    System.out.print("Enter the number : ");
    int a = sc.nextInt();
    for(int i = 2; i*i <= a;i++){
        if(a %i==0){
            return false;
        }
    }
    return true;
   }
   public static boolean findPalindrome(){
    System.out.print("Enter the number : ");
    int a = sc.nextInt();
    int reverse = 0;
    int temp = a;
    while(a > 0){
   reverse = reverse *10 + (a%10);
   a = a/10;
    }
    return reverse == temp;
   }
}
