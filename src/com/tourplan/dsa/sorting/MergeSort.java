package com.tourplan.dsa.sorting;

import com.tourplan.models.Destination;
import java.util.ArrayList;
import java.util.List;

public class MergeSort {
    
    public static List<Destination> sort(List<Destination> destinations) {
        if (destinations == null || destinations.size() <= 1) {
            return destinations != null ? destinations : new ArrayList<>();
        }
        
        List<Destination> arr = new ArrayList<>(destinations);
        mergeSort(arr, 0, arr.size() - 1);
        return arr;
    }
    
    private static void mergeSort(List<Destination> arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            
            merge(arr, left, mid, right);
        }
    }
    
    private static void merge(List<Destination> arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        List<Destination> leftArr = new ArrayList<>();
        List<Destination> rightArr = new ArrayList<>();
        
        for (int i = 0; i < n1; i++) {
            leftArr.add(arr.get(left + i));
        }
        
        for (int j = 0; j < n2; j++) {
            rightArr.add(arr.get(mid + 1 + j));
        }
        
        int i = 0, j = 0;
        int k = left;
        
        while (i < n1 && j < n2) {
            if (leftArr.get(i).getRating() >= rightArr.get(j).getRating()) {
                arr.set(k++, leftArr.get(i++));
            } else {
                arr.set(k++, rightArr.get(j++));
            }
        }
        
        while (i < n1) {
            arr.set(k++, leftArr.get(i++));
        }
        
        while (j < n2) {
            arr.set(k++, rightArr.get(j++));
        }
    }
}