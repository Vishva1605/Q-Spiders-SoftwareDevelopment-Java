package com.practice.arrays;
import java.util.*;

public class UnionOfArray {
    public static void main(String[] args) {
        int[] nums1= {1,2,2,3,4,5};
        int[] nums2= {2,3,4,5,6,6,7,8};
        System.out.println(union(nums1,nums2));
    }
    public static List<Integer> union(int[] nums1,int[] nums2){
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums1.length;i++){
            if(!list.contains(nums1[i])){
                list.add(nums1[i]);
            }
        }
        for(int j=0;j<nums2.length;j++){
            if(!list.contains(nums2[j])){
                list.add(nums2[j]);
            }
        }
        return list;
    }
}
