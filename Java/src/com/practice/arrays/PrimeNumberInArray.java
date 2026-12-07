package com.practice.arrays;

import java.util.Arrays;

public class PrimeNumberInArray {
    public static void main(String[] args) {
        int[] nums = {4, 20, 5, 8, 7, 11, 2, 6};
        System.out.println(Arrays.toString(findPrimes(nums)));
    }
    public static int[] findPrimes(int[] nums){
        int[] arr = new int[nums.length];
        int a = 0;
        for(int i=nums.length-1;i>=0;i--){
            if(isPrime(nums[i])){
                arr[a++] = -1;
            }else{
                arr[a++] = nums[i];
            }
        }
        return arr;
    }
    public static boolean isPrime(int n){
        if(n<2) return false;
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
