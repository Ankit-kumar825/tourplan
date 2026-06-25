
package com.tourplan.dsa.graphs;

import java.util.*;

// M4 - CO4: Dijkstra's algorithm to compute shortest travel routes
public class Dijkstra {
    
    // Node class for PriorityQueue
    private static class Node implements Comparable<Node> {
        int vertex;
        double distance;
        
        Node(int vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
        
        @Override
        public int compareTo(Node other) {
            return Double.compare(this.distance, other.distance);
        }
    }
    
    // Find shortest path from source to all destinations
    public double[] shortestPath(Graph graph, int source) {
        int n = graph.getNumVertices();
        double[] dist = new double[n];
        
        // Initialize distances to infinity
        Arrays.fill(dist, Double.MAX_VALUE);
        dist[source] = 0;
        
        // PriorityQueue to store nodes
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0));
        
        // Track visited vertices
        boolean[] visited = new boolean[n];
        
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            
            // Skip if already visited
            if (visited[u]) {
                continue;
            }
            
            visited[u] = true;
            
            // Check all neighbors
            for (Graph.Edge edge : graph.getNeighbors(u)) {
                int v = edge.getTo();
                double weight = edge.getWeight();
                
                // Relax edge
                if (dist[u] != Double.MAX_VALUE && 
                    dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }
        
        return dist;
    }
    
    // Get shortest distance to specific destination
    public double getShortestDistance(Graph graph, int source, int destination) {
        double[] distances = shortestPath(graph, source);
        return distances[destination];
    }
    
    // Get path from source to destination
    public List<Integer> getShortestPath(Graph graph, int source, int destination) {
        int n = graph.getNumVertices();
        double[] dist = new double[n];
        int[] parent = new int[n];
        
        Arrays.fill(dist, Double.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[source] = 0;
        
        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(source, 0));
        
        boolean[] visited = new boolean[n];
        
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            
            if (visited[u]) {
                continue;
            }
            
            visited[u] = true;
            
            if (u == destination) {
                break;
            }
            
            for (Graph.Edge edge : graph.getNeighbors(u)) {
                int v = edge.getTo();
                double weight = edge.getWeight();
                
                if (dist[u] != Double.MAX_VALUE && 
                    dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    parent[v] = u;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }
        
        // Reconstruct path
        List<Integer> path = new ArrayList<>();
        if (dist[destination] == Double.MAX_VALUE) {
            return path; // No path found
        }
        
        int current = destination;
        while (current != -1) {
            path.add(current);
            current = parent[current];
        }
        
        Collections.reverse(path);
        return path;
    }
}