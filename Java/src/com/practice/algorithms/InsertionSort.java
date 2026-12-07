package com.practice.algorithms;

import java.util.Arrays;
public class InsertionSort {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1,9,8,7,6};
        System.out.println(Arrays.toString(insertionSort(arr)));
    }
    public static int[] insertionSort(int[] arr){
        for(int i=1;i<arr.length;i++){
            int key = arr[i];
            int prev = i-1;
            while(prev>=0&&arr[prev]>key){
                arr[prev+1]=arr[prev--];
            }
            arr[prev+1]=key;
        }
        return arr;
    }
}