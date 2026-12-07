package com.practice.oops;

public class ElectricityBillDemo {
    public static void main(String[] args) {
        try{
            ElectricityBill bill = new ElectricityBill("Vishva",ElectricityType.COMMERCIAL,0);
            bill.calculateBill();
        }catch(InvalidUnitException e){
            System.out.println("Error : "+e.getMessage());
        }
    }
}
enum ElectricityType{
    DOMESTIC(5),
    COMMERCIAL(8),
    INDUSTRIAL(12);
    private double ratePerUnit;
    ElectricityType(double ratePerUnit){
        this.ratePerUnit = ratePerUnit;
    }

    public double getRatePerUnit() {
        return ratePerUnit;
    }

    public void setRatePerUnit(double ratePerUnit) {
        this.ratePerUnit = ratePerUnit;
    }
}
class ElectricityBill {
    private String customerName;
    private ElectricityType type;
    private int units;

    ElectricityBill(String customerName, ElectricityType type, int units) {
        this.customerName = customerName;
        this.type = type;
        this.units = units;
    }

    public void calculateBill() throws InvalidUnitException {
        if (units <= 0) {
            throw new InvalidUnitException("Invalid Unit Entered.");
        }
        double total = units * type.getRatePerUnit();
        System.out.println("\t\tCUSTOMER DETAILS");
        System.out.println("------------------------------");
        System.out.println("Customer Name : " + customerName);
        System.out.println("Electricity Type : "+type.name());
        System.out.println("Rate Per Unit    : "+type.getRatePerUnit());
        System.out.println("Total Bill       : "+total);
        System.out.println("------------------------------");
    }
}
class InvalidUnitException extends Exception{
    InvalidUnitException(String message){
        super(message);
    }
}