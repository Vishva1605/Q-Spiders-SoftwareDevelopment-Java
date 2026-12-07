package com.practice.arrays;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {3,4,5,6,7,8,1,9};
        System.out.println("Second Largest : "+sMax(arr));
    }
    public static int sMax(int[] arr){
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max1){
                max2 = max1;
                max1 = arr[i];
            }else if(arr[i]>max2){
                max2 = arr[i];
            }
        }
        return max2;
    }
}
