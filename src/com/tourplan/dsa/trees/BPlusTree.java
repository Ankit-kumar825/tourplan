
package com.tourplan.dsa.trees;

import com.tourplan.models.Hotel;
import java.util.*;

// M2 - CO2: B+ Tree for range queries on hotel prices
public class BPlusTree {
    
    private static final int ORDER = 3;
    private Node root;
    
    private class Node {
        List<Double> keys;
        List<Node> children;
        List<Hotel> values;
        boolean isLeaf;
        
        Node(boolean isLeaf) {
            this.isLeaf = isLeaf;
            this.keys = new ArrayList<>();
            this.children = new ArrayList<>();
            this.values = new ArrayList<>();
        }
    }
    
    public void insert(double price, Hotel hotel) {
        if (root == null) {
            root = new Node(true);
            root.keys.add(price);
            root.values.add(hotel);
            return;
        }
        
        insertRec(root, price, hotel);
    }
    
    private void insertRec(Node node, double price, Hotel hotel) {
        if (node.isLeaf) {
            int pos = Collections.binarySearch(node.keys, price);
            if (pos < 0) pos = -(pos + 1);
            
            node.keys.add(pos, price);
            node.values.add(pos, hotel);
            
            if (node.keys.size() > ORDER) {
                splitLeaf(node);
            }
        } else {
            int pos = Collections.binarySearch(node.keys, price);
            if (pos < 0) pos = -(pos + 1);
            insertRec(node.children.get(pos), price, hotel);
        }
    }
    
    private void splitLeaf(Node node) {
        Node newNode = new Node(true);
        int mid = node.keys.size() / 2;
        
        newNode.keys.addAll(node.keys.subList(mid, node.keys.size()));
        newNode.values.addAll(node.values.subList(mid, node.values.size()));
        
        node.keys.subList(mid, node.keys.size()).clear();
        node.values.subList(mid, node.values.size()).clear();
    }
    
    public List<Hotel> queryRange(double minPrice, double maxPrice) {
        List<Hotel> result = new ArrayList<>();
        queryRangeRec(root, minPrice, maxPrice, result);
        return result;
    }
    
    private void queryRangeRec(Node node, double min, double max, List<Hotel> result) {
        if (node.isLeaf) {
            for (int i = 0; i < node.keys.size(); i++) {
                if (node.keys.get(i) >= min && node.keys.get(i) <= max) {
                    result.add(node.values.get(i));
                }
            }
        } else {
            int pos = 0;
            while (pos < node.keys.size() && node.keys.get(pos) < min) {
                pos++;
            }
            queryRangeRec(node.children.get(pos), min, max, result);
        }
    }
    
    public List<Hotel> getAllHotels() {
        List<Hotel> result = new ArrayList<>();
        if (root != null) {
            getAllRec(root, result);
        }
        return result;
    }
    
    private void getAllRec(Node node, List<Hotel> result) {
        if (node.isLeaf) {
            result.addAll(node.values);
        } else {
            getAllRec(node.children.get(0), result);
        }
    }
}