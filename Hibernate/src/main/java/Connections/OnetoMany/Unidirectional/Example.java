package Connections.OnetoMany.Unidirectional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Example {
    private LocalDate date;
    private LocalTime time;
    Example(LocalDate date){
        this.date = date;
    }
    Example(LocalTime time){
        this.time = time;
    }

    public static void main(String[] args) {
//        Example e = new Example(LocalDate.now());
//        Example e = new Example(LocalDate.of(2026,12,31));
        Example e1 = new Example(LocalDate.of(2027,1,3));
        LocalDate d = LocalDate.now();
        System.out.println(d); // yyyy-mm-dd
        System.out.println(d.isAfter(e1.date)); // false
        System.out.println(d.isBefore(e1.date)); // true

        Example e2 = new Example(LocalTime.now());
        System.out.println(e2.time); // hh:mm:ss.milli
//        LocalTime t = LocalTime.of(22,30,15).plusHours(5);
        LocalTime t = LocalTime.of(19,30,15).plusHours(2);
        System.out.println(t);
        System.out.println(t.isAfter(e2.time));
        System.out.println(t.isBefore(e2.time));


        // LocalDateTime
        LocalDateTime ldt = LocalDateTime.now();
        System.out.println(ldt);
        LocalDateTime ldt2 = LocalDateTime.of(2027,03,16,13,21);
        System.out.println(ldt2);

        System.out.println(ldt.isAfter(ldt2));
        System.out.println(ldt.isBefore(ldt2));

        String date = "2026-07-01"; // yyyy-mm-dd
        System.out.println(LocalDate.parse(date));

        //DateFormatter : dd->date || MM->Month || yyyy -> year || mm->minutes || hh->hours
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String date1 = "16-03-2005";
        System.out.println(LocalDate.parse(date1,dtf));

        LocalDate format = LocalDate.now();
        System.out.println(format.format(dtf));

        LocalTime time1 = LocalTime.now();
//        DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("HH:mm"); // HH -> 24 hrs
        DateTimeFormatter dtf1 = DateTimeFormatter.ofPattern("hh:mm a"); // hh -> 12 hrs
        System.out.println(time1.format(dtf1)); // default 12 hrs format a is optional shows am or pm

        String tt = time1.format(dtf1); // 09:18 pm
        System.out.println(tt);
        LocalTime store = LocalTime.parse(tt,dtf1);
        System.out.println(store);
    }
}
