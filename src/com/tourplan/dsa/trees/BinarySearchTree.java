
package com.tourplan.dsa.trees;

import com.tourplan.models.Destination;
import java.util.ArrayList;
import java.util.List;

// M1 - CO1: Binary Search Tree to index destinations using DestinationID
public class BinarySearchTree {
    
    // Node class - DEFINED INSIDE BinarySearchTree
    private class Node {
        Destination destination;
        Node left;
        Node right;
        
        Node(Destination dest) {
            this.destination = dest;
            this.left = null;
            this.right = null;
        }
    }
    
    private Node root;
    
    // Constructor
    public BinarySearchTree() {
        this.root = null;
    }
    
    // Insert destination - O(log n) average
    public void insert(Destination destination) {
        root = insertRec(root, destination);
    }
    
    private Node insertRec(Node node, Destination dest) {
        if (node == null) {
            return new Node(dest);
        }
        
        if (dest.getDestinationID() < node.destination.getDestinationID()) {
            node.left = insertRec(node.left, dest);
        } else if (dest.getDestinationID() > node.destination.getDestinationID()) {
            node.right = insertRec(node.right, dest);
        }
        // If equal, don't insert (duplicate ID)
        
        return node;
    }
    
    // Search destination by ID - O(log n) average
    public Destination search(int destinationID) {
        return searchRec(root, destinationID);
    }
    
    private Destination searchRec(Node node, int id) {
        if (node == null) {
            return null;
        }
        
        if (id == node.destination.getDestinationID()) {
            return node.destination;
        } else if (id < node.destination.getDestinationID()) {
            return searchRec(node.left, id);
        } else {
            return searchRec(node.right, id);
        }
    }
    
    // Inorder traversal - gives sorted itinerary - O(n)
    public List<Destination> inorderTraversal() {
        List<Destination> result = new ArrayList<>();
        inorderRec(root, result);
        return result;
    }
    
    private void inorderRec(Node node, List<Destination> result) {
        if (node != null) {
            inorderRec(node.left, result);
            result.add(node.destination);
            inorderRec(node.right, result);
        }
    }
    
    // Preorder traversal
    public List<Destination> preorderTraversal() {
        List<Destination> result = new ArrayList<>();
        preorderRec(root, result);
        return result;
    }
    
    private void preorderRec(Node node, List<Destination> result) {
        if (node != null) {
            result.add(node.destination);
            preorderRec(node.left, result);
            preorderRec(node.right, result);
        }
    }
    
    // Postorder traversal
    public List<Destination> postorderTraversal() {
        List<Destination> result = new ArrayList<>();
        postorderRec(root, result);
        return result;
    }
    
    private void postorderRec(Node node, List<Destination> result) {
        if (node != null) {
            postorderRec(node.left, result);
            postorderRec(node.right, result);
            result.add(node.destination);
        }
    }
    
    // Delete destination - O(log n) average
    public void delete(int destinationID) {
        root = deleteRec(root, destinationID);
    }
    
    private Node deleteRec(Node node, int id) {
        if (node == null) {
            return null;
        }
        
        if (id < node.destination.getDestinationID()) {
            node.left = deleteRec(node.left, id);
        } else if (id > node.destination.getDestinationID()) {
            node.right = deleteRec(node.right, id);
        } else {
            // Node found
            
            // Case 1: No children (leaf node)
            if (node.left == null && node.right == null) {
                return null;
            }
            
            // Case 2: Only right child
            if (node.left == null) {
                return node.right;
            }
            
            // Case 3: Only left child
            if (node.right == null) {
                return node.left;
            }
            
            // Case 4: Two children
            Destination minVal = findMin(node.right);
            node.destination = minVal;
            node.right = deleteRec(node.right, minVal.getDestinationID());
        }
        
        return node;
    }
    
    // Find minimum value in subtree
    private Destination findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.destination;
    }
    
    // Find maximum value in subtree
    public Destination findMax() {
        if (root == null) {
            return null;
        }
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.destination;
    }
    
    // Get tree height
    public int getHeight() {
        return getHeightRec(root);
    }
    
    private int getHeightRec(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(getHeightRec(node.left), getHeightRec(node.right));
    }
    
    // Get total number of nodes
    public int size() {
        return sizeRec(root);
    }
    
    private int sizeRec(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + sizeRec(node.left) + sizeRec(node.right);
    }
    
    // Check if tree is empty
    public boolean isEmpty() {
        return root == null;
    }
    
    // Clear the tree
    public void clear() {
        root = null;
    }
    
    // Get root destination (for testing)
    public Destination getRoot() {
        if (root == null) {
            return null;
        }
        return root.destination;
    }
    
    // Print tree (for debugging)
    public void printTree() {
        printTreeRec(root, 0);
    }
    
    private void printTreeRec(Node node, int level) {
        if (node != null) {
            printTreeRec(node.right, level + 1);
            
            System.out.print("    ".repeat(level));
            System.out.println(node.destination.getName() + " (" + node.destination.getDestinationID() + ")");
            
            printTreeRec(node.left, level + 1);
        }
    }
}