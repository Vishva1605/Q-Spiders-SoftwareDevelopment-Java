package com.practice.arrays;

import java.util.ArrayList;
import java.util.List;

public class UnionOfArrays {
    public static void main(String[] args) {
        int[] nums1 = {1,2,4,6,6,8,8,8};
        int[] nums2 = {1,3,3,3,5,6,7,7,9,9,9,9};
        System.out.println(unionOfArray(nums1, nums2));
    }
    public static List<Integer> unionOfArray(int[] nums1,int[] nums2){
        ArrayList<Integer> list = new ArrayList<>();
        int l=0;int r=0;int last = Integer.MIN_VALUE;
        while(l<nums1.length&&r<nums2.length){
            if(nums1[l]<nums2[r]){
                if(last!=nums1[l]){
                    last = nums1[l];
                    list.add(nums1[l]);
                }
                l++;
            }else if(nums1[l]>nums2[r]){
                if(last!=nums2[r]){
                    last = nums2[r];
                    list.add(nums2[r]);
                }
                r++;
            }else{
                if(last!=nums1[l]){
                    last = nums1[l];
                    list.add(nums1[l]);
                }
                l++;
                r++;
            }
        }
        while(l<nums1.length){
            if(last!=nums1[l]){
                last = nums1[l];
                list.add(nums1[l]);
            }
            l++;
        }
        while(r<nums2.length){
            if(last!=nums2[r]){
                last = nums2[r];
                list.add(nums2[r]);
            }
            r++;
        }
        return list;
    }
}
