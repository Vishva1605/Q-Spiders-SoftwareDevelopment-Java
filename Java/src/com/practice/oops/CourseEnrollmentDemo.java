package com.practice.oops;

public class CourseEnrollmentDemo {
    public static void main(String[] args) {
        try {
            Student s1 = new Student("Vishva", Course.JAVA);
            s1.enrollCourse();
            Student s2 = new Student("Shyam", Course.PYTHON);
            s2.enrollCourse();
            Student s3 = new Student("Lalitha", Course.SQL);
            s3.enrollCourse();
        } catch (InvalidDurationException e) {
            System.err.println("Enrollment Error: " + e.getMessage());
        }

        try{
            Student s4 = new Student("Srinivasan",Course.TESTING);
            Course.TESTING.setDuration(0);
            s4.enrollCourse();
        }catch (InvalidDurationException e) {
            System.err.println("Enrollment Error: " + e.getMessage());
        }
    }
}
class Student{
    private String name;
    private Course course;
    Student(String name,Course course){
        this.name = name;
        this.course = course;
    }
    public void enrollCourse() throws InvalidDurationException{
        if(course.getDuration()<=0){
            throw new InvalidDurationException("Invalid Course Duration.");
        }
        double fees = course.getFees();
        if(course.getFees()>20000){
            fees -= course.getFees()*0.1;
            course.setFees(fees);
            System.out.println("You got 10% DISCOUNT on your fees.");
        }
        System.out.println("\t\tCOURSE DETAILS");
        System.out.println("----------------------------------");
        System.out.println("Student Name    : "+name);
        System.out.println("Course Name     : "+course.name());
        System.out.println("Course Fees     : "+course.getFees());
        System.out.println("Course Duration : "+course.getDuration()+" months");
        System.out.println("                : ----------------");
        System.out.println("Final Fees      : "+fees);
        System.out.println("                : ----------------");
        System.out.println("----------------------------------");
    }
}
enum Course{
    JAVA(15000,4),PYTHON(18000,3),SQL(8000,2),TESTING(25000,5);
    private double fees;
    private int duration;
    Course(double fees,int duration){
        this.fees = fees;
        this.duration = duration;
    }

    public double getFees() {
        return fees;
    }

    public void setFees(double fees) {
        this.fees = fees;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
class InvalidDurationException extends Exception{
    InvalidDurationException(String message){
        super(message);
    }
}