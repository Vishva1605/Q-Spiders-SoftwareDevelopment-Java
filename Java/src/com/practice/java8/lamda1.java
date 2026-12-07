package com.practice.java8;

import java.util.*;
import java.util.function.Predicate;

public class lamda1 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,15,20,25,30,35,40);
//        Predicate<Integer> p = (n)->{return n%2==0;};
        Predicate<Integer> p = n->n%2==0;
        list.stream().filter(p).forEach(System.out::println);
    }
}
