package com.practice.algorithms;

import java.util.Arrays;

public class MergeSort{
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1,6,7,8,9,0};
        divide(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void divide(int[] arr,int l,int r){
        if(l>=r){
            return;
        }
        int m = (l+r)/2;
        divide(arr, l, m);
        divide(arr,m+1,r);
        merge(arr,l,m,r);
    }
    public static void merge(int[] arr,int l,int m,int r){
        int[] k = new int[arr.length];
        int i = l;int j = m+1;
        int x = 0;
        while(i<=m&&j<=r){
            if(arr[i]<arr[j]){
                k[x++] = arr[i++];
            }else{
                k[x++] = arr[j++];
            }
        }
        while(i<=m){
            k[x++] = arr[i++];
        }
        while(j<=r){
            k[x++]= arr[j++];
        }
        x=0;
        for(int p=l;p<=r;p++){
            arr[p] = k[x++];
        }
    }
}