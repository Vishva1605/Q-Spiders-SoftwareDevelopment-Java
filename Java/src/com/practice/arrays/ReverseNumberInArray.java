package com.practice.arrays;

import java.util.Arrays;

public class ReverseNumberInArray {
    public static void main(String[] args) {
        int[] nums = {436, 21648, 33, 41, 3, 783};
        System.out.println(Arrays.toString(reverseArray(nums)));
    }
    public static int[] reverseArray(int[] nums){
        int n = nums.length;
        int[] arr = new int[n];
        int a = 0;
        for(int i=n-1;i>=0;i--){
            int count = 0;
            int num = nums[i];
            int rev = 0;
            while(num!=0){
                rev = rev * 10 + (num%10);
                num = num/10;
                count++;
            }
            if(count%2!=0){
                arr[a++] = rev;
            }else{
                arr[a++] = nums[i];
            }
        }
        return arr;
    }
}
