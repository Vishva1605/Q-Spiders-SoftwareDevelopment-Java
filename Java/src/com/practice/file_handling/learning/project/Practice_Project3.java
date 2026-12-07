package com.practice.file_handling.learning.project;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Practice_Project3 {
    public static void main(String[] args) {
        Trains[][] trains = new Trains[2][];
        trains[0] = new Trains[3];
        trains[1] = new Trains[2];
        //MGR CENTRAL
        trains[0][0] = new Trains(1001,"Chidambaram","MGR Central",getPassenger());
        trains[0][1] = new Trains(1002,"Bangalore","MGR Central",getPassenger());
        trains[0][2] = new Trains(1003,"Mumbai","MGR Central",getPassenger());
        //EGMORE
        trains[1][0] = new Trains(1004,"Chidamaram","Egmore",getPassenger());
        trains[1][1] = new Trains(1005,"Banglore","Egmore",getPassenger());

        File file = new File("src/com/practice/file_handling/text_files/Trains.txt");
        try{
            file.createNewFile();
            try(FileWriter fw = new FileWriter(file);
                BufferedWriter bw = new BufferedWriter(fw);){
                for(int i=0;i< trains.length;i++){
                    bw.write("\n\n\t\t\t\t"+trains[i][0].destination+" Passengers Report\n");
                    int total_count = 0;
                    for(int j=0;j<trains[i].length;j++){
                        bw.write("\nTrain_No : "+trains[i][j].train_no+" || Source : "+trains[i][j].source+" || Destination : "+trains[i][j].destination+"\n\n");
                        int count = 0;
                        for(Passenger p : trains[i][j].passengers){
                            if(!p.ticket_status){
                                bw.write("Name : "+p.name+" || Contact : "+p.contact+" || Gender : "+p.gender+" || Fine : 1000.RS\n");
                                count++;
                            }
                        }
                        bw.write("Total Fine Amount Collected in Train_no : "+trains[i][j].train_no+" is RS."+(1000*count)+"\n");
                        total_count += count;
                    }
                    bw.write("\nTotal Fine Amount Collected in "+trains[i][0].destination+" is RS."+(total_count*1000)+"\n");
                }
            }
        } catch (IOException e) {
            System.out.println("Exception Occurs : "+e.getMessage());
        }
        System.out.println("Done");
    }
    public static Passenger[] getPassenger(){
        Passenger p1 = new Passenger("Aarav Sharma", "Male", true, 9876543210L);
        Passenger p2 = new Passenger("Diya Patel", "Female", true, 9123456780L);
        Passenger p3 = new Passenger("Rahul Verma", "Male", false, 9988776655L);
        Passenger p4 = new Passenger("Sneha Reddy", "Female", true, 9845123456L);
        Passenger p5 = new Passenger("Karthik Raja", "Male", true, 9789012345L);
        Passenger p6 = new Passenger("Pooja Nair", "Female", false, 9654321870L);
        Passenger p7 = new Passenger("Vikram Singh", "Male", true, 9512348765L);
        Passenger p8 = new Passenger("Ananya Iyer", "Female", true, 9443215678L);
        Passenger p9 = new Passenger("Rohan Das", "Male", false, 9384998871L);
        Passenger p10 = new Passenger("Meera Joshi", "Female", true, 9210987654L);
        Passenger[] passengers = {p1,p2,p3,p4,p5,p6,p7,p8,p9,p10};
        return passengers;
    }
}
class Trains{
    long train_no;
    String source;
    String destination;
    Passenger[] passengers;
    Trains(long train_no,String source,String destination,Passenger[] passengers){
        this.train_no  = train_no;
        this.source = source;
        this.destination = destination;
        this.passengers = passengers;
    }
}
class Passenger{
    String name;
    String gender;
    boolean ticket_status;
    long contact;
    Passenger(String name,String gender,boolean ticket_status,long contact){
        this.name = name;
        this.gender = gender;
        this.ticket_status = ticket_status;
        this.contact = contact;
    }
}
