package com.practice.algorithms;

public class LinearSearch {
    public static void main(String[] args) {
        LinearSearch obj = new LinearSearch();
        int[] nums = {8,7,5,9,3,4,2,1,0};
        int target = 0;
        System.out.println("Linear Search Of "+target+" Found at Index : "+obj.linearSearch(nums,target));
    }
    public int linearSearch(int[] nums,int target){
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                return i;
            }
        }
        return -1;
    }
}
