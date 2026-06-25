
package com.tourplan.dsa.trees;

//M2 - CO2: Segment Tree for analytics such as tourist visits across seasons
public class SegmentTree {
 
 private long[] tree;
 private int n;
 
 public SegmentTree(int n) {
     this.n = n;
     this.tree = new long[4 * n];
 }
 
 // Build tree from array
 public void build(long[] arr) {
     buildRec(arr, 0, 0, n - 1);
 }
 
 private void buildRec(long[] arr, int node, int start, int end) {
     if (start == end) {
         tree[node] = arr[start];
     } else {
         int mid = (start + end) / 2;
         buildRec(arr, 2 * node + 1, start, mid);
         buildRec(arr, 2 * node + 2, mid + 1, end);
         tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
     }
 }
 
 // Range sum query - O(log n)
 public long queryRange(int left, int right) {
     return queryRec(0, 0, n - 1, left, right);
 }
 
 private long queryRec(int node, int start, int end, int left, int right) {
     if (right < start || end < left) {
         return 0;
     }
     
     if (left <= start && end <= right) {
         return tree[node];
     }
     
     int mid = (start + end) / 2;
     long leftSum = queryRec(2 * node + 1, start, mid, left, right);
     long rightSum = queryRec(2 * node + 2, mid + 1, end, left, right);
     
     return leftSum + rightSum;
 }
 
 // Point update - O(log n)
 public void update(int index, long value) {
     updateRec(0, 0, n - 1, index, value);
 }
 
 private void updateRec(int node, int start, int end, int index, long value) {
     if (start == end) {
         tree[node] = value;
     } else {
         int mid = (start + end) / 2;
         if (index <= mid) {
             updateRec(2 * node + 1, start, mid, index, value);
         } else {
             updateRec(2 * node + 2, mid + 1, end, index, value);
         }
         tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
     }
 }
}