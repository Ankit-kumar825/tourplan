package com.tourplan.dsa.graphs;

import java.util.*;

// M4 - CO4: Floyd-Warshall algorithm for all-destination route analysis
public class FloydWarshall {
    
    private static final double INF = Double.MAX_VALUE;
    
    // All-pairs shortest path - O(V^3)
    public static double[][] findAllPaths(Graph graph) {
        int n = graph.getNumVertices();
        double[][] dist = new double[n][n];
        
        // Initialize distances
        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            dist[i][i] = 0; // Distance to self is 0
            
            for (Graph.Edge edge : graph.getNeighbors(i)) {
                dist[i][edge.getTo()] = edge.getWeight();
            }
        }
        
        // Floyd-Warshall algorithm
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        double newDist = dist[i][k] + dist[k][j];
                        
                        if (newDist < dist[i][j]) {
                            dist[i][j] = newDist;
                        }
                    }
                }
            }
        }
        
        return dist;
    }
    
    // Print all distances matrix
    public static void printAllDistances(double[][] distances) {
        int n = distances.length;
        
        System.out.println("\n🗺️  All-Pairs Shortest Distances:");
        System.out.println("═".repeat(50));
        
        // Print header
        System.out.print("   ");
        for (int i = 0; i < n; i++) {
            System.out.printf("%6d ", i);
        }
        System.out.println();
        
        System.out.println("─".repeat(50));
        
        // Print matrix
        for (int i = 0; i < n; i++) {
            System.out.printf("%2d |", i);
            for (int j = 0; j < n; j++) {
                if (distances[i][j] == INF) {
                    System.out.printf("  ∞   ");
                } else {
                    System.out.printf("%6.0f ", distances[i][j]);
                }
            }
            System.out.println("|");
        }
        
        System.out.println("─".repeat(50));
    }
    
    // Get distance between two vertices
    public static double getDistance(double[][] distances, int from, int to) {
        return distances[from][to];
    }
    
    // Check if path exists
    public static boolean hasPath(double[][] distances, int from, int to) {
        return distances[from][to] != INF;
    }
}