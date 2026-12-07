package com.practice.projects.bank_accounts;

public class Bank {
    private final String branch;
    private final String ifsc;
    Account[] acc;

    public Bank(String branch, String ifsc, Account[] acc) {
        this.branch = branch;
        this.ifsc = ifsc;
        this.acc = acc;
    }

    public void addAccount(Account a) {
        for (int i = 0; i < acc.length; i++) {
            if (acc[i] == null) {
                acc[i] = a;
                break;
            }
        }
    }

    public void searchAccount(long contact) {
        int idx = Main.accountMenu();
        switch (idx){
            case 1 -> {
                for (Account a : acc) {
                    if (a != null && (a instanceof SavingAccount && ((SavingAccount) a).contact == contact)) {
                        System.out.println("\nACCOUNT FOUND");
                        System.out.println("---------------------------------");
                        System.out.println("NAME         : " + ((SavingAccount) a).name);
                        System.out.println("CONTACT      : " + ((SavingAccount) a).contact);
                        System.out.println("ACCOUNT NO   : " + ((SavingAccount) a).accountNo);
                        System.out.println("ACCOUNT TYPE : SAVINGS ACCOUNT");
                        System.out.println("BALANCE      : " + ((SavingAccount) a).balance);
                        System.out.println("---------------------------------");
                        return;
                    }
                }
                System.out.println("SAVING ACCOUNT NOT FOUND");
            }
            case 2 -> {
                for (Account a : acc) {
                    if (a != null && (a instanceof CurrentAccount && ((CurrentAccount) a).contact == contact)) {
                        System.out.println("\nACCOUNT FOUND");
                        System.out.println("---------------------------------");
                        System.out.println("NAME         : " + ((CurrentAccount) a).name);
                        System.out.println("CONTACT      : " + ((CurrentAccount) a).contact);
                        System.out.println("ACCOUNT NO   : " + ((CurrentAccount) a).accountNo);
                        System.out.println("ACCOUNT TYPE : CURRENT ACCOUNT");
                        System.out.println("BALANCE      : " + ((CurrentAccount) a).balance);
                        System.out.println("---------------------------------");
                        return;
                    }
                }
                System.out.println("CURRENT ACCOUNT NOT FOUND");
            }
            case 3 -> System.out.println("EXIT FROM SEARCH ACCOUNT");
            default -> System.out.println("INVALID CHOICE");
        }
    }

    public void deleteAccount(long contact) {
        int idx = Main.accountMenu();
        switch (idx) {
            case 1 -> {
                for(int i=0;i<acc.length;i++){
                    if(acc[i]!=null && (acc[i] instanceof SavingAccount && ((SavingAccount) acc[i]).contact ==contact)){
                        acc[i] = null;
                        System.out.println("SAVING ACCOUNT DELETED SUCCESSFULLY");
                        return;
                    }
                }
                System.out.println("UNABLE TO DELETE. SAVING ACCOUNT NOT FOUND");
            }
            case 2 -> {
                for(int i=0;i<acc.length;i++){
                    if(acc[i]!=null && (acc[i] instanceof CurrentAccount && ((CurrentAccount) acc[i]).contact == contact)){
                        acc[i] = null;
                        System.out.println("CURRENT ACCOUNT DELETED SUCCESSFULLY");
                        return;
                    }
                }
                System.out.println("UNABLE TO DELETE. CURRENT ACCOUNT NOT FOUND");
            }
            case 3 -> System.out.println("EXIT FROM DELETE ACCOUNT");
            default -> System.out.println("INVALID CHOICE");
        }
    }

    public void displaySavingsAccount(){
        if(accountIsEmpty()){
            System.out.println("ACCOUNT LIST IS EMPTY");
            return;
        }
        System.out.println("SAVINGS ACCOUNTS");
        for(Account a : acc){
            if(a instanceof SavingAccount){
                System.out.println("-----------------------");
                System.out.println("NAME         : " + ((SavingAccount) a).name);
                System.out.println("CONTACT      : " + ((SavingAccount) a).contact);
                System.out.println("ACCOUNT NO   : " + ((SavingAccount) a).accountNo);
                System.out.println("BALANCE      : " + ((SavingAccount) a).balance);
                System.out.println("-----------------------");
            }
        }
    }

    public void displayCurrentAccount(){
        if(accountIsEmpty()){
            System.out.println("ACCOUNT LIST IS EMPTY");
            return;
        }
        System.out.println("CURRENT ACCOUNTS");
        for(Account a : acc){
            if(a instanceof CurrentAccount){
                System.out.println("------------------------");
                System.out.println("NAME         : " + ((CurrentAccount) a).name);
                System.out.println("CONTACT      : " + ((CurrentAccount) a).contact);
                System.out.println("ACCOUNT NO   : " + ((CurrentAccount) a).accountNo);
                System.out.println("BALANCE      : " + ((CurrentAccount) a).balance);
                System.out.println("------------------------");
            }
        }
    }

    public void displayBankDetails(){
        System.out.println("BANK DETAILS");
        System.out.println("-----------------------");
        String name = "INDIAN BANK";
        System.out.println("NAME   : "+ name);
        System.out.println("BRANCH : "+branch);
        System.out.println("IFSC   : "+ifsc);
        System.out.println("-----------------------");
    }

    public void displayAccountBySort(){
        if(accountIsEmpty()){
            System.out.println("ACCOUNT LIST IS EMPTY. UNABLE TO SORT");
            return;
        }
        for(int i=0;i<acc.length-1;i++){
            for(int j=0;j<acc.length-1-i;j++){
                //This if Condition used for safety project also works well without this if Loop.
                if (acc[j] == null || acc[j + 1] == null) {
                    continue;
                }
                double a = 0;
                if(acc[j] instanceof SavingAccount){
                    a = ((SavingAccount) acc[j]).balance;
                } else if (acc[j] instanceof CurrentAccount) {
                    a = ((CurrentAccount) acc[j]).balance;
                }
                double b = 0;
                if(acc[j+1] instanceof SavingAccount){
                    b = ((SavingAccount) acc[j+1]).balance;
                }else if(acc[j+1] instanceof CurrentAccount){
                    b = ((CurrentAccount) acc[j+1]).balance;
                }
                if(a>b){
                    Account temp = acc[j];
                    acc[j] = acc[j+1];
                    acc[j+1] = temp;
                }
            }
        }
        System.out.println("ALL ACCOUNTS IN SORTED ORDER BY BALANCE");
        for(Account a : acc){
            if(a instanceof SavingAccount){
                savingAccountDetail(a);
            }else if(a instanceof CurrentAccount){
                currentAccountDetail(a);
            }
        }
    }
    public void savingAccountDetail(Account a){
        System.out.println("-----------------------");
        System.out.println("NAME         : " + ((SavingAccount) a).name);
        System.out.println("CONTACT      : " + ((SavingAccount) a).contact);
        System.out.println("ACCOUNT NO   : " + ((SavingAccount) a).accountNo);
        System.out.println("ACCOUNT TYPE : SAVING ACCOUNT");
        System.out.println("BALANCE      : " + ((SavingAccount) a).balance);
        System.out.println("-----------------------");
    }
    public void currentAccountDetail(Account a){
        System.out.println("---------------------------------");
        System.out.println("NAME         : " + ((CurrentAccount) a).name);
        System.out.println("CONTACT      : " + ((CurrentAccount) a).contact);
        System.out.println("ACCOUNT NO   : " + ((CurrentAccount) a).accountNo);
        System.out.println("ACCOUNT TYPE : CURRENT ACCOUNT");
        System.out.println("BALANCE      : " + ((CurrentAccount) a).balance);
        System.out.println("---------------------------------");
    }
    public boolean isAccountAvailable() {
        for(Account a : acc){
            if(a==null){
                return true;
            }
        }
        return false;
    }

    public void depositIntoAccount(long contact,double amount){
        int idx = Main.accountMenu();
        switch(idx) {
            case 1 -> {
                boolean found = false;
                for (Account a : acc) {
                    if (a!=null && (a instanceof SavingAccount && ((SavingAccount) a).contact == contact)) {
                        found = true;
                        a.deposit(amount);
                        break;
                    }
                }
                if(!found){
                    System.out.println("UNABLE TO DEPOSIT. SAVINGS ACCOUNT NOT FOUND");
                }
            }
            case 2 -> {
                boolean found = false;
                for(Account a : acc){
                    if (a!=null && (a instanceof CurrentAccount && ((CurrentAccount) a).contact == contact)) {
                        found = true;
                        a.deposit(amount);
                        break;
                    }
                }
                if(!found){
                    System.out.println("UNABLE TO DEPOSIT. CURRENT ACCOUNT NOT FOUND");
                }
            }
            case 3 -> System.out.println("EXIT FROM DEPOSIT");
            default -> System.out.println("INVALID CHOICE");
        }
    }

    public void withdrawFromAccount(long contact,double amount){
        int idx = Main.accountMenu();
        switch(idx) {
            case 1 -> {
                boolean found = false;
                for (Account a : acc) {
                    if (a!=null && (a instanceof SavingAccount && ((SavingAccount) a).contact == contact)) {
                        found = true;
                        a.withdraw(amount);
                        break;
                    }
                }
                if(!found){
                    System.out.println("UNABLE TO DEPOSIT. SAVINGS ACCOUNT NOT FOUND");
                }
            }
            case 2 -> {
                boolean found = false;
                for(Account a : acc){
                    if (a!=null && (a instanceof CurrentAccount && ((CurrentAccount) a).contact == contact)) {
                        found = true;
                        a.withdraw(amount);
                        break;
                    }
                }
                if(!found){
                    System.out.println("UNABLE TO WITHDRAW. CURRENT ACCOUNT NOT FOUND");
                }
            }
            case 3 -> System.out.println("EXIT FROM WITHDRAW");
            default -> System.out.println("INVALID CHOICE");
        }
    }
    public void checkBalanceInAccount(long contact){
        int idx = Main.accountMenu();
        switch(idx) {
            case 1 -> {
                boolean found = false;
                for (Account a : acc) {
                    if (a instanceof SavingAccount && ((SavingAccount) a).contact == contact) {
                        found = true;
                        a.checkBalance();
                        break;
                    }
                }
                if(!found){
                    System.out.println("UNABLE TO CHECK BALANCE. SAVINGS ACCOUNT NOT FOUND");
                }
            }
            case 2 -> {
                boolean found = false;
                for(Account a : acc){
                    if (a instanceof CurrentAccount && ((CurrentAccount) a).contact == contact) {
                        found = true;
                        a.checkBalance();
                        break;
                    }
                }
                if(!found){
                    System.out.println("UNABLE TO CHECK BALANCE. CURRENT ACCOUNT NOT FOUND");
                }
            }
            case 3 -> System.out.println("EXIT FROM CHECK BALANCE");
            default -> System.out.println("INVALID CHOICE");
        }
    }
    public boolean savingCheck(long contact) {
        for (Account a : acc) {
            if (a != null) {
                if (a instanceof SavingAccount && ((SavingAccount) a).contact == contact) {
                    System.out.println("CONTACT ALREADY EXITS IN SAVING ACCOUNT. CANNOT ABLE TO CREATE ACCOUNT WITH THIS CONTACT : " + contact);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean currentCheck(long contact){
        for(Account a : acc){
            if(a!=null){
                if(a instanceof CurrentAccount && ((CurrentAccount) a).contact == contact){
                    System.out.println("CONTACT ALREADY EXITS IN CURRENT ACCOUNT. CANNOT ABLE TO CREATE ACCOUNT WITH THIS CONTACT : " + contact);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean accountIsEmpty(){
        int i = 0;
        for(Account a : acc){
            if(a==null){
                i++;
            }
        }
        return i==acc.length;
    }
}
