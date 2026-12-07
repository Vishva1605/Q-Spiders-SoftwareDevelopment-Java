package com.practice.arrays;

import java.util.Arrays;

public class ThreeSum {
    public static void main(String[] args) {
        int[] threesum = {2,1,7,3,6};
        int target = 6;
        System.out.println(threeSum(threesum,target));
    }
    public static int threeSum(int[] nums,int target){
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            int l = i+1;
            int r = nums.length-1;
            while(l<r){
                if(nums[i]+nums[l]+nums[r]==target){
                    return nums[i]+nums[l]+nums[r];
                }
                if(nums[i]+nums[l]+nums[r]>target){
                    r--;
                }else{
                    l++;
                }
            }
        }
        return -1;
    }
}
