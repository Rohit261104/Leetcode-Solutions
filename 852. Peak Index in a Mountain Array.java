package com.rohit.BinarySearch;
//https://leetcode.com/problems/peak-index-in-a-mountain-array/submissions/1785286326/

// also same answer of find in peak element
//https://leetcode.com/problems/find-peak-element/

public class MountainArray {
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,5,6,4};
        System.out.println(Search(arr));

    }

    static int Search(int [] arr) {
        int start = 0;
        int end = arr.length - 1;

        //int mid = 0;
        while (start < end) {
            int mid = start + (end - start) / 2;

           if(arr[mid]<arr[mid+1]){
               start = mid+1;

           }
           if(arr[mid]>arr[mid+1]){
               if(arr[mid-1]>arr[mid]){
                   end = mid;
               }
               else {
                   return mid;
               }
           }

           // we can also do this like also
           /* if(arr[mid]>arr[mid+1])
            {
                end = mid;
            }
            else
            {
                start = mid + 1;
            }*/


        }

        //return start;

        return -1;


    }

}

