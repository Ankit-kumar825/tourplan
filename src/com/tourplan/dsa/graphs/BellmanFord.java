package com.tourplan.dsa.graphs;

import java.util.*;

// M4 - CO4: Bellman-Ford algorithm for dynamic travel cost networks
public class BellmanFord {
    
    // Edge class
    private static class Edge {
        int from;
        int to;
        double weight;
        
        Edge(int from, int to, double weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
        
        public int getFrom() {
            return from;
        }
        
        public int getTo() {
            return to;
        }
        
        public double getWeight() {
            return weight;
        }
    }
    
    // Bellman-Ford Algorithm - O(V * E)
    public static double[] shortestPath(Graph graph, int source) {
        int n = graph.getNumVertices();
        double[] dist = new double[n];
        
        // Initialize distances
        Arrays.fill(dist, Double.MAX_VALUE);
        dist[source] = 0;
        
        // Collect all edges
        List<Edge> edges = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            for (Graph.Edge edge : graph.getNeighbors(i)) {
                edges.add(new Edge(i, edge.getTo(), edge.getWeight()));
            }
        }
        
        // Relax edges V-1 times
        for (int i = 0; i < n - 1; i++) {
            boolean changed = false;
            
            for (Edge edge : edges) {
                if (dist[edge.getFrom()] != Double.MAX_VALUE) {
                    double newDist = dist[edge.getFrom()] + edge.getWeight();
                    
                    if (newDist < dist[edge.getTo()]) {
                        dist[edge.getTo()] = newDist;
                        changed = true;
                    }
                }
            }
            
            // Early termination if no changes
            if (!changed) {
                break;
            }
        }
        
        // Check for negative weight cycles
        for (Edge edge : edges) {
            if (dist[edge.getFrom()] != Double.MAX_VALUE) {
                if (dist[edge.getFrom()] + edge.getWeight() < dist[edge.getTo()]) {
                    System.out.println("⚠️ Warning: Negative weight cycle detected!");
                    break;
                }
            }
        }
        
        return dist;
    }
    
    // Get shortest distance
    public static double getShortestDistance(Graph graph, int source, int destination) {
        double[] distances = shortestPath(graph, source);
        return distances[destination];
    }
}