package com.practice.java8;

import java.util.*;
import java.util.function.Predicate;

public class lamda3 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList(
                "Arun",
                "Vishva",
                "Anand",
                "Rahul",
                "Ajay",
                "Karthik"
        );
        Predicate<String> s = name -> name.startsWith("A");
        names.stream().filter(s).forEach(System.out::println);
    }
}
