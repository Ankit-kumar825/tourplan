package com.tourplan.dsa.trees;

import com.tourplan.models.Booking;
import com.tourplan.models.Hotel;

public class AVLTree {
    
    private Node root;
    
    private class Node {
        Booking data;
        Node left;
        Node right;
        int height;
        
        Node(Booking data) {
            this.data = data;
            this.height = 1;
        }
    }
    
    private int getHeight(Node node) {
        if (node == null) return 0;
        return node.height;
    }
    
    private int getBalance(Node node) {
        if (node == null) return 0;
        return getHeight(node.left) - getHeight(node.right);
    }
    
    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        
        x.right = y;
        y.left = T2;
        
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;
        
        return x;
    }
    
    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        
        y.left = x;
        x.right = T2;
        
        x.height = Math.max(getHeight(x.left), getHeight(x.right)) + 1;
        y.height = Math.max(getHeight(y.left), getHeight(y.right)) + 1;
        
        return y;
    }
    
    public void insert(Booking booking) {
        if (booking == null) return;
        root = insert(root, booking);
    }
    
    private Node insert(Node node, Booking booking) {
        if (node == null) {
            return new Node(booking);
        }
        
        // Compare by booking ID
        int cmp = booking.getBookingID().compareTo(node.data.getBookingID());
        
        if (cmp < 0) {
            node.left = insert(node.left, booking);
        } else if (cmp > 0) {
            node.right = insert(node.right, booking);
        } else {
            return node; // Duplicate
        }
        
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
        
        int balance = getBalance(node);
        
        if (balance > 1 && booking.getBookingID().compareTo(node.left.data.getBookingID()) < 0) {
            return rotateRight(node);
        }
        
        if (balance < -1 && booking.getBookingID().compareTo(node.right.data.getBookingID()) > 0) {
            return rotateLeft(node);
        }
        
        if (balance > 1 && booking.getBookingID().compareTo(node.left.data.getBookingID()) > 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        
        if (balance < -1 && booking.getBookingID().compareTo(node.right.data.getBookingID()) < 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        
        return node;
    }
    
    public Booking search(String bookingID) {
        return search(root, bookingID);
    }
    
    private Booking search(Node node, String bookingID) {
        if (node == null) return null;
        
        int cmp = bookingID.compareTo(node.data.getBookingID());
        
        if (cmp == 0) {
            return node.data;
        } else if (cmp < 0) {
            return search(node.left, bookingID);
        } else {
            return search(node.right, bookingID);
        }
    }
    
    public void delete(String bookingID) {
        root = delete(root, bookingID);
    }
    
    private Node delete(Node node, String bookingID) {
        if (node == null) return null;
        
        int cmp = bookingID.compareTo(node.data.getBookingID());
        
        if (cmp < 0) {
            node.left = delete(node.left, bookingID);
        } else if (cmp > 0) {
            node.right = delete(node.right, bookingID);
        } else {
            if (node.left == null || node.right == null) {
                Node temp = (node.left != null) ? node.left : node.right;
                node = (temp == null) ? null : temp;
            } else {
                Node temp = minValueNode(node.right);
                node.data = temp.data;
                node.right = delete(node.right, temp.data.getBookingID());
            }
        }
        
        if (node == null) return null;
        
        node.height = 1 + Math.max(getHeight(node.left), getHeight(node.right));
        
        int balance = getBalance(node);
        
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rotateRight(node);
        }
        
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        
        if (balance < -1 && getBalance(node.right) <= 0) {
            return rotateLeft(node);
        }
        
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        
        return node;
    }
    
    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }
}