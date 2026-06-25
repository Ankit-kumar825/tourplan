
package com.tourplan.dsa.trees;

//M2 - CO2: Fenwick Tree for cumulative tourism statistics
public class FenwickTree {
 
 private long[] tree;
 private int n;
 
 public FenwickTree(int n) {
     this.n = n;
     this.tree = new long[n + 1];
 }
 
 // Update value at index - O(log n)
 public void update(int index, long delta) {
     index++; // 1-based indexing
     while (index <= n) {
         tree[index] += delta;
         index += index & (-index);
     }
 }
 
 // Prefix sum from 0 to index - O(log n)
 public long query(int index) {
     index++; // 1-based indexing
     long sum = 0;
     while (index > 0) {
         sum += tree[index];
         index -= index & (-index);
     }
     return sum;
 }
 
 // Range sum from left to right - O(log n)
 public long queryRange(int left, int right) {
     if (left == 0) return query(right);
     return query(right) - query(left - 1);
 }
}