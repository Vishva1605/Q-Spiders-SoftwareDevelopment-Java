package com.practice.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

class StringUtil {
    static String convertToUpper(String str) {
        return str.toUpperCase();
    }
}
@FunctionalInterface
interface Vishva{
    public String convert(String str);
}
public class MethodReference1 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("java","spring","mysql");
        Vishva v = StringUtil::convertToUpper;
        for(String s : names){
            System.out.println(v.convert(s));
        }
//        names.stream().map(StringUtil::convertToUpper).forEach(System.out::println);
    }
}

