package com.practice.file_handling.object_streams;

import java.io.*;

public class MultipleObjectsAndFileUpdating {
    public static void main(String[] args) {
        File file = new File("src/com/practice/file_handling/object_streams/text_files/students.txt");
        try(FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);) {
            oos.writeObject(new Student(1, "luffy", 67));
            oos.writeObject(new Student(2, "zoro", 75));
            oos.writeObject(new Student(3, "nami", 86));
            try (FileInputStream fis = new FileInputStream(file);
                 ObjectInputStream ois = new ObjectInputStream(fis);) {
                Student ref;
                System.out.println("\t\tSTUDENT SCORED OVER 75");
                System.out.println("------------------------------------------");
                while (true) {
                    try {
                        ref = (Student) ois.readObject();
                        if (ref.getMarks() > 75) {
                            System.out.println(ref);
                        }
                    } catch (EOFException e) {
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs 1 : "+e.getMessage());
        }
        try(ObjectOutputStream oos = new AppendObjectOutputStream(new FileOutputStream(file,true))){
            oos.writeObject(new Student(4,"ussop",98));
            oos.writeObject(new Student(5,"chopper",54));
            try(FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis)){
                Student ref;
                System.out.println("\t\tDISPLAY ALL STUDENTS");
                System.out.println("------------------------------------------");
                while(true){
                    try{
                        ref = (Student) ois.readObject();
                        System.out.println(ref);
                    }catch(EOFException e){
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Exception Occurs 2 : "+e.getMessage());
        }
    }
}
class AppendObjectOutputStream extends ObjectOutputStream{
    public AppendObjectOutputStream(FileOutputStream out) throws IOException{
        super(out);
    }

    @Override
    protected void writeStreamHeader() throws IOException {
        reset();
    }
}
