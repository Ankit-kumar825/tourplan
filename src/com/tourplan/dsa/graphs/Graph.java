
package com.tourplan.dsa.graphs;

import java.util.*;

// M3 - CO3: Graph representation of tourist destinations and travel routes
public class Graph {
    private Map<Integer, List<Edge>> adjacencyList;
    private int numVertices;
    
    // Inner class Edge
    public static class Edge {
        int to;
        double weight;  // Distance or cost
        String mode;    // Flight, Train, Bus
        
        public Edge(int to, double weight, String mode) {
            this.to = to;
            this.weight = weight;
            this.mode = mode;
        }
        
        public int getTo() {
            return to;
        }
        
        public double getWeight() {
            return weight;
        }
        
        public String getMode() {
            return mode;
        }
        
        @Override
        public String toString() {
            return String.format("(%d, %.2f, %s)", to, weight, mode);
        }
    }
    
    public Graph(int numVertices) {
        this.numVertices = numVertices;
        this.adjacencyList = new HashMap<>();
        
        // Initialize adjacency list for all vertices
        for (int i = 0; i < numVertices; i++) {
            adjacencyList.put(i, new ArrayList<>());
        }
    }
    
    // Add directed edge
    public void addEdge(int from, int to, double weight, String mode) {
        if (!adjacencyList.containsKey(from)) {
            adjacencyList.put(from, new ArrayList<>());
        }
        adjacencyList.get(from).add(new Edge(to, weight, mode));
    }
    
    // Add undirected edge
    public void addUndirectedEdge(int from, int to, double weight, String mode) {
        addEdge(from, to, weight, mode);
        addEdge(to, from, weight, mode);
    }
    
    // Get neighbors of a vertex
    public List<Edge> getNeighbors(int vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            return new ArrayList<>();
        }
        return adjacencyList.get(vertex);
    }
    
    public int getNumVertices() {
        return numVertices;
    }
    
    // Get all vertices
    public Set<Integer> getAllVertices() {
        return adjacencyList.keySet();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph with ").append(numVertices).append(" vertices\n");
        
        for (int vertex : adjacencyList.keySet()) {
            sb.append(vertex).append(" -> ");
            sb.append(adjacencyList.get(vertex));
            sb.append("\n");
        }
        
        return sb.toString();
    }
}