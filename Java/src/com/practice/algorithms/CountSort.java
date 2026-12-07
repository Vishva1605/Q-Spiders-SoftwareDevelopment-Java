package com.practice.algorithms;

import java.util.Arrays;
public class CountSort {
    public static void main(String[] args) {
        int[] arr = {1,5,8,9,0,2,3,4,6,7};
        System.out.print(Arrays.toString(countSort(arr)));
    }
    public static int[] countSort(int[] arr){
        //find Maximum in an array
        int max = findMax(arr);
        int[] freq = new int[max+1];
        //find  frequencyCount
        for(int n:arr){
            freq[n]++;
        }
        //sorting
        int j = 0;
        for(int i=0;i<freq.length;i++){
            while(freq[i]>0){
                arr[j] = i;
                freq[i]--;
                j++;
            }
        }
        return arr;
    } 
    public static int findMax(int[] arr){
        int max = arr[0];
        for(int n:arr){
            if(n>max){
                max=n;
            }
        }
        return max;
    }
}
//output
//[0,1,2,3,4,5,6,7,8,9]