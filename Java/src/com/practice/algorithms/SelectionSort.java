package com.practice.algorithms;

import java.util.Arrays;
public class SelectionSort {
    public static void main(String[] args) {
        int[] nums = {9,8,1,2,5,4,3,7,6};
        System.out.println(Arrays.toString(selectionSort(nums)));
    }
    public static int[] selectionSort(int[] nums){
        int n =  nums.length;
        for(int i=0;i<n-1;i++){
            int min = i;
            for(int j=i+1;j<n;j++){
                if(nums[j]<nums[min]){min = j;}
            }
            if(i!=min){
                int temp = nums[min];
                nums[min] = nums[i];
                nums[i] = temp;
            }
        }
        return nums;
    }
}
//output
//[1, 2, 3, 4, 5, 6, 7, 8, 9]