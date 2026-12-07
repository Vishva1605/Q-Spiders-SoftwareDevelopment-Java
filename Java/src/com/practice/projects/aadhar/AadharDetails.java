package com.practice.projects.aadhar;

import java.util.Arrays;

public class AadharDetails{
    private String name;
    private long phone;
    private String[] address;
    private String aadharNo;
    private String dob;
    public AadharDetails(String name,long phone,String[] address,String aadharNo,String dob){
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.aadharNo = aadharNo;
        this.dob = dob;
    }
    public String getName(){
        return name;
    }
    public long getPhone(){
        return phone;
    }
    public String getAddress(){
        return Arrays.toString(address);
    }
    public String getAadharNo(){
        return aadharNo;
    }
    public String getDob(){
        return dob;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setPhone(long phone){
        this.phone = phone;
    }
    public void setAddress(String[] address){
        this.address = address;
    }
    public void setAadharNo(String aadharNo){
        this.aadharNo = aadharNo;
    }
    public void setDob(String dob){
        this.dob = dob;
    }
}

