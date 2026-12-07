package com.practice.arrays;

import java.util.Arrays;

public class NthMaxMin {
    public static void main(String[] args) {
        int[] a = {4,5,5,5,5,5};
        int[] b = {1,1,1,2,4,6,7,8,8,10,12};
        System.out.println(findNthMax(a,2) + " | " + findNthMax(b,4));
        System.out.println(findNthMin(a,2) + " | " + findNthMin(b,4));
    }
    public static int findNthMax(int[] nums,int n){
        Arrays.sort(nums);
        int count = 1;
        for(int i=nums.length-1;i>0;i--){
            if(nums[i]!=nums[i-1]){
                count++;
                if(count==n){
                    return nums[i-1];
                }
            }
        }
        return -1;
    }
    public static int findNthMin(int[] nums,int n){
        Arrays.sort(nums);
        int count = 1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]!=nums[i+1]){
                count++;
                if(count==n){
                    return nums[i+1];
                }
            }
        }
        return -1;
    }
}
