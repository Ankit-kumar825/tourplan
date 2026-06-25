package com.tourplan.dsa.graphs;

import java.util.*;

// M3 - CO3: Minimum Spanning Tree for designing optimal tourism circuits
public class MinimumSpanningTree {
    
    // Edge class for MST
    public static class Edge {
        int from;
        int to;
        double weight;
        
        public Edge(int from, int to, double weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
        
        public double getWeight() {
            return weight;
        }
        
        @Override
        public String toString() {
            return from + " - " + to + " (weight: " + weight + ")";
        }
    }
    
    // Union-Find data structure for Kruskal's algorithm
    private static class UnionFind {
        private int[] parent;
        private int[] rank;
        
        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }
        
        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]); // Path compression
            }
            return parent[x];
        }
        
        public boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            
            if (rootX != rootY) {
                // Union by rank
                if (rank[rootX] < rank[rootY]) {
                    parent[rootX] = rootY;
                } else if (rank[rootX] > rank[rootY]) {
                    parent[rootY] = rootX;
                } else {
                    parent[rootY] = rootX;
                    rank[rootX]++;
                }
                return true;
            }
            return false;
        }
    }
    
    // Kruskal's Algorithm for MST - O(E log E)
    public static List<Edge> kruskal(Graph graph) {
        int n = graph.getNumVertices();
        List<Edge> edges = new ArrayList<>();
        
        // Collect all edges (undirected - only once)
        Set<String> edgeSet = new HashSet<>();
        
        for (int i = 0; i < n; i++) {
            for (Graph.Edge edge : graph.getNeighbors(i)) {
                int to = edge.getTo();
                
                // Avoid duplicate edges for undirected graph
                String edgeKey = Math.min(i, to) + "-" + Math.max(i, to);
                
                if (!edgeSet.contains(edgeKey)) {
                    edgeSet.add(edgeKey);
                    edges.add(new Edge(i, to, edge.getWeight()));
                }
            }
        }
        
        // Sort edges by weight
        Collections.sort(edges, Comparator.comparingDouble(Edge::getWeight));
        
        // Build MST using Union-Find
        UnionFind uf = new UnionFind(n);
        List<Edge> mst = new ArrayList<>();
        
        for (Edge edge : edges) {
            if (uf.union(edge.from, edge.to)) {
                mst.add(edge);
            }
        }
        
        return mst;
    }
    
    // Prim's Algorithm for MST - O(E log V)
    public static List<Edge> prim(Graph graph, int start) {
        int n = graph.getNumVertices();
        List<Edge> mst = new ArrayList<>();
        
        boolean[] inMST = new boolean[n];
        PriorityQueue<Graph.Edge> pq = new PriorityQueue<>(Comparator.comparingDouble(e -> e.getWeight()));
        
        // Add all edges from starting vertex
        for (Graph.Edge edge : graph.getNeighbors(start)) {
            pq.add(edge);
        }
        
        inMST[start] = true;
        
        while (!pq.isEmpty() && mst.size() < n - 1) {
            Graph.Edge edge = pq.poll();
            int to = edge.getTo();
            
            if (!inMST[to]) {
                inMST[to] = true;
                mst.add(new Edge(-1, to, edge.getWeight()));
                
                // Add edges from new vertex
                for (Graph.Edge neighbor : graph.getNeighbors(to)) {
                    if (!inMST[neighbor.getTo()]) {
                        pq.add(neighbor);
                    }
                }
            }
        }
        
        return mst;
    }
    
    // Calculate total MST weight
    public static double getTotalWeight(List<Edge> mst) {
        double total = 0;
        for (Edge edge : mst) {
            total += edge.weight;
        }
        return total;
    }
    
    // Print MST
    public static void printMST(List<Edge> mst) {
        System.out.println("\nMinimum Spanning Tree:");
        System.out.println("─".repeat(50));
        
        for (int i = 0; i < mst.size(); i++) {
            Edge edge = mst.get(i);
            System.out.printf("%d. %s%n", i + 1, edge);
        }
        
        System.out.println("─".repeat(50));
        System.out.printf("Total Weight: %.2f%n", getTotalWeight(mst));
    }
}